// clang-format off
// ============================================================================
// 1690. 石子游戏 VII - 方法二：动态规划
// 【算法思路】
// 将记忆化搜索改写为自底向上的区间动态规划，f[i][j] 表示剩余区间 [i, j] 时当前先手相对后手的最大得分差值。
// 转移方程为 f[i][j] = max(s[j+1] - s[i+1] - f[i+1][j], s[j] - s[i] - f[i][j-1])，按 i 从大到小、j 从小到大递推即可保证子问题已计算。
// 【图示推演】
// 区间转移依赖方向（以 n = 5 为例）：
//   f[i][j] <--- f[i][j-1]  (移除右端 stones[j])
//      ^
//      |
//   f[i+1][j]               (移除左端 stones[i])
// 外层 i 从 n - 2 递减到 0，内层 j 从 i + 1 递增到 n - 1，最终返回 f[0][n - 1]。
// 【复杂度分析】
// 时间复杂度：O(n^2)；空间复杂度：O(n^2)，其中 n 为石子数量。
// ============================================================================
// clang-format on

class Solution {
public:
    int stoneGameVII(vector<int>& stones) {
        int n = stones.size();
        vector<int> s(n + 1);
        for (int i = 0; i < n; ++i) {
            // 预处理前缀和数组 s
            s[i + 1] = s[i] + stones[i];
        }
        vector<vector<int>> f(n, vector<int>(n));
        // 倒序枚举左端点 i，保证 f[i+1][j] 已计算
        for (int i = n - 2; i >= 0; --i) {
            for (int j = i + 1; j < n; ++j) {
                int a = s[j + 1] - s[i + 1] - f[i + 1][j];
                int b = s[j] - s[i] - f[i][j - 1];
                // 在移除左端与移除右端两种策略中取最大得分差
                f[i][j] = max(a, b);
            }
        }
        return f[0][n - 1];
    }
};
