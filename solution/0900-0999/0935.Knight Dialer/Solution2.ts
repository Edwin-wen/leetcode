// ============================================================================
// 935. 骑士拨号器 - 方法二：矩阵快速幂加速递推
//
// 【算法思路】
// 方法一中的状态转移是常系数线性递推，可表示为行向量 T(n) = T(n - 1) * base，其中 base 为 10x10 的 0-1 邻接转移矩阵（base[j][i] = 1 当且仅当骑士可从 j 跳到 i）。
// 因此 T(n) = T(1) * base^(n - 1)，其中初始状态行向量 T(1) = [1, 1, ..., 1]。
// 利用矩阵快速幂在 O(log n) 次矩阵乘法内求出 base^(n - 1) 并与初始行向量相乘，最后对结果向量元素求和取模即可。
//
// 【图示推演】
// 令初始行向量 res = [1,1,1,1,1,1,1,1,1,1]，求解 n = 4 即计算 res * base^3：
//   指数 3 的二进制为 (11)_2：
//   1. 最低位为 1 ──> res = res * base, factor = base^2
//   2. 次低位为 1 ──> res = res * base^2 = T(1) * base^3, factor = base^4
//   最终将 res[0] 的 10 个分量相加并对 10^9 + 7 取模即得答案。
//
// 【复杂度分析】
// 时间复杂度：O(k^3 log n)，其中状态维度 k = 10 为常数，故为 O(log n)；空间复杂度：O(k^2) = O(1)。
// ============================================================================

const mod = 1e9 + 7;

function knightDialer(n: number): number {
    // 定义 10x10 骑士跳跃邻接转移矩阵 base
    const base: number[][] = [
        [0, 0, 0, 0, 1, 0, 1, 0, 0, 0],
        [0, 0, 0, 0, 0, 0, 1, 0, 1, 0],
        [0, 0, 0, 0, 0, 0, 0, 1, 0, 1],
        [0, 0, 0, 0, 1, 0, 0, 0, 1, 0],
        [1, 0, 0, 1, 0, 0, 0, 0, 0, 1],
        [0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
        [1, 1, 0, 0, 0, 0, 0, 1, 0, 0],
        [0, 0, 1, 0, 0, 0, 1, 0, 0, 0],
        [0, 1, 0, 1, 0, 0, 0, 0, 0, 0],
        [0, 0, 1, 0, 1, 0, 0, 0, 0, 0],
    ];

    const res = pow(base, n - 1);
    let ans = 0;
    for (const x of res[0]) {
        ans = (ans + x) % mod;
    }
    return ans;
}

// 矩阵乘法：使用 BigInt 处理大数相乘后再取模，避免 JS 浮点精度丢失
function mul(a: number[][], b: number[][]): number[][] {
    const m = a.length;
    const n = b[0].length;
    const c: number[][] = Array.from({ length: m }, () => Array(n).fill(0));

    for (let i = 0; i < m; i++) {
        for (let j = 0; j < n; j++) {
            for (let k = 0; k < b.length; k++) {
                c[i][j] =
                    (c[i][j] + Number((BigInt(a[i][k]) * BigInt(b[k][j])) % BigInt(mod))) % mod;
            }
        }
    }
    return c;
}

// 矩阵快速幂：将初始行向量 res 乘以 base 的 (n-1) 次幂
function pow(a: number[][], n: number): number[][] {
    const size = a.length;
    let res: number[][] = Array.from({ length: 1 }, () => Array(size).fill(1));

    while (n > 0) {
        if (n % 2 === 1) {
            res = mul(res, a);
        }
        a = mul(a, a);
        n = Math.floor(n / 2);
    }

    return res;
}
