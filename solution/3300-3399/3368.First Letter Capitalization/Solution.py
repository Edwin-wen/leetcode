# ============================================================================
# 3368. 首字母大写 - 方法一：按空格切分与大小写转换
# 【算法思路】
# 题目要求将 content_text 中每个单词的首字母转为大写、其余字母转为小写，同时保留所有原有空格。
# 使用单个空格作为分隔符切分字符串（以保留连续空格对应的空串），对每个单词执行首字母大写与其余小写转换，最后再以空格拼接并重命名列即可。
# 【图示推演】
# 输入: 「the QUICK brown fox」
# 按 ' ' 切分 -> [「the」, 「QUICK」, 「brown」, 「fox」]
# 逐词转换   -> [「The」, 「Quick」, 「Brown」, 「Fox」]
# 按 ' ' 拼接 -> 「The Quick Brown Fox」
# 【复杂度分析】
# 时间复杂度：O(L)，其中 L 为所有行文本的总字符数。空间复杂度：O(L)。
# ============================================================================

import pandas as pd


def process_text(user_content: pd.DataFrame) -> pd.DataFrame:
    # 按单空格切分以保留所有原空格，对每个词调用 capitalize 后拼接
    user_content["converted_text"] = user_content["content_text"].apply(
        lambda text: " ".join(word.capitalize() for word in text.split(" "))
    )
    # 选取目标列并将 content_text 重命名为 original_text
    return user_content[["content_id", "content_text", "converted_text"]].rename(
        columns={"content_text": "original_text"}
    )
