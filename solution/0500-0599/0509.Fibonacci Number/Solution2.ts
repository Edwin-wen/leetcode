// ============================================================================
// 509. 斐波那契数 - 方法二：矩阵快速幂加速递推
//
// 【算法思路】
// 递推关系 [F(n), F(n-1)] = [F(n-1), F(n-2)] * [[1, 1], [1, 0]]，由此得到 [F(n+1), F(n)] = [1, 0] * [[1, 1], [1, 0]]^n。
// 使用快速幂按二进制位分解指数 n，在 O(log n) 次 2x2 矩阵乘法内求得幂次结果，最终取第 [0][1] 项即为 F(n)。
//
// 【图示推演】
// 转移矩阵 A = [[1, 1], [1, 0]]，以 n = 5 (二进制 101) 为例：
// 初始 res = [[1, 0]]（或单位矩阵 I），base = A
// bit 0 为 1 -> res = res * A；A = A^2
// bit 1 为 0 -> 跳过乘 res；A = A^4
// bit 2 为 1 -> res = res * A^4 -> res[0][1] 即 F(5) = 5
//
// 【复杂度分析】
// 时间复杂度 O(log n)，空间复杂度 O(1)。
// ============================================================================

function fib(n: number): number {
    // 构造 2x2 斐波那契转移矩阵
    const a: number[][] = [
        [1, 1],
        [1, 0],
    ];
    return pow(a, n)[0][1];
}

function mul(a: number[][], b: number[][]): number[][] {
    const [m, n] = [a.length, b[0].length];
    const c = Array.from({ length: m }, () => Array.from({ length: n }, () => 0));
    // 计算两个矩阵的乘积
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            for (let k = 0; k < b.length; ++k) {
                c[i][j] += a[i][k] * b[k][j];
            }
        }
    }
    return c;
}

function pow(a: number[][], n: number): number[][] {
    let res = [[1, 0]];
    while (n) {
        // 快速幂当前位为 1 时乘入结果行向量 res
        if (n & 1) {
            res = mul(res, a);
        }
        a = mul(a, a);
        n >>= 1;
    }
    return res;
}
