# ============================================================================
# 197. 上升的温度 - 方法一：自连接 + DATEDIFF
#
# 【算法思路】
# 题目要求找出比「昨天」（日历日期恰好早一天）温度更高的日期 id，注意输入记录的日期可能不连续且乱序。
# 将 Weather 表自连接为 w1（今天）与 w2（昨天），用 DATEDIFF(w1.recordDate, w2.recordDate) = 1 精确对齐相差一天的两行，同时要求 w1.temperature > w2.temperature。
#
# 【图示推演】
# Weather：[(1, 01-01, 10), (2, 01-02, 25), (3, 01-03, 20), (4, 01-04, 30)]
# 匹配 DATEDIFF(w1, w2) = 1 且 w1.temp > w2.temp：
#   w1=(2, 01-02, 25) vs w2=(1, 01-01, 10) -> 25 > 10（输出 id=2）
#   w1=(3, 01-03, 20) vs w2=(2, 01-02, 25) -> 20 <= 25（过滤）
#   w1=(4, 01-04, 30) vs w2=(3, 01-03, 20) -> 30 > 20（输出 id=4）
#
# 【复杂度分析】
# - 时间复杂度：O(n^2) 最坏情况或 O(n log n)╱O(n)（取决于日期索引与连接计划，n 为天气记录数）。
# - 空间复杂度：O(1) 额外查询辅助空间（不计输出）。
#
# 【语言实现说明】
# Python 实现未做自连接，而是先按 recordDate 升序排列，再用 Pandas 的 diff() 同时校验相邻两行温度差 > 0 且日期差恰好为 1 天。
# ============================================================================

import pandas as pd


def rising_temperature(weather: pd.DataFrame) -> pd.DataFrame:
    # 输入日期未必有序，必须先按 recordDate 升序排列后再做相邻差分
    weather.sort_values(by="recordDate", inplace=True)
    return weather[
        # 同时校验温度比上一行高且日期恰好相差 1 天（排除日期断档导致的跨天误判）
        (weather.temperature.diff() > 0) & (weather.recordDate.diff().dt.days == 1)
    ][["id"]]
