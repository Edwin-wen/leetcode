// ============================================================================
// 2328. 网格图中递增路径的数目 - 方法二：排序 + 动态规划
// 【算法思路】
// 为避免在长递增链上触发递归栈溢出，将所有格子按值 grid[i][j] 从大到小排序，按拓扑逆序迭代填表。
// 初始化每个格子的路径数 f[i][j] = 1；按值降序遍历时，所有严格更大的邻居 f[x][y] 均已计算完毕，直接累加 f[i][j] = (f[i][j] + f[x][y]) % mod。
// 最终将所有 f[i][j] 求和并对 10^9 + 7 取模即可。
// 【图示推演】
// grid = [[1, 1], [3, 4]] -> 按值降序: (4,1,1), (3,1,0), (1,0,0), (1,0,1)
// 处理 4: f[1][1] = 1
// 处理 3: f[1][0] = 1 + f[1][1] = 2
// 处理 (0,0)的1: f[0][0] = 1 + f[1][0] = 3; 处理 (0,1)的1: f[0][1] = 1 + f[1][1] = 2
// 总和 = 1 + 2 + 3 + 2 = 8
// 【复杂度分析】
// 时间复杂度：O(m * n * log(m * n))，排序所有 m * n 个格子占主导。
// 空间复杂度：O(m * n)，存储排序列表与二维 DP 表。
// ============================================================================

function countPaths(grid: number[][]): number {
    const mod = 1e9 + 7;
    const m = grid.length;
    const n = grid[0].length;
    const f: number[][] = Array.from({ length: m }, () => Array(n).fill(1));
    const cells: number[][] = [];
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            cells.push([grid[i][j], i, j]);
        }
    }
    // 按格子值降序排序以自顶向下（按值）迭代填表
    cells.sort((a, b) => b[0] - a[0]);
    const dirs = [-1, 0, 1, 0, -1];
    for (const [_, i, j] of cells) {
        for (let k = 0; k < 4; ++k) {
            const x = i + dirs[k];
            const y = j + dirs[k + 1];
            if (x >= 0 && x < m && y >= 0 && y < n && grid[i][j] < grid[x][y]) {
                // 累加严格更大邻居已计算的路径数
                f[i][j] = (f[i][j] + f[x][y]) % mod;
            }
        }
    }
    let ans = 0;
    for (const row of f) {
        for (const v of row) {
            // 汇总所有格子的递增路径数并取模
            ans = (ans + v) % mod;
        }
    }
    return ans;
}
