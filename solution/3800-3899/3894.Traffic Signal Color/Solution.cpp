// clang-format off
// ============================================================================
// 3894. 交通信号灯的颜色 - 方法一：模拟
// 【题目描述】
// 给你一个整数 timer，表示交通信号灯上的剩余时间（以秒为单位）。
//
// 信号灯遵循以下规则：
//
// - 如果 timer == 0，信号灯为 "Green"
//
// - 如果 timer == 30，信号灯为 "Orange"
//
// - 如果 30 < timer <= 90，信号灯为 "Red"
//
// 返回信号灯的当前状态。如果均不满足上述条件，返回 "Invalid"。
//
// 示例 1：
//
// 输入： timer = 60
//
// 输出： "Red"
//
// 解释：
//
// 因为 timer = 60，且 30 < timer <= 90，所以答案是 "Red"。
//
// 示例 2：
//
// 输入： timer = 5
//
// 输出： "Invalid"
//
// 解释：
//
// 因为 timer = 5，不满足任何给定的条件，所以答案是 "Invalid"。
//
// 提示：
//
// - 0 <= timer <= 1000
//
// 【算法思路】
// 题目给出的三种信号灯状态条件彼此互斥：timer == 0 对应 Green，timer == 30 对应 Orange，30 < timer <= 90 对应 Red。
// 直接按上述条件依次分支判断并返回对应字符串，若均不满足则返回 Invalid。
// 【图示推演】
// 按 timer 取值区间映射灯色：
//   timer = 0        -> 「Green」
//   timer = 30       -> 「Orange」
//   30 < timer <= 90 -> 「Red」（如 timer = 60 返回 「Red」）
//   其余取值         -> 「Invalid」（如 timer = 5 返回 「Invalid」）
// 【复杂度分析】
// 时间复杂度：O(1)，空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    string trafficSignal(int timer) {
        // 按题目互斥条件依次判断 Green / Orange / Red
        if (timer == 0) {
            return "Green";
        }
        if (timer == 30) {
            return "Orange";
        }
        if (timer > 30 && timer <= 90) {
            return "Red";
        }
        // 不满足任何有效区间时返回 Invalid
        return "Invalid";
    }
};
