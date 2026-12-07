// clang-format off
// ============================================================================
// 3225. 网格图操作后的最大分数 - 方法一：动态规划 + 前缀和
// 【题目描述】
// 给你一个大小为 n x n 的二维矩阵 grid ，一开始所有格子都是白色的。一次操作中，你可以选择任意下标为 (i, j) 的格子，并将第 j 列中从最上面到第 i 行所有格子改成黑色。
//
// 如果格子 (i, j) 为白色，且左边或者右边的格子至少一个格子为黑色，那么我们将 grid[i][j] 加到最后网格图的总分中去。
//
// 请你返回执行任意次操作以后，最终网格图的 最大 总分数。
//
// 示例 1：
//
// 输入：grid = [[0,0,0,0,0],[0,0,3,0,0],[0,1,0,0,0],[5,0,0,3,0],[0,0,0,0,2]]
//
// 输出：11
//
// 解释：
//
// [图示见题面]
//
// 第一次操作中，我们将第 1 列中，最上面的格子到第 3 行的格子染成黑色。第二次操作中，我们将第 4 列中，最上面的格子到最后一行的格子染成黑色。最后网格图总分为 grid[3][0] + grid[1][2] + grid[3][3] 等于 11 。
//
// 示例 2：
//
// 输入：grid = [[10,9,0,0,15],[7,1,0,8,0],[5,20,0,11,0],[0,0,0,1,2],[8,12,1,10,3]]
//
// 输出：94
//
// 解释：
//
// [图示见题面]
//
// 我们对第 1 ，2 ，3 列分别从上往下染黑色到第 1 ，4， 0 行。最后网格图总分为 grid[0][0] + grid[1][0] + grid[2][1] + grid[4][1] + grid[1][3] + grid[2][3] + grid[3][3] + grid[4][3] + grid[0][4] 等于 94 。
//
// 提示：
//
// - 1 <= n == grid.length <= 100
//
// - n == grid[i].length
//
// - 0 <= grid[i][j] <= 10^9
//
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
    public long maximumScore(int[][] grid) {
        int n = grid.length;
        final long inf = Long.MIN_VALUE / 2;
        long[][] s = new long[n][n + 1];
        for (int j = 0; j < n; ++j) {
            for (int i = 0; i < n; ++i) {
                // 计算每一列的纵向前缀和数组 s
                s[j][i + 1] = s[j][i] + grid[i][j];
            }
        }
        long[][] f = new long[n + 1][n + 1];
        for (long[] row : f) {
            Arrays.fill(row, inf);
        }
        for (int h = 0; h <= n; ++h) {
            f[h][0] = 0;
        }
        for (int j = 0; j < n - 1; ++j) {
            long[][] g = new long[n + 1][n + 1];
            for (long[] row : g) {
                Arrays.fill(row, inf);
            }
            for (int h1 = 0; h1 <= n; ++h1) {
                long[] pre = new long[n + 2];
                pre[0] = f[h1][0];
                for (int h2 = 1; h2 <= n; ++h2) {
                    // pre[h2] 记录左列高度不超过 h2 时的最大 DP 值
                    pre[h2] = Math.max(pre[h2 - 1], f[h1][h2]);
                }
                long[] suf = new long[n + 2];
                Arrays.fill(suf, inf);
                for (int h2 = n; h2 >= 0; --h2) {
                    long v = f[h1][h2] == inf ? inf : f[h1][h2] + Math.max(0, s[j][h2] - s[j][h1]);
                    // suf[h2] 记录左列高度大于 hp 时加上第 j 列得分的后缀最大值
                    suf[h2] = Math.max(suf[h2 + 1], v);
                }
                for (int hp = 0; hp <= n; ++hp) {
                    long add = Math.max(0, s[j][hp] - s[j][h1]);
                    long v1 = pre[hp] == inf ? inf : pre[hp] + add;
                    // 结合 pre 与 suf 在 O(1) 内转移到 g[hp][h1]
                    g[hp][h1] = Math.max(v1, suf[hp + 1]);
                }
            }
            f = g;
        }
        long ans = 0;
        for (int h1 = 0; h1 <= n; ++h1) {
            for (int h2 = 0; h2 <= n; ++h2) {
                if (f[h1][h2] != inf) {
                    ans = Math.max(ans, f[h1][h2] + Math.max(0, s[n - 1][h2] - s[n - 1][h1]));
                }
            }
        }
        return ans;
    }
}
