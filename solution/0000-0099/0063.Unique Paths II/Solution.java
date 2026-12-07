// clang-format off
// ============================================================================
// 63. 不同路径 II - 方法一：记忆化搜索
//
// 【题目描述】
// 给定一个 m x n 的整数数组 grid。一个机器人初始位于 左上角（即 grid[0][0]）。机器人尝试移动到 右下角（即 grid[m - 1][n - 1]）。机器人每次只能向下或者向右移动一步。
//
// 网格中的障碍物和空位置分别用 1 和 0 来表示。机器人的移动路径中不能包含 任何 有障碍物的方格。
//
// 返回机器人能够到达右下角的不同路径数量。
//
// 测试用例保证答案小于等于 2 * 10^9。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：obstacleGrid = [[0,0,0],[0,1,0],[0,0,0]]
// 输出：2
// 解释：3x3 网格的正中间有一个障碍物。
// 从左上角到右下角一共有 2 条不同的路径：
// 1. 向右 -> 向右 -> 向下 -> 向下
// 2. 向下 -> 向下 -> 向右 -> 向右
//
// 示例 2：
//
// [图示见题面]
//
// 输入：obstacleGrid = [[0,1],[0,0]]
// 输出：1
//
// 提示：
//
// - m == obstacleGrid.length
//
// - n == obstacleGrid[i].length
//
// - 1 <= m, n <= 100
//
// - obstacleGrid[i][j] 为 0 或 1
//
// 【算法思路】
// 设 dfs(i, j) 表示从位置 (i, j) 走到右下角 (m - 1, n - 1) 的合法路径数。
// 若越界或当前位置为障碍物（obstacleGrid[i][j] == 1），路径数为 0；若已到达终点，返回 1。
// 否则从下方 dfs(i + 1, j) 与右方 dfs(i, j + 1) 汇总路径数，并用缓存表 f[i][j] 记录结果避免重复计算。
//
// 【图示推演】
// 以 obstacleGrid = [[0,0,0],[0,1,0],[0,0,0]] 为例：
// dfs(0,0) -> dfs(1,0) + dfs(0,1)
//   dfs(1,0): 下(2,0)->(2,1)->(2,2)[1] + 右(1,1)[障碍:0] = 1
//   dfs(0,1): 下(1,1)[障碍:0] + 右(0,2)->(1,2)->(2,2)[1] = 1
// 汇总：dfs(0,0) = 1 + 1 = 2
//
// 【复杂度分析】
// 时间复杂度：O(mn)，每个格子至多被记忆化计算一次；空间复杂度：O(mn)，用于记忆化表和递归栈。
// ============================================================================
// clang-format on

class Solution {
    private Integer[][] f;
    private int[][] obstacleGrid;
    private int m;
    private int n;

    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        m = obstacleGrid.length;
        n = obstacleGrid[0].length;
        this.obstacleGrid = obstacleGrid;
        // 使用包装类型 Integer[][]，以 null 表示未计算状态
        f = new Integer[m][n];
        return dfs(0, 0);
    }

    private int dfs(int i, int j) {
        // 越界或遇障碍物则此路不通，返回 0
        if (i >= m || j >= n || obstacleGrid[i][j] == 1) {
            return 0;
        }
        // 成功抵达终点，返回 1
        if (i == m - 1 && j == n - 1) {
            return 1;
        }
        // 首次访问该状态时计算并缓存向下与向右之和
        if (f[i][j] == null) {
            f[i][j] = dfs(i + 1, j) + dfs(i, j + 1);
        }
        return f[i][j];
    }
}