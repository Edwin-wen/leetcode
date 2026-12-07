// ============================================================================
// 3651. 带传送的最小路径成本 - 方法一：动态规划
// 【算法思路】
// 定义 f[t][i][j] 表示最多使用 t 次传送到达 (i, j) 的最小总成本。t = 0 时仅允许向右或向下普通移动，按行列顺序完成网格 DP 初始化。
// 对于第 t 次传送（1 <= t <= k），由于只能从值 >= grid[i][j] 的格子零成本传送到 (i, j)，先将所有格子按值分组并降序排序，扫描时维护前缀最小上一层代价 mn 并赋给本层同值格子，随后再做一次向右、向下的普通移动松弛；最终取所有 t ∈ [0, k] 中 f[t][m-1][n-1] 的最小值。
// 【图示推演】
// 示例 grid = [[1,3,3],[2,5,4],[4,3,5]], k = 2：
//   t=0 仅普通移动：f[0][1][1] = 2+5 = 7
//   t=1 按格值降序处理：值 5 组含 (1,1),(2,2)，mn = min(f[0][1][1], f[0][2][2]) = 7
//   通过传送得 f[1][2][2] = 7 -> 最终返回 7
// 【复杂度分析】
// 时间复杂度：O(mn(k + log(mn)))，排序不同格值与 k 轮网格转移；空间复杂度：O(kmn)。
// ============================================================================

function minCost(grid: number[][], k: number): number {
    const [m, n] = [grid.length, grid[0].length];
    const INF = 1e18;

    const f: number[][][] = Array.from({ length: k + 1 }, () =>
        Array.from({ length: m }, () => Array(n).fill(INF)),
    );

    f[0][0][0] = 0;
    for (let i = 0; i < m; i++) {
        for (let j = 0; j < n; j++) {
            // t=0 层仅通过向右或向下普通移动初始化最小成本
            if (i > 0) f[0][i][j] = Math.min(f[0][i][j], f[0][i - 1][j] + grid[i][j]);
            if (j > 0) f[0][i][j] = Math.min(f[0][i][j], f[0][i][j - 1] + grid[i][j]);
        }
    }

    const g = new Map<number, Array<[number, number]>>();
    for (let i = 0; i < m; i++) {
        for (let j = 0; j < n; j++) {
            const x = grid[i][j];
            if (!g.has(x)) {
                g.set(x, []);
            }
            g.get(x)!.push([i, j]);
        }
    }

    // 将所有不同格值降序排列，便于按值从大到小转移传送
    const keys = Array.from(g.keys()).sort((a, b) => b - a);

    for (let t = 1; t <= k; t++) {
        let mn = INF;

        for (const key of keys) {
            const pos = g.get(key)!;
            for (const [x, y] of pos) {
                // 维护所有值 >= key 的格子在上一层的最小到达成本 mn
                mn = Math.min(mn, f[t - 1][x][y]);
            }
            for (const [x, y] of pos) {
                f[t][x][y] = mn;
            }
        }

        for (let i = 0; i < m; i++) {
            for (let j = 0; j < n; j++) {
                if (i > 0) {
                    // 第 t 次传送后再进行向右、向下的普通移动松弛
                    f[t][i][j] = Math.min(f[t][i][j], f[t][i - 1][j] + grid[i][j]);
                }
                if (j > 0) {
                    f[t][i][j] = Math.min(f[t][i][j], f[t][i][j - 1] + grid[i][j]);
                }
            }
        }
    }

    let ans = INF;
    for (let t = 0; t <= k; t++) {
        ans = Math.min(ans, f[t][m - 1][n - 1]);
    }
    return ans;
}
