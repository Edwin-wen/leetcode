# ============================================================================
# 2883. 删去丢失的数据 - 方法一：布尔过滤非空行
#
# 【算法思路】
# 题目指出仅 name 列存在缺失值，要求删除这些缺失行。
# 使用 students['name'].notnull() 生成非空布尔掩码，保留 name 不为空的所有行即可。
#
# 【图示推演】
# 输入：[(32, Piper, 5), (217, None, 19), (779, Georgia, 20)]
# notnull() 掩码 -> [True, False, True]
# 过滤后输出    -> [(32, Piper, 5), (779, Georgia, 20)]
#
# 【复杂度分析】
# - 时间复杂度：O(n)，扫描 name 列生成布尔掩码。
# - 空间复杂度：O(n)，存储掩码与过滤后的 DataFrame。
# ============================================================================

import pandas as pd


def dropMissingData(students: pd.DataFrame) -> pd.DataFrame:
    # 利用 notnull() 过滤掉 name 列为缺失值的行
    return students[students['name'].notnull()]
