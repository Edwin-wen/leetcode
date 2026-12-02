// ============================================================================
// 1659. 最大化网格幸福感 - 方法二：轮廓线记忆化搜索
//
// 【算法思路】
// 按格子逐个搜索 pos = 0 .. m*n - 1，用长度为 n 的三进制数 pre 维护最近 n 个已填格子的状态（轮廓线）。
// 当前格 pos 的上方邻居状态为 up = pre / 3^(n-1)，左侧邻居状态为 left = pre % 3（第 0 列时为 0）。
// 枚举当前格填 0/1/2，滚动更新轮廓线 cur = (pre % 3^(n-1)) * 3 + i，累加自身幸福感与 h[up][i] + h[left][i] 后递归。
//
// 【图示推演】
//   假设 n = 3，轮廓线 pre 保存最近 3 格 [up, ..., left]：
//     当前格 pos 填 i 后，弹出最高位 up，低位左移并拼入 i -> cur = (pre % 3^(n-1)) * 3 + i
//     本步增量 = 自身(0/120/40) + h[up][i] + h[left][i]
//     递归求解 dfs(pos + 1, cur, nic, nec) 并取最大值
//
// 【复杂度分析】
// 时间复杂度：O(m * n * 3^n * ic * ec)，每个状态仅需枚举 3 种填法。
// 空间复杂度：O(m * n * 3^n * ic * ec)，记忆化搜索状态表空间。
// ============================================================================

function getMaxGridHappiness(
    m: number,
    n: number,
    introvertsCount: number,
    extrovertsCount: number,
): number {
    const p = 3 ** (n - 1);
    const h: number[][] = [
        [0, 0, 0],
        [0, -60, -10],
        [0, -10, 40],
    ];
    const memo: number[][][][] = Array(m * n)
        .fill(0)
        .map(() =>
            Array(p * 3)
                .fill(0)
                .map(() =>
                    Array(introvertsCount + 1)
                        .fill(0)
                        .map(() => Array(extrovertsCount + 1).fill(-1)),
                ),
        );
    const dfs = (pos: number, pre: number, ic: number, ec: number): number => {
        if (pos === m * n || (ic === 0 && ec === 0)) {
            return 0;
        }
        if (memo[pos][pre][ic][ec] !== -1) {
            return memo[pos][pre][ic][ec];
        }
        let ans = 0;
        // 轮廓线最高位为上方邻居状态 up
        const up = Math.floor(pre / p);
        // 轮廓线最低位为左侧邻居状态 left（第 0 列无左邻）
        const left = pos % n == 0 ? 0 : pre % 3;
        for (let i = 0; i < 3; ++i) {
            if ((i === 1 && ic === 0) || (i === 2 && ec === 0)) {
                continue;
            }
            // 滚动更新轮廓线，弹出 up 并拼入当前格状态 i
            const cur = (pre % p) * 3 + i;
            // 计算当前格与上、左邻居的幸福感修正
            const a = h[up][i] + h[left][i];
            const nic = i === 1 ? ic - 1 : ic;
            const nec = i === 2 ? ec - 1 : ec;
            const b = dfs(pos + 1, cur, nic, nec);
            const c = i === 1 ? 120 : i === 2 ? 40 : 0;
            ans = Math.max(ans, a + b + c);
        }
        return (memo[pos][pre][ic][ec] = ans);
    };
    return dfs(0, 0, introvertsCount, extrovertsCount);
}
