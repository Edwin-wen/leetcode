// clang-format off
// ============================================================================
// 1185. 一周中的第几天 - 方法一：库函数
// 【算法思路】
// 直接调用语言标准库提供的公历日期对象，将 (year, month, day) 构造为日期并查询其对应的星期名称。
// 标准库内部已完整处理闰年与各月天数规则，代码简洁且不易出错。
// 【图示推演】
// 以 day = 31, month = 8, year = 2019 为例：
//   1. 构造公历日期对象 2019-08-31
//   2. 查询星期属性 -> 对应星期六
//   3. 返回 「Saturday」。
// 【复杂度分析】
// 时间复杂度：O(1)；空间复杂度：O(1)。
// ============================================================================
// clang-format on

import java.util.Calendar;

class Solution {
    private static final String[] WEEK
        = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};

    public static String dayOfTheWeek(int day, int month, int year) {
        Calendar calendar = Calendar.getInstance();
        // Calendar 的月份从 0 开始，需传入 month - 1
        calendar.set(year, month - 1, day);
        // DAY_OF_WEEK 返回 1(周日)~7(周六)，减 1 后查表
        return WEEK[calendar.get(Calendar.DAY_OF_WEEK) - 1];
    }
}