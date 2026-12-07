// ============================================================================
// 2777. 日期范围生成器 - 方法一：生成器 + Date.prototype.setDate
// 【题目描述】
// 现给定起始日期 start 、结束日期 end 和正整数 step ，返回一个生成器对象，该生成器对象按照从 start 到 end（包括 start 和 end ）的范围生成日期。
//
// step 的值表示连续生成的日期之间的天数间隔。
//
// 所有日期都以字符串格式 YYYY-MM-DD 表示。
//
// 示例 1：
//
// 输入：start = "2023-04-01", end = "2023-04-04", step = 1
// 输出：["2023-04-01","2023-04-02","2023-04-03","2023-04-04"]
// 解释：
// const g = dateRangeGenerator(start, end, step);
// g.next().value // '2023-04-01'
// g.next().value // '2023-04-02'
// g.next().value // '2023-04-03'
// g.next().value // '2023-04-04'
//
// 示例 2：
//
// 输入：start = "2023-04-10", end = "2023-04-20", step = 3
// 输出：["2023-04-10","2023-04-13","2023-04-16","2023-04-19"]
// 解释：
// const g = dateRangeGenerator(start, end, step);
// g.next().value // '2023-04-10'
// g.next().value // '2023-04-13'
// g.next().value // '2023-04-16'
// g.next().value // '2023-04-19'
//
// 示例 3：
//
// 输入：start = "2023-04-10", end = "2023-04-10", step = 1
// 输出：["2023-04-10"]
// 解释：
// const g = dateRangeGenerator(start, end, step);
// g.next().value // '2023-04-10'
//
// 提示：
//
// - new Date(start) <= new Date(end)
//
// - start 和 end 的日期格式是 YYYY-MM-DD
//
// - 0 <= 结束日期与开始日期之间的天数差 <= 1500
//
// - 1 <= step <= 1000
//
// 【算法思路】
// 1. 将起始与结束字符串解析为 Date 对象 startDate 和 endDate，用 currentDate 追踪当前日期。
// 2. 当 currentDate <= endDate 时，通过 yield 产出 currentDate.toISOString().slice(0, 10)（YYYY-MM-DD）。
// 3. 调用 setDate(getDate() + step) 按步长推进日期，自动处理跨月、跨年与闰年。
// 【图示推演】
// 例: start = 「2023-04-10」, end = 「2023-04-20」, step = 3
// yield 「2023-04-10」 -> +3天 -> yield 「2023-04-13」
// -> +3天 -> yield 「2023-04-16」 -> +3天 -> yield 「2023-04-19」
// -> +3天变为 04-22 > 04-20 -> 生成器结束
// 【复杂度分析】
// 时间复杂度：单次 next() 为 O(1)；空间复杂度：O(1)。
// ============================================================================

function* dateRangeGenerator(start: string, end: string, step: number): Generator<string> {
    const startDate = new Date(start);
    const endDate = new Date(end);
    // 初始化当前游标日期为起始日期
    let currentDate = startDate;
    while (currentDate <= endDate) {
        // 按需产出当前日期的 YYYY-MM-DD 格式字符串
        yield currentDate.toISOString().slice(0, 10);
        // 将当前日期向后推进 step 天，由 Date 自动处理进位
        currentDate.setDate(currentDate.getDate() + step);
    }
}

/**
 * const g = dateRangeGenerator('2023-04-01', '2023-04-04', 1);
 * g.next().value; // '2023-04-01'
 * g.next().value; // '2023-04-02'
 * g.next().value; // '2023-04-03'
 * g.next().value; // '2023-04-04'
 * g.next().done; // true
 */
