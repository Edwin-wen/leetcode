// clang-format off
// ============================================================================
// 1360. 日期之间隔几天 - 方法一：数学
// 【题目描述】
// 请你编写一个程序来计算两个日期之间隔了多少天。
//
// 日期以字符串形式给出，格式为 YYYY-MM-DD，如示例所示。
//
// 示例 1：
//
// 输入：date1 = "2019-06-29", date2 = "2019-06-30"
// 输出：1
//
// 示例 2：
//
// 输入：date1 = "2020-01-15", date2 = "2019-12-31"
// 输出：15
//
// 提示：
//
// - 给定的日期是 1971 年到 2100 年之间的有效日期。
//
// 【算法思路】
// 将每个日期统一转换为距离基准年 1971-01-01 的累计天数，再取两者差值的绝对值。
// 累计天数由三部分组成：1971 到 year-1 逐年累加（闰年 366 天、平年 365 天）、1 月到 month-1 逐月累加（闰年二月 29 天），最后加上当月天数 day。
// 【图示推演】
// date1 = 「2019-06-29」, date2 = 「2019-06-30」
// calcDays(date1) = 1971..2018年天数 + 1..5月天数 + 29
// calcDays(date2) = 1971..2018年天数 + 1..5月天数 + 30
// abs(calcDays(date1) - calcDays(date2)) = 1
// 【复杂度分析】
// 时间复杂度：O(y + m)，空间复杂度：O(1)，其中 y 为距 1971 年的年数，m 为月份数。
// ============================================================================
// clang-format on

class Solution {
    public int daysBetweenDates(String date1, String date2) {
        return Math.abs(calcDays(date1) - calcDays(date2));
    }

    private boolean isLeapYear(int year) {
        // 闰年判定公式
        return year % 4 == 0 && (year % 100 != 0 || year % 400 == 0);
    }

    private int daysInMonth(int year, int month) {
        int[] days = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        // 若为闰年则二月天数加 1
        days[1] += isLeapYear(year) ? 1 : 0;
        return days[month - 1];
    }

    private int calcDays(String date) {
        int year = Integer.parseInt(date.substring(0, 4));
        int month = Integer.parseInt(date.substring(5, 7));
        int day = Integer.parseInt(date.substring(8));
        int days = 0;
        for (int y = 1971; y < year; ++y) {
            // 累加从 1971 年到 year-1 年的总天数
            days += isLeapYear(y) ? 366 : 365;
        }
        for (int m = 1; m < month; ++m) {
            days += daysInMonth(year, m);
        }
        days += day;
        return days;
    }
}