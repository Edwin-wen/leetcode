// ============================================================================
// 2758. 下一天 - 方法一：Date 对象时间戳拷贝与日期加一
// 【题目描述】
// 请你编写一个有关日期对象的方法，使得任何日期对象都可以调用 date.nextDay() 方法，然后返回调用日期对象的下一天，格式为 YYYY-MM-DD 。
//
// 示例 1：
//
// 输入：date = "2014-06-20"
// 输出："2014-06-21"
// 解释：
// const date = new Date("2014-06-20");
// date.nextDay(); // "2014-06-21"
//
// 示例 2：
//
// 输入：date = "2017-10-31"
// 输出："2017-11-01"
// 解释：日期 2017-10-31 的下一天是 2017-11-01.
//
// Constraints:
//
// - new Date(date) 是一个有效的日期对象
//
// 【算法思路】
// 1. 通过 new Date(this.valueOf()) 复制当前日期对象，避免原地修改调用方实例。
// 2. 调用 date.setDate(date.getDate() + 1) 自动处理月末、年末及闰年进位。
// 3. 使用 toISOString().slice(0, 10) 格式化为 YYYY-MM-DD 字符串返回。
// 【图示推演】
// 例: date = new Date(「2017-10-31」)
// 拷贝副本 -> setDate(31 + 1) -> 自动进位为 2017-11-01
// toISOString() = 「2017-11-01T00:00:00.000Z」 -> slice(0, 10) = 「2017-11-01」
// 【复杂度分析】
// 时间复杂度：O(1)；空间复杂度：O(1)。
// ============================================================================

declare global {
    interface Date {
        nextDay(): string;
    }
}

Date.prototype.nextDay = function () {
    // 复制当前日期的时间戳，避免直接修改原 Date 对象
    const date = new Date(this.valueOf());
    // 日期加 1，由内置 Date 自动处理跨月、跨年与闰年
    date.setDate(date.getDate() + 1);
    // 截取 ISO 字符串前 10 位得到 YYYY-MM-DD 格式
    return date.toISOString().slice(0, 10);
};

/**
 * const date = new Date("2014-06-20");
 * date.nextDay(); // "2014-06-21"
 */
