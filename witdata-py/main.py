import sqlglot
from sqlglot import exp
from collections import defaultdict
import math

def normalize_sql(sql):
    """标准化SQL语句：移除不影响逻辑的差异"""
    try:
        # 解析为AST
        ast = sqlglot.parse_one(sql)
        
        # 标准化处理
        normalized = ast.transform(remove_aliases).transform(anonymize_values)
        
        # 统一排序（对某些子句排序不敏感的SQL）
        if isinstance(normalized, exp.Select):
            normalized = normalize_select_order(normalized)
            
        return normalized
    except Exception as e:
        print(f"解析SQL失败: {e}")
        return None

def remove_aliases(node):
    """移除表/列别名"""
    if isinstance(node, (exp.Alias, exp.TableAlias)):
        return node.this
    return node

def anonymize_values(node):
    """匿名化值（数字、字符串等）"""
    if isinstance(node, exp.Literal):
        if node.is_string:
            return exp.Literal.string("S")
        elif node.is_number:
            return exp.Literal.number("N")
    return node

def normalize_select_order(select):
    """统一SELECT语句中子句的顺序"""
    clauses_order = [
        'with', 'distinct', 'expressions', 'from', 'joins',
        'where', 'group', 'having', 'order', 'limit', 'offset'
    ]
    
    normalized = select.copy()
    
    # 确保子句按标准顺序排列
    for clause in clauses_order:
        if select.args.get(clause):
            normalized.set(clause, select.args[clause])
    
    return normalized

def ast_to_features(ast, depth=0):
    """将AST转换为特征字典（包含结构深度信息）"""
    features = defaultdict(int)
    
    def _walk(node, current_depth):
        # 节点类型+深度作为特征键
        feature_key = f"{type(node).__name__}_depth{current_depth}"
        features[feature_key] += 1
        
        # 对特定节点类型添加额外特征
        if isinstance(node, exp.Column):
            features["Column_total"] += 1
        elif isinstance(node, exp.Join):
            features["Join_total"] += 1
        
        for _, value in node.args.items():
            if isinstance(value, list):
                for child in value:
                    if isinstance(child, exp.Expression):
                        _walk(child, current_depth + 1)
            elif isinstance(value, exp.Expression):
                _walk(value, current_depth + 1)
    
    if ast:
        _walk(ast, 0)
    return features

def weighted_cosine_similarity(features1, features2):
    """带权重的余弦相似度计算"""
    all_keys = set(features1.keys()).union(set(features2.keys()))
    weights = {
        'Join': 2.0,
        'Subquery': 1.5,
        'Column': 0.8,
        'depth0': 1.2,
        'depth1': 1.1,
        'depth2': 1.0
    }
    
    dot_product = 0
    magnitude1 = 0
    magnitude2 = 0
    
    for key in all_keys:
        # 计算权重因子
        weight = 1.0
        for k, w in weights.items():
            if k in key:
                weight = w
                break
        
        v1 = features1.get(key, 0) * weight
        v2 = features2.get(key, 0) * weight
        
        dot_product += v1 * v2
        magnitude1 += v1 ** 2
        magnitude2 += v2 ** 2
    
    magnitude1 = math.sqrt(magnitude1)
    magnitude2 = math.sqrt(magnitude2)
    
    if magnitude1 == 0 or magnitude2 == 0:
        return 0.0
    
    similarity = dot_product / (magnitude1 * magnitude2)
    
    # 应用非线性变换增强区分度
    return similarity ** 1.5

def sql_similarity(sql1, sql2):
    """计算两个SQL语句的相似度(0-1)"""
    # 标准化SQL
    ast1 = normalize_sql(sql1)
    ast2 = normalize_sql(sql2)
    
    if not ast1 or not ast2:
        print("警告：至少有一个SQL解析失败")
        return 0.0
    
    # 转换为特征
    features1 = ast_to_features(ast1)
    features2 = ast_to_features(ast2)
    
    # 计算相似度
    similarity = weighted_cosine_similarity(features1, features2)
    
    # 对完全相同的AST给予满分
    if str(ast1) == str(ast2):
        return 1.0
    
    return similarity

# 测试示例
if __name__ == "__main__":
    test_cases = [
        (
            "SELECT name, age FROM users WHERE id = 123",
            "SELECT u.name, u.age FROM users u WHERE u.id = 456",
            "简单改写（别名+值变化）"
        ),
        (
            "SELECT * FROM orders WHERE price > 100",
            "SELECT * FROM products WHERE cost > 200",
            "结构相同但表名和列名不同"
        ),
        (
            "SELECT a, b FROM t1 JOIN t2 ON t1.id = t2.id",
            "SELECT x, y FROM table1 INNER JOIN table2 ON table1.ref = table2.ref",
            "JOIN查询改写"
        ),
        (
            "SELECT * FROM users",
            "INSERT INTO users VALUES (1, 'John')",
            "完全不同类型语句"
        )
    ]
    
    for sql1, sql2, desc in test_cases:
        similarity = sql_similarity(sql1, sql2)
        print(f"\n案例: {desc}")
        print(f"SQL1: {sql1}")
        print(f"SQL2: {sql2}")
        print(f"相似度: {similarity:.4f}")
        print("="*60)