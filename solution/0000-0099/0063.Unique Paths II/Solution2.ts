// ============================================================================
// 63. 不同路径 II - 方法二：动态规划
//
// 【算法思路】
// 定义 f[i][j] 表示从左上角 (0, 0) 走到 (i, j) 的路径数。
// 第一列和第一行各自只能沿单一方向到达，一旦遇到障碍物，该格及其后续边界格均不可达（保持为 0）。
// 对于内部格子，若 obstacleGrid[i][j] == 0，则 f[i][j] = f[i - 1][j] + f[i][j - 1]；否则路径数为 0。
//
// 【图示推演】
// 以 obstacleGrid = [[0,0,0],[0,1,0],[0,0,0]] 为例：
// 1. 边界初始化：        2. 填内部表（遇到 1 保持 0）：
//    1  1  1                1  1  1
//    1  0  .       ==>      1  0  1
//    1  .  .                1  1  2  => 返回 f[2][2] = 2
//
// 【复杂度分析】
// 时间复杂度：O(mn)；空间复杂度：O(mn)。
// ============================================================================

function uniquePathsWithObstacles(obstacleGrid: number[][]): number {
    const m = obstacleGrid.length;
    const n = obstacleGrid[0].length;
    const f = Array.from({ length: m }, () => Array(n).fill(0));
    // 遍历第一列设置可达性，碰到障碍立即中断
    for (let i = 0; i < m; i++) {
        if (obstacleGrid[i][0] === 1) {
            break;
        }
        f[i][0] = 1;
    }
    // 遍历第一行设置可达性，碰到障碍立即中断
    for (let i = 0; i < n; i++) {
        if (obstacleGrid[0][i] === 1) {
            break;
        }
        f[0][i] = 1;
    }
    for (let i = 1; i < m; i++) {
        for (let j = 1; j < n; j++) {
            // 障碍格保持 0，跳过状态转移
            if (obstacleGrid[i][j] === 1) {
                continue;
            }
            // 非障碍格由上方和左方路径数汇总
            f[i][j] = f[i - 1][j] + f[i][j - 1];
        }
    }
    return f[m - 1][n - 1];
}
