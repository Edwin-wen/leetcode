// clang-format off
// ============================================================================
// 3894. 交通信号灯的颜色 - 方法一：模拟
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
