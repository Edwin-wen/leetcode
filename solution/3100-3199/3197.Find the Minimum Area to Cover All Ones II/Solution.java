// clang-format off
// ============================================================================
// 3197. 包含所有 1 的最小矩形面积 II - 方法一：枚举
//
// 【算法思路】
// 用 3 个不重叠的轴对齐矩形覆盖网格中所有 1，等价于用两条直线将网格划分为 3 个互不相交的子区域，再分别求每个子区域内所有 1 的最小外接矩形面积并求和。
// 将矩形切分为 3 块共有 6 种拓扑结构：两刀横切、两刀竖切、先横切再竖切上半部、先横切再竖切下半部、先竖切再横切左半部、先竖切再横切右半部。
// 编写辅助函数 f(i1, j1, i2, j2) 计算子区域内所有 1 的最小外接矩形面积，枚举所有合法切割线位置，取 6 种方案的最小面积和。
//
// 【图示推演】
// 6 种 3-分块拓扑示意：
//   (1) 三横条:  [ 上 ] ╱ [ 中 ] ╱ [ 下 ]
//   (2) 三竖条:  [ 左 | 中 | 右 ]
//   (3) 上二下一: [ 左上 | 右上 ] ╱ [ 下 ]
//   (4) 上一下二: [ 上 ] ╱ [ 左下 | 右下 ]
//   (5) 左二右一: [ 左上 ╱ 左下 | 右 ]
//   (6) 左一右二: [ 左 | 右上 ╱ 右下 ]
//
// 【复杂度分析】
// 时间复杂度：O(m^2 * n^2)，空间复杂度：O(1)，其中 m 和 n 分别为网格的行数和列数。
// ============================================================================
// clang-format on

class Solution {
    private final int inf = 1 << 30;
    private int[][] grid;

    public int minimumSum(int[][] grid) {
        this.grid = grid;
        int m = grid.length;
        int n = grid[0].length;
        int ans = m * n;

        for (int i1 = 0; i1 < m - 1; i1++) {
            for (int i2 = i1 + 1; i2 < m - 1; i2++) {
                // 枚举两次横向切割（三横条）
                ans = Math.min(
                    ans, f(0, 0, i1, n - 1) + f(i1 + 1, 0, i2, n - 1) + f(i2 + 1, 0, m - 1, n - 1));
            }
        }

        for (int j1 = 0; j1 < n - 1; j1++) {
            for (int j2 = j1 + 1; j2 < n - 1; j2++) {
                // 枚举两次纵向切割（三竖条）
                ans = Math.min(
                    ans, f(0, 0, m - 1, j1) + f(0, j1 + 1, m - 1, j2) + f(0, j2 + 1, m - 1, n - 1));
            }
        }

        for (int i = 0; i < m - 1; i++) {
            for (int j = 0; j < n - 1; j++) {
                // 枚举一横一竖的 4 种 T 型切割方案
                ans = Math.min(
                    ans, f(0, 0, i, j) + f(0, j + 1, i, n - 1) + f(i + 1, 0, m - 1, n - 1));
                ans = Math.min(
                    ans, f(0, 0, i, n - 1) + f(i + 1, 0, m - 1, j) + f(i + 1, j + 1, m - 1, n - 1));

                ans = Math.min(
                    ans, f(0, 0, i, j) + f(i + 1, 0, m - 1, j) + f(0, j + 1, m - 1, n - 1));
                ans = Math.min(
                    ans, f(0, 0, m - 1, j) + f(0, j + 1, i, n - 1) + f(i + 1, j + 1, m - 1, n - 1));
            }
        }
        return ans;
    }

    private int f(int i1, int j1, int i2, int j2) {
        int x1 = inf, y1 = inf;
        int x2 = -inf, y2 = -inf;
        for (int i = i1; i <= i2; i++) {
            for (int j = j1; j <= j2; j++) {
                if (grid[i][j] == 1) {
                    x1 = Math.min(x1, i);
                    y1 = Math.min(y1, j);
                    x2 = Math.max(x2, i);
                    y2 = Math.max(y2, j);
                }
            }
        }
        // 返回子区域内所有 1 的最小外接矩形面积
        return (x2 - x1 + 1) * (y2 - y1 + 1);
    }
}