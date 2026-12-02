# ============================================================================
# 1360. 日期之间隔几天 - 方法一：数学
# 【算法思路】
# 将每个日期统一转换为距离基准年 1971-01-01 的累计天数，再取两者差值的绝对值。
# 累计天数由三部分组成：1971 到 year-1 逐年累加（闰年 366 天、平年 365 天）、1 月到 month-1 逐月累加（闰年二月 29 天），最后加上当月天数 day。
# 【图示推演】
# date1 = 「2019-06-29」, date2 = 「2019-06-30」
# calcDays(date1) = 1971..2018年天数 + 1..5月天数 + 29
# calcDays(date2) = 1971..2018年天数 + 1..5月天数 + 30
# abs(calcDays(date1) - calcDays(date2)) = 1
# 【复杂度分析】
# 时间复杂度：O(y + m)，空间复杂度：O(1)，其中 y 为距 1971 年的年数，m 为月份数。
# ============================================================================

class Solution:
    def daysBetweenDates(self, date1: str, date2: str) -> int:
        def isLeapYear(year: int) -> bool:
            # 闰年判定条件
            return year % 4 == 0 and (year % 100 != 0 or year % 400 == 0)

        def daysInMonth(year: int, month: int) -> int:
            days = [
                31,
                28 + int(isLeapYear(year)),
                31,
                30,
                31,
                30,
                31,
                31,
                30,
                31,
                30,
                31,
            ]
            return days[month - 1]

        def calcDays(date: str) -> int:
            year, month, day = map(int, date.split("-"))
            days = 0
            for y in range(1971, year):
                # 逐年累加 1971 到 year-1 的天数
                days += 365 + int(isLeapYear(y))
            for m in range(1, month):
                # 逐月累加当年 1 月到 month-1 的天数
                days += daysInMonth(year, m)
            days += day
            return days

        return abs(calcDays(date1) - calcDays(date2))
