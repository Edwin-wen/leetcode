// clang-format off
// ============================================================================
// 2291. 最大股票收益 - 方法二：动态规划（空间优化）
//
// 【算法思路】
// 由于 0-1 背包中第 i 行状态仅依赖第 i - 1 行，可将二维数组压缩为一维数组 f[0..budget]。
// 内层预算 j 必须从 budget 倒序遍历至 present[i]，保证更新 f[j] 时用到的 f[j - present[i]] 仍为上一轮状态，避免同一支股票被重复购买。
//
// 【图示推演】
// 以 present = [2, 2, 5], future = [3, 4, 10], budget = 6 为例：
//   初值 f = [0, 0, 0, 0, 0, 0, 0]
//   股票 0 (价2, 利1): f = [0, 0, 1, 1, 1, 1, 1]
//   股票 1 (价2, 利2): 倒序更新 -> f = [0, 0, 2, 2, 3, 3, 3]
//   股票 2 (价5, 利5): 倒序更新 -> f[5]=5, f[6]=5 -> 返回 f[6] = 5。
//
// 【复杂度分析】
// 时间复杂度：O(n * budget)，其中 n 为股票数量，budget 为预算上限。
// 空间复杂度：O(budget)，仅使用一维滚动数组 f。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximumProfit(vector<int>& present, vector<int>& future, int budget) {
        int n = present.size();
        int f[budget + 1];
        memset(f, 0, sizeof f);
        for (int i = 0; i < n; ++i) {
            int a = present[i], b = future[i];
            // 倒序遍历预算 j，确保每支股票最多被购买一次
            for (int j = budget; j >= a; --j) {
                // 状态转移：取不买与买入当前股票收益的较大值
                f[j] = max(f[j], f[j - a] + b - a);
            }
        }
        return f[budget];
    }
};