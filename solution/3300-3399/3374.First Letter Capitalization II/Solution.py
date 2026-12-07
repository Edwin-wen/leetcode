# ============================================================================
# 3374. 首字母大写 II - 方法一：按空格与连字符分层切分
# 【题目描述】
# 表：user_content
#
# +--------------+---------+
# | Column Name | Type |
# +--------------+---------+
# | content_id | int |
# | content_text | varchar |
# +--------------+---------+
# content_id 是该表的唯一键。
# 每一行包含一个唯一的 ID 以及对应的文本内容。
#
# 单词是指不包含空格的极大非空字符序列。
#
# 编写一个解决方案，按照以下规则对 content_text 列中的文本进行转换，并对每个单词应用这些规则：
#
# - 如果单词以一个不是英文字母的字符开头，则保持整个单词不变。
#
# - 否则，如果单词由两个或更多非空的英文字母部分通过连字符 - 连接而成，则将每个部分的首字母转换为大写，并将每个部分的其余字母转换为小写。例如，top-rated 转换为 Top-Rated，FR-ONT-end 转换为 Fr-Ont-End。
#
# - 否则，将单词的首字母转换为大写，并将其余所有英文字母转换为小写。所有特殊字符保持不变。
#
# 所有其他格式和空格必须保持不变。
#
# 返回结果表，其中同时包含原始的 content_text 以及按照上述规则转换后的文本。
#
# 结果格式如下例所示。
#
# 示例：
#
# 输入：
#
# user_content 表：
#
# +------------+---------------------------------+
# | content_id | content_text |
# +------------+---------------------------------+
# | 1 | hello world of SQL |
# | 2 | the QUICK-brown fox |
# | 3 | modern-day DATA science |
# | 4 | web-based FRONT-end development |
# +------------+---------------------------------+
#
# 输出：
#
# +------------+---------------------------------+---------------------------------+
# | content_id | original_text | converted_text |
# +------------+---------------------------------+---------------------------------+
# | 1 | hello world of SQL | Hello World Of Sql |
# | 2 | the QUICK-brown fox | The Quick-Brown Fox |
# | 3 | modern-day DATA science | Modern-Day Data Science |
# | 4 | web-based FRONT-end development | Web-Based Front-End Development |
# +------------+---------------------------------+---------------------------------+
#
# 解释：
#
# - 对于 content_id = 1：
#
# - 将每个单词的首字母大写，得到 "Hello World Of Sql"。
#
# - 对于 content_id = 2：
#
# - 带连字符的单词 "QUICK-brown" 转换为 "Quick-Brown"。
#
# - 其他单词按照普通的大小写转换规则处理。
#
# - 对于 content_id = 3：
#
# - 带连字符的单词 "modern-day" 转换为 "Modern-Day"。
#
# - "DATA" 转换为 "Data"。
#
# - 对于 content_id = 4：
#
# - "web-based" 转换为 "Web-Based"。
#
# - "FRONT-end" 转换为 "Front-End"。
#
# 提示：
#
# - content_text 仅包含英文字母、空格以及字符 \、@、-、/、^ 和 ,。
#
# 【算法思路】
# 在按空格切分单词的基础上，对包含连字符「-」的复合词需进一步按「-」切分，并对每一段单独执行首字母大写、其余字母小写的转换。
# 使用 text.split(' ') 保留原有空格结构，对每个单词判断是否存在连字符，转换后再依次用「-」与「 」拼接回结果列并重命名原列。
# 【图示推演】
# 输入: 「top-rated FR-ONT-end sql」
# 按空格切词 -> [「top-rated」, 「FR-ONT-end」, 「sql」]
# 连字符分段 -> 「top-rated」->「Top-Rated」, 「FR-ONT-end」->「Fr-Ont-End」
# 最终拼接   -> 「Top-Rated Fr-Ont-End Sql」
# 【复杂度分析】
# 时间复杂度：O(L)，其中 L 为所有行文本的总字符数。空间复杂度：O(L)。
# ============================================================================

import pandas as pd


def capitalize_content(user_content: pd.DataFrame) -> pd.DataFrame:
    def convert_text(text: str) -> str:
        return " ".join(
            (
                # 含连字符的单词按「-」分段后逐段首字母大写再拼接
                "-".join([part.capitalize() for part in word.split("-")])
                if "-" in word
                else word.capitalize()
            )
            # 按单空格切分以完整保留原有空格
            for word in text.split(" ")
        )

    user_content["converted_text"] = user_content["content_text"].apply(convert_text)
    # 将 content_text 重命名为 original_text 并按指定列顺序返回
    return user_content.rename(columns={"content_text": "original_text"})[
        ["content_id", "original_text", "converted_text"]
    ]
