// clang-format off
// ============================================================================
// 2304. 网格中的最小路径代价 - 方法一：动态规划
// 【算法思路】
// 定义 f[i][j] 表示从第 0 行出发到达第 i 行第 j 列的最小路径代价。
// 第 i 行第 j 列只能从第 i-1 行的任意一列 k 转移而来，转移代价为移动代价 moveCost[grid[i-1][k]][j] 加上当前格值 grid[i][j]。
// 由于每行状态仅依赖上一行，使用滚动数组 f 与 g 交替更新，将空间复杂度优化至 O(n)。
// 【图示推演】
// grid = [[5,3], [4,0], [2,1]]
// 行 0: f = [5, 3]
// 行 1: g[0] = min(5+mc[5][0], 3+mc[3][0]) + 4 = min(19,21)+4 = 23
//       g[1] = min(5+mc[5][1], 3+mc[3][1]) + 0 = min(8,9)+0 = 8  => f = [23, 8]
// 行 2: g[0] = min(23+mc[4][0], 8+mc[0][0]) + 2 = 19
//       g[1] = min(23+mc[4][1], 8+mc[0][1]) + 1 = 17  => 答案 min(19, 17) = 17
// 【复杂度分析】
// 时间复杂度：O(m * n^2)，共 m-1 次行转移，每次枚举 n * n 对列。
// 空间复杂度：O(n)，滚动数组仅保存当前行与上一行状态。
// ============================================================================
// clang-format on

class Solution {
    public int minPathCost(int[][] grid, int[][] moveCost) {
        int m = grid.length, n = grid[0].length;
        // 以首行格值初始化第 0 行的最小路径代价
        int[] f = grid[0];
        final int inf = 1 << 30;
        for (int i = 1; i < m; ++i) {
            int[] g = new int[n];
            Arrays.fill(g, inf);
            for (int j = 0; j < n; ++j) {
                for (int k = 0; k < n; ++k) {
                    // 尝试从上一行第 k 列转移到当前行第 j 列并取最小代价
                    g[j] = Math.min(g[j], f[k] + moveCost[grid[i - 1][k]][j] + grid[i][j]);
                }
            }
            // 滚动数组更新为当前行结果
            f = g;
        }

        // return Arrays.stream(f).min().getAsInt();
        int ans = inf;
        for (int v : f) {
            // 遍历最后一行状态求全局最小路径代价
            ans = Math.min(ans, v);
        }
        return ans;
    }
}