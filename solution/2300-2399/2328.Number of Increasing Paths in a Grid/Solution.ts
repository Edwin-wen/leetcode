// ============================================================================
// 2328. 网格图中递增路径的数目 - 方法一：记忆化搜索
// 【算法思路】
// 定义 dfs(i, j) 表示从格子 (i, j) 出发的严格递增路径总数，用二维数组 f 缓存已计算结果。
// 每个格子自身构成一条长度为 1 的路径，故初值为 1；再向四个相邻方向扩展，若邻居 (x, y) 严格大于 grid[i][j]，则累加 dfs(x, y) 并对 10^9 + 7 取模。
// 由于严格递增关系构成有向无环图（DAG），每个格子仅计算一次，最终将所有格子的 dfs(i, j) 之和取模即可。
// 【图示推演】
// grid = [[1, 1], [3, 4]]
// dfs(1,1)[值4] = 1 (无更大邻居)
// dfs(1,0)[值3] = 1 + dfs(1,1) = 2
// dfs(0,1)[值1] = 1 + dfs(1,1) = 2
// dfs(0,0)[值1] = 1 + dfs(1,0) = 3 => 总路径数 = 1 + 2 + 2 + 3 = 8
// 【复杂度分析】
// 时间复杂度：O(m * n)，每个格子最多计算一次，每次检查 4 个方向。
// 空间复杂度：O(m * n)，记忆化数组与递归栈最坏占用 O(m * n) 空间。
// ============================================================================

function countPaths(grid: number[][]): number {
    const mod = 1e9 + 7;
    const m = grid.length;
    const n = grid[0].length;
    const f = new Array(m).fill(0).map(() => new Array(n).fill(0));
    const dfs = (i: number, j: number): number => {
        if (f[i][j]) {
            // 记忆化命中直接返回
            return f[i][j];
        }
        let ans = 1;
        const dirs: number[] = [-1, 0, 1, 0, -1];
        for (let k = 0; k < 4; ++k) {
            const x = i + dirs[k];
            const y = j + dirs[k + 1];
            if (x >= 0 && x < m && y >= 0 && y < n && grid[i][j] < grid[x][y]) {
                // 枚举四邻域，向值严格更大的格子转移
                ans = (ans + dfs(x, y)) % mod;
            }
        }
        return (f[i][j] = ans);
    };
    let ans = 0;
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            // 累加所有格子出发的递增路径数目
            ans = (ans + dfs(i, j)) % mod;
        }
    }
    return ans;
}
