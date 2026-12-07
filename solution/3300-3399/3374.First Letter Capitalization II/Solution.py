# ============================================================================
# 3374. 首字母大写 II - 方法一：按空格与连字符分层切分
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
