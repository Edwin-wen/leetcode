// clang-format off
// ============================================================================
// 991. 坏了的计算器 - 方法一：逆向计算
// 【题目描述】
// 在显示着数字 startValue 的坏计算器上，我们可以执行以下两种操作：
//
// - 双倍（Double）：将显示屏上的数字乘 2；
//
// - 递减（Decrement）：将显示屏上的数字减 1 。
//
// 给定两个整数 startValue 和 target 。返回显示数字 target 所需的最小操作数。
//
// 示例 1：
//
// 输入：startValue = 2, target = 3
// 输出：2
// 解释：先进行双倍运算，然后再进行递减运算 {2 -> 4 -> 3}.
//
// 示例 2：
//
// 输入：startValue = 5, target = 8
// 输出：2
// 解释：先递减，再双倍 {5 -> 4 -> 8}.
//
// 示例 3：
//
// 输入：startValue = 3, target = 10
// 输出：3
// 解释：先双倍，然后递减，再双倍 {3 -> 6 -> 5 -> 10}.
//
// 提示：
//
// - 1 <= startValue, target <= 10^9
//
// 【算法思路】
// 正向执行「乘 2」和「减 1」选择分支多，改为从 target 逆向推回 startValue，对应逆操作为「除以 2（仅偶数）」和「加 1」。
// 当 target > startValue 时，贪心优先让 target 缩小：若 target 为偶数直接除以 2，若为奇数只能先加 1 变成偶数；循环结束时 target <= startValue，只能通过不断减 1 到达，补上 startValue - target 步即可。
// 【图示推演】
// 示例：startValue = 3, target = 10
//   target=10 > 3，偶数 -> 除以 2 得 5（ans=1）
//   target=5  > 3，奇数 -> 加 1 得 6（ans=2）
//   target=6  > 3，偶数 -> 除以 2 得 3（ans=3）
//   循环结束，补上 3 - 3 = 0 步，总步数 ans = 3
// 【复杂度分析】
// 时间复杂度：O(log(target))，每两步至少使 target 减半。空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    int brokenCalc(int startValue, int target) {
        int ans = 0;
        while (startValue < target) {
            // 逆向操作：奇数先加 1 凑成偶数，偶数直接右移除以 2
            if (target & 1) {
                target++;
            } else {
                target >>= 1;
            }
            // 累加本次逆向操作步数
            ++ans;
        }
        // 当 target <= startValue 时，只能通过减 1 补齐差值
        ans += startValue - target;
        return ans;
    }
};