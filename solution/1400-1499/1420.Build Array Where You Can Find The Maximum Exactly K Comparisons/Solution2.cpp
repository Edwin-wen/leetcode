// clang-format off
// ============================================================================
// 1420. 生成数组 - 方法二：前缀和优化
// 【算法思路】
// 在方法一中，刷新最大值的转移项 sum_{j0=1}^{j-1} dp[i-1][c-1][j0] 是关于 j 的前缀和；随着 j 从 1 到 m 递增，只需用变量 prefix 实时累加 dp[c-1][j-1]，即可将内层求和从 O(m) 降为 O(1)。
// 此外，第 i 层状态仅依赖第 i - 1 层，因此使用滚动二维数组 dp 与 nxt 交替更新，将空间复杂度从 O(n * k * m) 降为 O(k * m)。
// 【图示推演】
// 固定长度 i 和代价 c，按 j = 1..m 递推:
//   prefix_j = prefix_{j-1} + dp[c-1][j-1]  (即所有 j0 < j 的方案数之和)
//   nxt[c][j] = (dp[c][j] * j + prefix_j) % mod
// 每完成一层长度 i 后交换 dp 与 nxt，最终累加 dp[k][1..m] 即得答案
// 【复杂度分析】
// 时间复杂度：O(n * k * m)，前缀和优化消除了内层 O(m) 枚举。
// 空间复杂度：O(k * m)，滚动数组仅保留相邻两层状态。
// ============================================================================
// clang-format on

class Solution {
public:
    int numOfArrays(int n, int m, int k) {
        if (k == 0) return 0;
        constexpr int mod = 1e9 + 7;
        vector<vector<long long>> dp(k + 1, vector<long long>(m + 1));
        // 初始化长度为 1、代价为 1 的状态
        for (int j = 1; j <= m; ++j) dp[1][j] = 1;
        for (int i = 2; i <= n; ++i) {
            vector<vector<long long>> nxt(k + 1, vector<long long>(m + 1));
            for (int c = 1; c <= min(i, k); ++c) {
                long long prefix = 0;
                for (int j = 1; j <= m; ++j) {
                    // 维护前驱代价 c-1 在 [1, j-1] 上的前缀和
                    prefix = (prefix + dp[c - 1][j - 1]) % mod;
                    // O(1) 合并「不刷新最大值」与「刷新最大值为 j」两种转移
                    nxt[c][j] = (dp[c][j] * j + prefix) % mod;
                }
            }
            dp.swap(nxt);
        }
        long long ans = 0;
        for (int j = 1; j <= m; ++j) ans = (ans + dp[k][j]) % mod;
        return ans;
    }
};
