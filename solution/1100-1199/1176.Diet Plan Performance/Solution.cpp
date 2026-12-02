// clang-format off
// ============================================================================
// 1176. 健身计划评估 - 方法一：前缀和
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