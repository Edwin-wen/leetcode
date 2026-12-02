// ============================================================================
// 63. 不同路径 II - 方法一：记忆化搜索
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

function uniquePathsWithObstacles(obstacleGrid: number[][]): number {
    const m = obstacleGrid.length;
    const n = obstacleGrid[0].length;
    // 初始化记忆化数组 f，-1 代表尚未求解
    const f: number[][] = Array.from({ length: m }, () => Array(n).fill(-1));
    const dfs = (i: number, j: number): number => {
        // 越界或障碍格返回 0
        if (i >= m || j >= n || obstacleGrid[i][j] === 1) {
            return 0;
        }
        // 到达终点返回 1
        if (i === m - 1 && j === n - 1) {
            return 1;
        }
        // 计算并缓存向下和向右的路径总数
        if (f[i][j] === -1) {
            f[i][j] = dfs(i + 1, j) + dfs(i, j + 1);
        }
        return f[i][j];
    };
    return dfs(0, 0);
}
