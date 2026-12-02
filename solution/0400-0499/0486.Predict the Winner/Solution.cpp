// clang-format off
// ============================================================================
// 486. 预测赢家 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i, j) 为在子数组 nums[i..j] 上当前先手玩家相对于另一名玩家所能获得的最大净胜分差。
// 边界 i > j 时分差为 0；否则先手可选左端得 nums[i] - dfs(i+1, j) 或选右端得 nums[j] - dfs(i, j-1)，取二者较大值并记忆化缓存，最终判断 dfs(0, n-1) >= 0。
//
// 【图示推演】
// 以 nums = [1, 5, 2] 为例：
// dfs(0, 2) = max(1 - dfs(1, 2), 2 - dfs(0, 1))
// 其中 dfs(1, 2) = max(5-2, 2-5) = 3，dfs(0, 1) = max(1-5, 5-1) = 4
// 故 dfs(0, 2) = max(1 - 3, 2 - 4) = -2 < 0 -> 先手必败返回 false
//
// 【复杂度分析】
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)。
// ============================================================================
// clang-format on

class Solution {
public:
    bool predictTheWinner(vector<int>& nums) {
        int n = nums.size();
        vector<vector<int>> f(n, vector<int>(n));
        auto dfs = [&](this auto&& dfs, int i, int j) -> int {
            // 空区间无分可拿，分差为 0
            if (i > j) {
                return 0;
            }
            // 命中记忆化缓存则直接返回已算得的最优分差
            if (f[i][j]) {
                return f[i][j];
            }
            // 枚举拿左端或右端，减去对手在剩余区间的最优分差
            return f[i][j] = max(nums[i] - dfs(i + 1, j), nums[j] - dfs(i, j - 1));
        };
        return dfs(0, n - 1) >= 0;
    }
};