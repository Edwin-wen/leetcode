// ============================================================================
// 1220. 统计元音字母序列的数目 - 方法二：矩阵快速幂
// 【算法思路】
// 1. 5 种元音结尾的计数递推是常系数线性变换，可写成行向量乘 5x5 转移矩阵 a 的形式：f_n = f_1 * a^(n-1)，其中 f_1 = [1, 1, 1, 1, 1]。
// 2. 使用矩阵快速幂在 O(log n) 次矩阵乘法内求出 f_1 * a^(n-1)，最后对结果向量 5 个分量求和并取模 10^9 + 7。
// 【图示推演】
// 初始行向量 res = [1, 1, 1, 1, 1], 5x5 转移矩阵 a 描述合法后继边
// 计算 res * a^(n-1): 按 n - 1 的二进制位平方倍增 a 并在低位为 1 时累乘进 res
// 最终返回 sum(res[0]) % (10^9 + 7)
// 【复杂度分析】
// 时间复杂度：O(C^3 log n)，C = 5；空间复杂度：O(C^2)。
// ============================================================================

const mod = 1e9 + 7;

function countVowelPermutation(n: number): number {
    // 构造 5x5 元音转移矩阵 a
    const a: number[][] = [
        [0, 1, 0, 0, 0],
        [1, 0, 1, 0, 0],
        [1, 1, 0, 1, 1],
        [0, 0, 1, 0, 1],
        [1, 0, 0, 0, 0],
    ];
    const res = pow(a, n - 1);
    return res[0].reduce((a, b) => (a + b) % mod);
}

function mul(a: number[][], b: number[][]): number[][] {
    const [m, n] = [a.length, b[0].length];
    const c = Array.from({ length: m }, () => Array.from({ length: n }, () => 0));
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            for (let k = 0; k < b.length; ++k) {
                c[i][j] =
                    // 使用 BigInt 防止矩阵乘法中间结果超出安全整数范围
                    (c[i][j] + Number((BigInt(a[i][k]) * BigInt(b[k][j])) % BigInt(mod))) % mod;
            }
        }
    }
    return c;
}

function pow(a: number[][], n: number): number[][] {
    let res: number[][] = [[1, 1, 1, 1, 1]];
    while (n) {
        // 快速幂推进 n - 1 步
        if (n & 1) {
            res = mul(res, a);
        }
        a = mul(a, a);
        n >>>= 1;
    }
    return res;
}
