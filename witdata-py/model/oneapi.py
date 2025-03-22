from pydantic import BaseModel
from typing import List, Optional

from model.status import Status


def code_completion_prompt(code : str):
    return f"""**任务描述**
请设计一个智能SQL代码补全系统，当用户输入部分SQL语句时，根据数据库模式、上下文和SQL语法，生成符合逻辑的补全建议。需支持以下功能：

**核心要求**
1. **语法感知**
   - 根据SQL关键词（SELECT, FROM, WHERE等）和语法结构动态推荐后续代码
   - 示例：输入 `SELECT * FROM users WHERE` → 推荐 `id =`, `name LIKE`, `created_at >`
   - 支持多表JOIN时的关联字段推荐（如 `ON orders.user_id = users.id`）

2. **数据库模式整合**
   - 输入表名时自动显示字段列表（如 `users.` → 弹出 `id`, `email`, `created_at`）
   - 支持跨表字段补全（输入 `SELECT users.` → 显示当前表字段，输入 `JOIN` 后显示关联表字段）

3. **上下文感知**
   - 根据已输入的WHERE条件排除冲突字段（如已用`WHERE id = 1`，后续推荐避免重复）
   - GROUP BY后自动推荐聚合函数（如 `COUNT()`, `SUM()`）

4. **智能纠错**
   - 检测语法错误并提示修正（如 `SELCT` → 建议 `SELECT`）
   - 字段名拼写纠错（如 `emal` → 建议 `email`）

**输出示例**
```sql
-- 用户输入: SELECT u.id, o. FROM users u JOIN orders o ON u.
-- 补全建议:
SELECT u.id, o.order_date
FROM users u
JOIN orders o ON u.user_id = o.user_id
WHERE o.status = 'completed'
ORDER BY o.created_at DESC
```

**约束条件**
- 支持MySQL/PostgreSQL语法差异检测
- 最大补全长度：100字符
- 模糊匹配（如输入`crea` → 匹配`created_at`）

**扩展功能（可选）**
- 根据历史查询推荐常用字段组合
- 添加注释补全（如 `-- 查询活跃用户`）
- 生成格式化美化后的SQL代码

**用户输入**
```sql
{code}
```
"""


def code_completion_prompt_lang(code : str, lang : str, num : int = 3):
    return f"""你是一个{lang}代码补全助手，请根据用户输入的代码片段，生成完整的{lang}片段。
    输入的代码片段是：{code}
    请根据上下文补全剩余的代码，并确保生成的代码是正确的、格式化的，并且符合{lang}语法。
    请给出{num}条建议，输出以纯文本格式返回代码片段并以两个换行符区分不同建议，不需要任何多余解释与分析，并且去除任何有关markdown语法的内容。
    """


class Message(BaseModel):
    role: str
    content: str
    
class Suggestion(BaseModel):
    label: str = "AI建议"
    code: str
    description: str = "代码补全"

class Suggestions(BaseModel):
    suggestions: List[Suggestion]

class ChatCompletionRequest(BaseModel):
    model: str = "qwen2.5-vl-72b-instruct"
    messages: List[Message]
    temperature: Optional[float] = 0.7
    max_tokens: Optional[int] = 1024
    stream: Optional[bool] = False


class ChatCompletion(BaseModel):
    id: str
    object: str
    created: int
    model: str
    choices: List[dict]
    
class ChatCompletionResponse(BaseModel):
    code: Status = Status.SUCCESS
    data: ChatCompletion
    message: str = "成功"

class CodeCompletionRequest(BaseModel):
    model: str = "qwen2.5-vl-72b-instruct"
    codeText: str
    suggestionsNum: int = 3
    language: str = "SQL"
    temperature: Optional[float] = 0.7
    max_tokens: Optional[int] = 1024
    stream: Optional[bool] = False
    
    
class CodeCompletionResponse(BaseModel):
    code: Status = Status.SUCCESS
    data: Suggestions
    message: str = "成功"