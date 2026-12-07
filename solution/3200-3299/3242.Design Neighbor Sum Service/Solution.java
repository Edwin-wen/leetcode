// clang-format off
// ============================================================================
// 3242. 设计相邻元素求和服务 - 方法一：哈希表
// 【题目描述】
// 给你一个 n x n 的二维数组 grid，它包含范围 [0, n^2 - 1] 内的不重复元素。
//
// 实现 neighborSum 类：
//
// - neighborSum(int [][]grid) 初始化对象。
//
// - int adjacentSum(int value) 返回在 grid 中与 value 相邻的元素之和，相邻指的是与 value 在上、左、右或下的元素。
//
// - int diagonalSum(int value) 返回在 grid 中与 value 对角线相邻的元素之和，对角线相邻指的是与 value 在左上、右上、左下或右下的元素。
//
// [图示见题面]
//
// 示例 1：
//
// 输入：
//
// ["neighborSum", "adjacentSum", "adjacentSum", "diagonalSum", "diagonalSum"]
//
// [[[[0, 1, 2], [3, 4, 5], [6, 7, 8]]], [1], [4], [4], [8]]
//
// 输出： [null, 6, 16, 16, 4]
//
// 解释：
//
// [图示见题面]
//
// - 1 的相邻元素是 0、2 和 4。
//
// - 4 的相邻元素是 1、3、5 和 7。
//
// - 4 的对角线相邻元素是 0、2、6 和 8。
//
// - 8 的对角线相邻元素是 4。
//
// 示例 2：
//
// 输入：
//
// ["neighborSum", "adjacentSum", "diagonalSum"]
//
// [[[[1, 2, 0, 3], [4, 7, 15, 6], [8, 9, 10, 11], [12, 13, 14, 5]]], [15], [9]]
//
// 输出： [null, 23, 45]
//
// 解释：
//
// [图示见题面]
//
// - 15 的相邻元素是 0、10、7 和 6。
//
// - 9 的对角线相邻元素是 4、12、14 和 15。
//
// 提示：
//
// - 3 <= n == grid.length == grid[0].length <= 10
//
// - 0 <= grid[i][j] <= n^2 - 1
//
// - 所有 grid[i][j] 值均不重复。
//
// - adjacentSum 和 diagonalSum 中的 value 均在范围 [0, n^2 - 1] 内。
//
// - 最多会调用 adjacentSum 和 diagonalSum 总共 2 * n^2 次。
//
// 【算法思路】
// 由于网格中元素互不相同，初始化时遍历 grid，用哈希表 d 记录每个值对应的坐标 (i, j)。
// 将上下左右四方向与对角线四方向分别压缩存储在 dirs[0] 和 dirs[1] 中，查询时 O(1) 取出坐标并遍历对应 4 个方向的合法邻居累加求和。
// 【图示推演】
// grid = [[0,1,2],[3,4,5],[6,7,8]]
// 哈希表 d: 4 -> (1, 1)
// adjacentSum(4): 方向 dirs[0] (-1,0),(0,1),(1,0),(0,-1) -> 1+5+7+3 = 16
// diagonalSum(4): 方向 dirs[1] (-1,1),(1,1),(1,-1),(-1,-1) -> 2+8+6+0 = 16
// 【复杂度分析】
// 初始化时间复杂度 O(mn)，单次查询时间复杂度 O(1)，空间复杂度 O(mn)。
// ============================================================================
// clang-format on

class NeighborSum {
    private int[][] grid;
    private final Map<Integer, int[]> d = new HashMap<>();
    // dirs[0] 表示上下左右四方向，dirs[1] 表示四条对角线方向
    private final int[][] dirs = {{-1, 0, 1, 0, -1}, {-1, 1, 1, -1, -1}};

    public NeighborSum(int[][] grid) {
        this.grid = grid;
        int m = grid.length, n = grid[0].length;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 预处理每个网格值到其坐标 (i, j) 的映射
                d.put(grid[i][j], new int[] {i, j});
            }
        }
    }

    public int adjacentSum(int value) {
        return cal(value, 0);
    }

    public int diagonalSum(int value) {
        return cal(value, 1);
    }

    private int cal(int value, int k) {
        int[] p = d.get(value);
        int s = 0;
        for (int q = 0; q < 4; ++q) {
            int x = p[0] + dirs[k][q], y = p[1] + dirs[k][q + 1];
            // 边界检查后累加合法邻居的值
            if (x >= 0 && x < grid.length && y >= 0 && y < grid[0].length) {
                s += grid[x][y];
            }
        }
        return s;
    }
}

/**
 * Your NeighborSum object will be instantiated and called as such:
 * NeighborSum obj = new NeighborSum(grid);
 * int param_1 = obj.adjacentSum(value);
 * int param_2 = obj.diagonalSum(value);
 */
