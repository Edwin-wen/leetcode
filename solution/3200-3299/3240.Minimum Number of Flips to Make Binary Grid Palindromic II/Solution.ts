// ============================================================================
// 3240. 最少翻转次数使二进制矩阵回文 II - 方法一：分类讨论
// 【算法思路】
// 所有行和列同时回文时，矩阵四角对称的 4 个格子必须全为 0 或全为 1（均贡献 4 的倍数个 1），每组 4 元组的最小翻转次数为 min(cnt1, 4 - cnt1)。
// 若 m 和 n 均为奇数，正中心格子必须为 0；对于奇数维度的中间行和中间列，统计对称位置同为 1 的格子总数 cnt1 及对称位置不同的对数 diff：若 cnt1 % 4 == 0 或 diff > 0，只需 diff 次翻转即可凑出 4 的倍数，否则需额外翻转 2 次。
// 【图示推演】
// 示例: grid = [[1,0,0],[0,1,0],[0,0,1]] (3x3)
// 四角 (0,0),(2,0),(0,2),(2,2): 含 2 个 1 -> min(2, 2) = 2 次
// 正中心 (1,1)=1 -> 必须翻为 0 (+1 次)
// 中间行/列对称对均为 (0,0) -> cnt1=0, diff=0 -> 需 +0 次
// 总计 ans = 2 + 1 + 0 = 3
// 【复杂度分析】
// 时间复杂度 O(mn)，空间复杂度 O(1)，其中 m 和 n 分别为矩阵的行数和列数。
// ============================================================================

function minFlips(grid: number[][]): number {
    const m = grid.length;
    const n = grid[0].length;
    let ans = 0;

    for (let i = 0; i < Math.floor(m / 2); i++) {
        for (let j = 0; j < Math.floor(n / 2); j++) {
            const x = m - i - 1;
            const y = n - j - 1;
            const cnt1 = grid[i][j] + grid[x][j] + grid[i][y] + grid[x][y];
            // 四角对称的 4 个格子统一为全 0 或全 1，取较小翻转代价
            ans += Math.min(cnt1, 4 - cnt1);
        }
    }

    if (m % 2 === 1 && n % 2 === 1) {
        // 行列均为奇数时，正中心格子必须翻为 0
        ans += grid[Math.floor(m / 2)][Math.floor(n / 2)];
    }

    let diff = 0,
        cnt1 = 0;

    if (m % 2 === 1) {
        for (let j = 0; j < Math.floor(n / 2); j++) {
            if (grid[Math.floor(m / 2)][j] === grid[Math.floor(m / 2)][n - j - 1]) {
                cnt1 += grid[Math.floor(m / 2)][j] * 2;
            } else {
                diff += 1;
            }
        }
    }

    if (n % 2 === 1) {
        for (let i = 0; i < Math.floor(m / 2); i++) {
            if (grid[i][Math.floor(n / 2)] === grid[m - i - 1][Math.floor(n / 2)]) {
                cnt1 += grid[i][Math.floor(n / 2)] * 2;
            } else {
                diff += 1;
            }
        }
    }

    // 若中轴同为 1 的个数模 4 余 2 且无 diff 可调节，需额外翻转 2 次
    ans += cnt1 % 4 === 0 || diff > 0 ? diff : 2;
    return ans;
}
