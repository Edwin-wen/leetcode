// ============================================================================
// 3336. 最大公约数相等的子序列数量 - 方法二：滚动数组动态规划
// 【算法思路】
// 将记忆化搜索改为自底向上的递推，并用二维滚动数组 f[j][k] 表示处理完当前元素后两段子序列 GCD 分别为 j、k 的方案数，初始 f[0][0] = 1。
// 遍历每个元素 x，创建新表 g，仅对非零状态 f[j][k] 向三种去向（不选、放入第一段、放入第二段）累加转移，随后用 g 替换 f。
// 处理完所有元素后，累加对角线 f[i][i] 并减去两段均为空的 1 种方案即可。
// 【图示推演】
// 示例：nums = [10, 20, 30]
// 初始：f[0][0] = 1
// 处理 10：非零态 (0,0)->1, (10,0)->1, (0,10)->1
// 处理 20、30 后，对角线非零项为 f[0][0]=1, f[10][10]=2
// 最终答案：(1 + 2 - 1) = 2
// 【复杂度分析】
// 时间复杂度：O(n * m^2 * log m)，跳过 f[j][k] == 0 状态可显著降低实际常数。
// 空间复杂度：O(m^2)，仅需两个二维滚动数组 f 与 g。
// ============================================================================

function subsequencePairCount(nums: number[]): number {
    const mod = 1_000_000_007;
    const m = Math.max(...nums);
    let f: number[][] = Array.from({ length: m + 1 }, () => Array(m + 1).fill(0));
    // 初始两段子序列均为空，GCD 均为 0，方案数为 1
    f[0][0] = 1;
    const gcd = (a: number, b: number): number => {
        while (b !== 0) {
            [a, b] = [b, a % b];
        }
        return a;
    };
    for (const x of nums) {
        const g: number[][] = Array.from({ length: m + 1 }, () => Array(m + 1).fill(0));
        for (let j = 0; j <= m; ++j) {
            for (let k = 0; k <= m; ++k) {
                if (f[j][k] === 0) {
                    continue;
                }
                const v = f[j][k];
                // 不选当前元素 x，保持原状态 (j, k)
                g[j][k] = (g[j][k] + v) % mod;
                const nj = gcd(x, j);
                // 将 x 放入第一段子序列，更新第一段 GCD
                g[nj][k] = (g[nj][k] + v) % mod;
                const nk = gcd(x, k);
                // 将 x 放入第二段子序列，更新第二段 GCD
                g[j][nk] = (g[j][nk] + v) % mod;
            }
        }
        f = g;
    }
    let ans = 0;
    for (let i = 0; i <= m; ++i) {
        ans += f[i][i];
    }
    // 累加对角线 f[i][i] 后减去两段均为空的 1 种方案
    return (((ans - 1) % mod) + mod) % mod;
}
