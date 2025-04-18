# 导入AST相关函数
from sql_ast import normalize_sql, ast_to_features
# 导入相似度计算相关函数
from similarity import sql_similarity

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