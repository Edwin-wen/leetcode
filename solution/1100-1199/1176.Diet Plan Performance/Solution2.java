// clang-format off
// ============================================================================
// 1176. 健身计划评估 - 方法二：滑动窗口
// 【算法思路】
// 维护长度为 k 的定长滑动窗口及其元素和 s，无需额外前缀和数组。
// 先计算首个窗口 [0, k-1] 的总卡路里并计分，随后每次右移一步加上 calories[i] 并减去 calories[i - k]，再根据 lower 与 upper 更新总分。
// 【图示推演】
// 以 calories = [6, 5, 0, 0], k = 2, lower = 1, upper = 5 为例：
//   [6, 5] 0  0 -> s = 11 > 5 -> ans = +1
//    6 [5, 0] 0 -> s = 5       -> ans = +1
//    6  5 [0, 0] -> s = 0 < 1 -> ans = 0 -> 返回 0。
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历数组；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public int dietPlanPerformance(int[] calories, int k, int lower, int upper) {
        int s = 0, n = calories.length;
        for (int i = 0; i < k; ++i) {
            // 统计初始窗口 [0, k-1] 的总卡路里
            s += calories[i];
        }
        int ans = 0;
        if (s < lower) {
            --ans;
        } else if (s > upper) {
            ++ans;
        }
        for (int i = k; i < n; ++i) {
            // 右移定长窗口并更新窗口和 s
            s += calories[i] - calories[i - k];
            // 按阈值规则对当前窗口计分
            if (s < lower) {
                --ans;
            } else if (s > upper) {
                ++ans;
            }
        }
        return ans;
    }
}