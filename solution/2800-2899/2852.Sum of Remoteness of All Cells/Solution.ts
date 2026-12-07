// ============================================================================
// 2852. 所有单元格的远离程度之和 - 方法一：DFS
//
// 【算法思路】
// 先统计网格中所有非阻塞单元格（值 > 0）的总数 cnt。
// 用 DFS 遍历每个连通块，求出该连通块内所有格子的值之和 s 以及格子数量 t（同时原地置 0 标记已访问）。
// 该连通块的值之和 s 会被网格中其它所有 (cnt - t) 个非阻塞格子计入远离程度，因此该块对总答案的贡献为 (cnt - t) * s。
//
// 【图示推演】
// 以 grid = [[-1,1,-1],[5,-1,4],[-1,3,-1]] 为例：
//   非阻塞格子总数 cnt = 4，共 4 个独立连通块（各自 t = 1）：
//   块 {1}: (4-1)*1 = 3；块 {5}: (4-1)*5 = 15
//   块 {4}: (4-1)*4 = 12；块 {3}: (4-1)*3 = 9
//   总和 = 3 + 15 + 12 + 9 = 39
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，每个单元格最多被 DFS 访问一次。
// 空间复杂度：O(n^2)，最坏情况下递归栈深度为 O(n^2)。
// ============================================================================

function sumRemoteness(grid: number[][]): number {
    const n = grid.length;
    // 统计所有非阻塞单元格的总数 cnt
    let cnt = 0;
    for (const row of grid) {
        for (const x of row) {
            if (x > 0) {
                cnt++;
            }
        }
    }
    const dirs = [-1, 0, 1, 0, -1];
    const dfs = (i: number, j: number): [number, number] => {
        let s = grid[i][j];
        let t = 1;
        // 原地置 0 标记已访问
        grid[i][j] = 0;
        for (let k = 0; k < 4; ++k) {
            const [x, y] = [i + dirs[k], j + dirs[k + 1]];
            if (x >= 0 && x < n && y >= 0 && y < n && grid[x][y] > 0) {
                const [ss, tt] = dfs(x, y);
                s += ss;
                t += tt;
            }
        }
        return [s, t];
    };
    let ans = 0;
    for (let i = 0; i < n; ++i) {
        for (let j = 0; j < n; ++j) {
            if (grid[i][j] > 0) {
                const [s, t] = dfs(i, j);
                // 累加当前连通块对总远离程度的贡献 (cnt - t) * s
                ans += (cnt - t) * s;
            }
        }
    }
    return ans;
}
