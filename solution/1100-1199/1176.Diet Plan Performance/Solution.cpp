// clang-format off
// ============================================================================
// 1176. 健身计划评估 - 方法一：前缀和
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
// 预处理长度为 n + 1 的前缀和数组 s，其中 s[i] 表示前 i 天的卡路里总和。
// 枚举每个连续 k 天子数组的起点 i ∈ [0, n - k]，在 O(1) 时间内求得区间和 t = s[i + k] - s[i]，若 t < lower 则减 1 分，若 t > upper 则加 1 分。
// 【图示推演】
// 以 calories = [1, 2, 3, 4, 5], k = 1, lower = 3, upper = 3 为例：
//   前缀和 s = [0, 1, 3, 6, 10, 15]
//   各窗口和 t = [1(<3: -1), 2(<3: -1), 3(0), 4(>3: +1), 5(>3: +1)]
//   总分 ans = -1 - 1 + 0 + 1 + 1 = 0。
// 【复杂度分析】
// 时间复杂度：O(n)，构造前缀和与枚举窗口各需线性时间；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    int dietPlanPerformance(vector<int>& calories, int k, int lower, int upper) {
        int n = calories.size();
        int s[n + 1];
        s[0] = 0;
        for (int i = 0; i < n; ++i) {
            // 构建前缀和数组 s[i+1] 表示前 i+1 天的总卡路里
            s[i + 1] = s[i] + calories[i];
        }
        int ans = 0;
        for (int i = 0; i < n - k + 1; ++i) {
            // O(1) 计算以 i 为起点的连续 k 天总卡路里
            int t = s[i + k] - s[i];
            // 根据区间和与 lower、upper 的关系增减总分
            if (t < lower) {
                --ans;
            } else if (t > upper) {
                ++ans;
            }
        }
        return ans;
    }
};