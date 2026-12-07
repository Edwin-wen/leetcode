// clang-format off
// ============================================================================
// 2651. 计算列车到站时间 - 方法一：数学
// 【题目描述】
// 给你一个正整数 arrivalTime 表示列车正点到站的时间（单位：小时），另给你一个正整数 delayedTime 表示列车延误的小时数。
//
// 返回列车实际到站的时间。
//
// 注意，该问题中的时间采用 24 小时制。
//
// 示例 1：
//
// 输入：arrivalTime = 15, delayedTime = 5
// 输出：20
// 解释：列车正点到站时间是 15:00 ，延误 5 小时，所以列车实际到站的时间是 15 + 5 = 20（20:00）。
//
// 示例 2：
//
// 输入：arrivalTime = 13, delayedTime = 11
// 输出：0
// 解释：列车正点到站时间是 13:00 ，延误 11 小时，所以列车实际到站的时间是 13 + 11 = 24（在 24 小时制中表示为 00:00 ，所以返回 0）。
//
// 提示：
//
// - 1 <= arrivaltime < 24
//
// - 1 <= delayedTime <= 24
//
// 【算法思路】
// 列车正点到站时间为 arrivalTime，延误 delayedTime 小时后总小时数为 arrivalTime + delayedTime。
// 由于采用 24 小时制（0~23），直接对 24 取模即可得到实际到站时间。
// 【图示推演】
// arrivalTime = 15, delayedTime = 5  -> (15 + 5) % 24 = 20
// arrivalTime = 13, delayedTime = 11 -> (13 + 11) % 24 = 0 (次日 00:00)
// arrivalTime = 23, delayedTime = 2  -> (23 + 2) % 24 = 1 (次日 01:00)
// 【复杂度分析】
// 时间复杂度：O(1)。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    int findDelayedArrivalTime(int arrivalTime, int delayedTime) {
        // 24 小时制下相加并对 24 取模
        return (arrivalTime + delayedTime) % 24;
    }
};