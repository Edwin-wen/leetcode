// clang-format off
// ============================================================================
// 1176. 健身计划评估 - 方法二：滑动窗口
// 【题目描述】
// 一个节食者在第 i 天消耗 calories[i] 卡路里。
//
// 给定一个整数 k，对于 每个 连续的 k 天序列（对于所有的 0 <= i <= n-k，有 calories[i], calories[i+1], ..., calories[i+k-1]），他们想要知道 T，即在这 k 天序列期间消耗的总卡路里（calories[i] + calories[i+1] + ... + calories[i+k-1]）：
//
// - 如果 T < lower，那么这份计划相对糟糕，并失去 1 分；
//
// - 如果 T > upper，那么这份计划相对优秀，并获得 1 分；
//
// - 否则，这份计划普普通通，分值不做变动。
//
// 请返回统计完所有 calories.length 天后得到的总分作为评估结果。
//
// 注意：总分可能是负数。
//
// 示例 1：
//
// 输入：calories = [1,2,3,4,5], k = 1, lower = 3, upper = 3
// 输出：0
// 解释：calories[0], calories[1] < lower 而 calories[3], calories[4] > upper, 总分 = 0.
//
// 示例 2：
//
// 输入：calories = [3,2], k = 2, lower = 0, upper = 1
// 输出：1
// 解释：calories[0] + calories[1] > upper, 总分 = 1.
//
// 示例 3：
//
// 输入：calories = [6,5,0,0], k = 2, lower = 1, upper = 5
// 输出：0
// 解释：calories[0] + calories[1] > upper, calories[2] + calories[3] < lower, 总分 = 0.
//
// 提示：
//
// - 1 <= k <= calories.length <= 10^5
//
// - 0 <= calories[i] <= 20000
//
// - 0 <= lower <= upper
//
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
public:
    int dietPlanPerformance(vector<int>& calories, int k, int lower, int upper) {
        int n = calories.size();
        // 计算初始定长窗口 [0, k-1] 的总卡路里
        int s = accumulate(calories.begin(), calories.begin() + k, 0);
        int ans = 0;
        if (s < lower) {
            --ans;
        } else if (s > upper) {
            ++ans;
        }
        for (int i = k; i < n; ++i) {
            // 滑动窗口：右端移入新一天、左端移出过期一天
            s += calories[i] - calories[i - k];
            // 根据当前窗口总卡路里更新分数
            if (s < lower) {
                --ans;
            } else if (s > upper) {
                ++ans;
            }
        }
        return ans;
    }
};