// clang-format off
// ============================================================================
// 3225. 网格图操作后的最大分数 - 方法一：动态规划 + 前缀和
// 【算法思路】
// 设第 j 列从顶部染黑的格数为 k[j] ∈ [0, n]。第 j 列的白色格子若其左邻或右邻为黑格则计分，因此第 j 列总贡献为 max(0, s[j][max(k[j-1], k[j+1])] - s[j][k[j]])，其中 s[j][h] 为第 j 列前 h 行的前缀和。
// 设 f[h1][h2] 表示处理到第 j 列且 k[j]=h1、k[j-1]=h2 时的最大分数。枚举下一列高度 hp=k[j+1] 时，按 h2 <= hp 与 h2 > hp 分别用前缀最大值 pre 和后缀最大值 suf 优化，将每列转移从 O(n^3) 降至 O(n^2)。
// 【图示推演】
// 第 j 列高度 h1，左列高度 h2，右列高度 hp：
//   若 h2 <= hp：max(h2, hp) = hp -> 贡献固定为 max(0, s[j][hp]-s[j][h1])，取 pre[hp] = max_{h2<=hp} f[h1][h2]
//   若 h2 > hp：max(h2, hp) = h2 -> 贡献随 h2 变化，取 suf[hp+1] = max_{h2>hp} (f[h1][h2] + max(0, s[j][h2]-s[j][h1]))
// 转移：g[hp][h1] = max(pre[hp] + add, suf[hp+1])，最后补算第 n-1 列贡献。
// 【复杂度分析】
// 时间复杂度 O(n^3)，空间复杂度 O(n^2)，其中 n 为网格边长。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maximumScore(vector<vector<int>>& grid) {
        int n = grid.size();
        const long long inf = LLONG_MIN / 2;
        vector<vector<long long>> s(n, vector<long long>(n + 1));
        for (int j = 0; j < n; ++j) {
            for (int i = 0; i < n; ++i) {
                // 预处理每一列的纵向前缀和 s[j][i+1]
                s[j][i + 1] = s[j][i] + grid[i][j];
            }
        }
        vector<vector<long long>> f(n + 1, vector<long long>(n + 1, inf));
        for (int h = 0; h <= n; ++h) {
            f[h][0] = 0;
        }
        for (int j = 0; j < n - 1; ++j) {
            vector<vector<long long>> g(n + 1, vector<long long>(n + 1, inf));
            for (int h1 = 0; h1 <= n; ++h1) {
                vector<long long> pre(n + 2, inf), suf(n + 2, inf);
                pre[0] = f[h1][0];
                for (int h2 = 1; h2 <= n; ++h2) {
                    // pre[h2] 维护 h2 <= hp 时的最大 f[h1][h2]
                    pre[h2] = max(pre[h2 - 1], f[h1][h2]);
                }
                for (int h2 = n; h2 >= 0; --h2) {
                    long long v = f[h1][h2] == inf ? inf : f[h1][h2] + max(0LL, s[j][h2] - s[j][h1]);
                    // suf[h2] 维护 h2 > hp 时含第 j 列贡献的后缀最大值
                    suf[h2] = max(suf[h2 + 1], v);
                }
                for (int hp = 0; hp <= n; ++hp) {
                    long long add = max(0LL, s[j][hp] - s[j][h1]);
                    long long v1 = pre[hp] == inf ? inf : pre[hp] + add;
                    // 合并两种情况完成第 j 列到第 j+1 列的 O(1) 转移
                    g[hp][h1] = max(v1, suf[hp + 1]);
                }
            }
            f.swap(g);
        }
        long long ans = 0;
        for (int h1 = 0; h1 <= n; ++h1) {
            for (int h2 = 0; h2 <= n; ++h2) {
                if (f[h1][h2] != inf) {
                    ans = max(ans, f[h1][h2] + max(0LL, s[n - 1][h2] - s[n - 1][h1]));
                }
            }
        }
        return ans;
    }
};
