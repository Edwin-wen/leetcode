// ============================================================================
// 2409. 统计共同度过的日子数 - 方法一：日期前缀和 + 区间求交
// 【算法思路】
// 「MM-DD」格式的字典序与日历先后顺序完全一致，因此两段闭区间的交集左端点为 max(arriveAlice, arriveBob)，右端点为 min(leaveAlice, leaveBob)。
// 预计算非闰年各月天数的前缀和数组 f，将交集两端点分别换算为一年中的第 d1 天与第 d2 天，闭区间交集长度即为 max(d2 - d1 + 1, 0)。
// 【图示推演】
// 以 Alice=[08-15, 08-18], Bob=[08-16, 08-19] 为例：
//   交集起点 start = max(08-15, 08-16) = 08-16 -> d1 = f[7] + 16 = 212 + 16 = 228
//   交集终点 end   = min(08-18, 08-19) = 08-18 -> d2 = f[7] + 18 = 212 + 18 = 230
//   共同天数 = max(230 - 228 + 1, 0) = 3
// 【复杂度分析】
// 时间复杂度：O(1)，仅涉及常数次字符串比较与算术运算。
// 空间复杂度：O(1)，月份前缀和数组长度为常数 12。
// ============================================================================

const f = [0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334];

function countDaysTogether(
    arriveAlice: string,
    leaveAlice: string,
    arriveBob: string,
    leaveBob: string,
): number {
    // 利用 MM-DD 字典序求两段区间的交集起止日期
    const start = arriveAlice > arriveBob ? arriveAlice : arriveBob;
    const end = leaveAlice < leaveBob ? leaveAlice : leaveBob;
    // 用前缀和换算为年内第几天并计算交集天数
    const d1 = f[Number(start.slice(0, 2)) - 1] + Number(start.slice(3));
    const d2 = f[Number(end.slice(0, 2)) - 1] + Number(end.slice(3));
    return Math.max(d2 - d1 + 1, 0);
}
