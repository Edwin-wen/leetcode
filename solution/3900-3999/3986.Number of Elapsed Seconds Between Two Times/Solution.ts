// ============================================================================
// 3986. 统计起止时间经过的秒数 - 方法一：模拟
// 【算法思路】
// 题目保证 startTime 与 endTime 均为同一天内的合法时间，且 endTime 不早于 startTime，无需考虑跨日情况。
// 定义一个辅助函数 f(s)，按固定下标解析出小时 HH、分钟 MM、秒 SS，将其统一换算为距离 00:00:00 经过的总秒数 HH * 3600 + MM * 60 + SS，返回 f(endTime) - f(startTime) 即可。
// 【图示推演】
// 示例：startTime = 「12:34:56」, endTime = 「13:00:00」
//   f(「12:34:56」) = 12 * 3600 + 34 * 60 + 56 = 45296 秒
//   f(「13:00:00」) = 13 * 3600 +  0 * 60 +  0 = 46800 秒
//   差值 = 46800 - 45296 = 1504 秒。
// 【复杂度分析】
// 时间复杂度 O(1)，空间复杂度 O(1)。
// ============================================================================

function secondsBetweenTimes(startTime: string, endTime: string): number {
    // 返回结束时间与开始时间换算为秒后的差值
    return f(endTime) - f(startTime);
}

function f(s: string): number {
    // 解析 HH、MM、SS 并计算自 00:00:00 起的总秒数
    return parseInt(s.slice(0, 2)) * 3600 + parseInt(s.slice(3, 5)) * 60 + parseInt(s.slice(6));
}
