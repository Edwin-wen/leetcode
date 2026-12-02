// ============================================================================
// 1467. 两个盒子中球的颜色数相同的概率 - 方法一：记忆化搜索 + 组合数学
// 【算法思路】
// 将 2n 个球均分到两个盒子共有 C(2n, n) 种等概率分法。按颜色依次枚举放入第一个盒子的球数 x，则该颜色的组合贡献为 C(balls[i], x)。
// 定义 dfs(i, j, diff) 为处理到第 i 种颜色、第一盒还需放 j 个球、两盒颜色种数差为 diff 时的合法方案数；全放第一盒 diff+1，全放第二盒 diff-1，两边都有则 diff 不变，最后除以 C(2n, n)。
// 【图示推演】
// balls = [1, 1], n = 1, 总方案 C(2, 1) = 2
// 颜色 0(1个): 放第一盒(x=1, y=+1) -> dfs(1, 0, +1)*C(1,1); 放第二盒(x=0, y=-1) -> dfs(1, 1, -1)*C(1,0)
// 颜色 1(1个): 分别补齐另一盒使 j=0 且 diff=0，各贡献 1 种方案
// 合法方案共 2 种，概率 = 2 / 2 = 1.0
// 【复杂度分析】
// 时间复杂度：O(n * k^2 * max(balls))，空间复杂度：O(n * k^2)，其中 k 为颜色种数。
// ============================================================================

function getProbability(balls: number[]): number {
    const n = balls.reduce((a, b) => a + b, 0) >> 1;
    const mx = Math.max(...balls);
    const m = Math.max(mx, n << 1);
    const c: number[][] = Array(m + 1)
        .fill(0)
        .map(() => Array(m + 1).fill(0));
    for (let i = 0; i <= m; ++i) {
        c[i][0] = 1;
        for (let j = 1; j <= i; ++j) {
            // 预处理组合数表 c[i][j]
            c[i][j] = c[i - 1][j - 1] + c[i - 1][j];
        }
    }
    const k = balls.length;
    const f: number[][][] = Array(k)
        .fill(0)
        .map(() =>
            Array(n + 1)
                .fill(0)
                .map(() => Array((k << 1) | 1).fill(-1)),
        );
    const dfs = (i: number, j: number, diff: number): number => {
        if (i >= k) {
            return j === 0 && diff === k ? 1 : 0;
        }
        if (j < 0) {
            return 0;
        }
        if (f[i][j][diff] !== -1) {
            return f[i][j][diff];
        }
        let ans = 0;
        for (let x = 0; x <= balls[i]; ++x) {
            // 根据是否全部放入同一盒计算颜色种数差的变化量 y
            const y = x === balls[i] ? 1 : x === 0 ? -1 : 0;
            ans += dfs(i + 1, j - x, diff + y) * c[balls[i]][x];
        }
        return (f[i][j][diff] = ans);
    };
    // 初始 diff 偏移 k 避免负下标，最终除以总方案数 C(2n, n)
    return dfs(0, n, k) / c[n << 1][n];
}
