# ============================================================================
# 180. 连续出现的数字 - 方法一（Pandas）：滑动窗口
#
# 【算法思路】
# 在 Pandas DataFrame 中，利用长度为 3 的居中滑动窗口（rolling(window=3, center=True, min_periods=3)）检查连续 3 行。
# 对每个完整窗口判断去重元素个数 nunique() == 1，为真则表示连续出现三次相同数字，最后筛选并去重输出。
#
# 【图示推演】
# num = [1, 1, 1, 2, 1, 2, 2]
#   窗口[0..2]=[1,1,1] -> nunique=1 (命中)
#   窗口[1..3]=[1,1,2] -> nunique=2 (未命中)
#   筛选命中行 num 并 drop_duplicates() -> [1]
#
# 【复杂度分析】
# 时间复杂度：O(n)，线性滑动窗口扫描。
# 空间复杂度：O(n)，存储窗口标记列。
# ============================================================================

import pandas as pd


def consecutive_numbers(logs: pd.DataFrame) -> pd.DataFrame:
    all_the_same = lambda lst: lst.nunique() == 1
    logs["is_consecutive"] = (
        # 使用大小为 3 的居中滑动窗口检查每连续 3 行是否值完全一致
        logs["num"].rolling(window=3, center=True, min_periods=3).apply(all_the_same)
    )
    return (
        # 过滤出满足连续三次相同的值并去重，重命名为目标列名
        logs.query("is_consecutive == 1.0")[["num"]]
        .drop_duplicates()
        .rename(columns={"num": "ConsecutiveNums"})
    )
