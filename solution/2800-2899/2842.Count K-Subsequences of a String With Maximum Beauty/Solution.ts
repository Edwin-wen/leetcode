// ============================================================================
// 2842. 统计一个字符串的 k 子序列美丽值最大的数目 - 方法一：贪心 + 组合数学
//
// 【算法思路】
// 统计每个字符的频次 f[c]；若不同字符数 cnt < k 则无解返回 0。将所有非零频次降序排列得到 vs，第 k 大的频次为 val = vs[k - 1]。
// 为使美丽值最大，所有频次严格大于 val 的字符必选，每种字符有 v 种下标选法，累乘入 ans 并递减剩余名额 k。
// 设频次恰好等于 val 的字符共有 x 个，还需从中任选 k 个字符，且每个被选字符有 val 种下标选法，
// 故最终方案数为 ans * C(x, k) * val^k (mod 10^9 + 7)，其中组合数用杨辉三角、幂次用快速幂计算。
//
// 【图示推演】
// 以 s = 「bcca」, k = 2 为例：
//   频次：f('c')=2, f('b')=1, f('a')=1 -> 降序 vs = [2, 1, 1]
//   阈值 val = vs[1] = 1，等于 val 的字符数 x = 2 ('b', 'a')
//   大于 val 的字符：'c' (频次 2) 必选 -> ans = 2，剩余 k = 1
//   从 2 个频次为 1 的字符中选 1 个：ans = 2 * C(2, 1) * 1^1 = 4
//
// 【复杂度分析】
// 时间复杂度：O(n + |Σ|^2)，其中 n 为字符串长度，|Σ| = 26（排序与组合数预处理均为常数级）。
// 空间复杂度：O(|Σ|^2)，用于存储频次数组及杨辉三角组合数表。
// ============================================================================

function countKSubsequencesWithMaxBeauty(s: string, k: number): number {
    const f: number[] = new Array(26).fill(0);
    let cnt = 0;
    for (const c of s) {
        const i = c.charCodeAt(0) - 97;
        if (++f[i] === 1) {
            ++cnt;
        }
    }
    if (cnt < k) {
        return 0;
    }
    const mod = BigInt(10 ** 9 + 7);
    // 将所有非零字符频次降序排列
    const vs: number[] = f.filter(v => v > 0).sort((a, b) => b - a);
    const val = vs[k - 1];
    const x = vs.filter(v => v === val).length;
    let ans = 1n;
    for (const v of vs) {
        if (v === val) {
            break;
        }
        --k;
        // 频次严格大于 val 的字符必选，使用 BigInt 累乘
        ans = (ans * BigInt(v)) % mod;
    }
    const c: number[][] = new Array(x + 1).fill(0).map(() => new Array(k + 1).fill(0));
    for (let i = 0; i <= x; ++i) {
        c[i][0] = 1;
        for (let j = 1; j <= Math.min(i, k); ++j) {
            c[i][j] = (c[i - 1][j] + c[i - 1][j - 1]) % Number(mod);
        }
    }
    const qpow = (a: bigint, n: number): bigint => {
        let ans = 1n;
        for (; n; n >>>= 1) {
            if (n & 1) {
                ans = (ans * a) % BigInt(mod);
            }
            a = (a * a) % BigInt(mod);
        }
        return ans;
    };
    // 乘以组合数 C(x,k) 与快速幂 val^k
    ans = (((ans * BigInt(c[x][k])) % mod) * qpow(BigInt(val), k)) % mod;
    return Number(ans);
}
