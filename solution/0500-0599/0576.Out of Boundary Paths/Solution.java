// clang-format off
// ============================================================================
// 576. 出界的路径数 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i, j, k) 表示球位于 (i, j) 且最多还能移动 k 步时，移出网格边界的路径数。
// 若当前位置已越界且 k >= 0，说明成功出界计 1 条路径；否则若仍在网格内但 k <= 0，计 0。
// 通过记忆化缓存状态 (i, j, k)，向四个方向转移并对 10^9 + 7 取模。
//
// 【图示推演】
//   m=2, n=2, maxMove=2, 起点 (0,0):
//   k=2: (0,0) 出界 2 条 (-1,0), (0,-1); 内部转移到 (1,0), (0,1) 且 k=1
//   k=1: (1,0) 出界 2 条 (2,0), (1,-1); (0,1) 出界 2 条 (-1,1), (0,2)
//   合计出界路径数 = 2 + 2 + 2 = 6
//
// 【复杂度分析】
// 时间复杂度 O(m * n * maxMove)，空间复杂度 O(m * n * maxMove)。
//
// 【语言实现说明】
// 使用包装类型数组 Integer[][][] 存储记忆化结果，以 null 区分未计算状态与方案数为 0 的状态。
// ============================================================================
// clang-format on

class Solution {
    private int m, n;
    private Integer[][][] f;
    private final int mod = (int) 1e9 + 7;

    public int findPaths(int m, int n, int maxMove, int startRow, int startColumn) {
        this.m = m;
        this.n = n;
        f = new Integer[m][n][maxMove + 1];
        return dfs(startRow, startColumn, maxMove);
    }

    private int dfs(int i, int j, int k) {
        // 球移出网格边界则返回 1
        if (i < 0 || i >= m || j < 0 || j >= n) {
            return k >= 0 ? 1 : 0;
        }
        if (k <= 0) {
            return 0;
        }
        // 若状态已被缓存则直接返回结果
        if (f[i][j][k] != null) {
            return f[i][j][k];
        }
        int ans = 0;
        final int[] dirs = {-1, 0, 1, 0, -1};
        // 向四邻域格子递归搜索并按 10^9 + 7 取模累加
        for (int d = 0; d < 4; ++d) {
            int x = i + dirs[d], y = j + dirs[d + 1];
            ans = (ans + dfs(x, y, k - 1)) % mod;
        }
        return f[i][j][k] = ans;
    }
}
