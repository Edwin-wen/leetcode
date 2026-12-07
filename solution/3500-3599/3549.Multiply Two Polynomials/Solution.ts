// ============================================================================
// 3549. 两个多项式相乘 - 方法一：FFT
// 【题目描述】
// 给定两个整数数组 poly1 和 poly2，其中每个数组中下标 i 的元素表示多项式中 x^i 的系数。
//
// 设 A(x) 和 B(x) 分别是 poly1 和 poly2 表示的多项式。
//
// 返回一个长度为 (poly1.length + poly2.length - 1) 的整数数组 result 表示乘积多项式 R(x) = A(x) * B(x) 的系数，其中 result[i] 表示 R(x) 中 x^i 的系数。
//
// 示例 1：
//
// 输入：poly1 = [3,2,5], poly2 = [1,4]
//
// 输出：[3,14,13,20]
//
// 解释：
//
// - A(x) = 3 + 2x + 5x^2 且 B(x) = 1 + 4x
//
// - R(x) = (3 + 2x + 5x^2) * (1 + 4x)
//
// - R(x) = 3 * 1 + (3 * 4 + 2 * 1)x + (2 * 4 + 5 * 1)x^2 + (5 * 4)x^3
//
// - R(x) = 3 + 14x + 13x^2 + 20x^3
//
// - 因此，result = [3, 14, 13, 20]。
//
// 示例 2：
//
// 输入：poly1 = [1,0,-2], poly2 = [-1]
//
// 输出：[-1,0,2]
//
// 解释：
//
// - A(x) = 1 + 0x - 2x^2 且 B(x) = -1
//
// - R(x) = (1 + 0x - 2x^2) * (-1)
//
// - R(x) = -1 + 0x + 2x^2
//
// - 因此，result = [-1, 0, 2]。
//
// 示例 3：
//
// 输入：poly1 = [1,5,-3], poly2 = [-4,2,0]
//
// 输出：[-4,-18,22,-6,0]
//
// 解释：
//
// - A(x) = 1 + 5x - 3x^2 且 B(x) = -4 + 2x + 0x^2
//
// - R(x) = (1 + 5x - 3x^2) * (-4 + 2x + 0x^2)
//
// - R(x) = 1 * -4 + (1 * 2 + 5 * -4)x + (5 * 2 + -3 * -4)x^2 + (-3 * 2)x^3 + 0x^4
//
// - R(x) = -4 -18x + 22x^2 -6x^3 + 0x^4
//
// - 因此，result = [-4, -18, 22, -6, 0]。
//
// 提示：
//
// - 1 <= poly1.length, poly2.length <= 5 * 10^4
//
// - -10^3 <= poly1[i], poly2[i] <= 10^3
//
// - poly1 与 poly2 至少包含一个非零系数。
//
// 【算法思路】
// 两个多项式相乘等价于系数序列的离散卷积。使用迭代快速傅里叶变换（FFT）将时间复杂度从 O(n^2) 降至 O(n log n)。
// 先将结果长度 m = |poly1| + |poly2| - 1 向上补齐为 2 的幂 n；对两个多项式系数序列分别执行正 FFT 转换到点值表示。
// 在频域逐点相乘后执行逆 FFT（invert = true，最后除以 n），将结果复数的实部四舍五入取整即得乘积多项式系数。
// 【图示推演】
// 以 poly1 = [3, 2, 5], poly2 = [1, 4] 为例：
// 1. 结果长度 m = 3 + 2 - 1 = 4，补齐 2 的幂 n = 4
// 2. 正 FFT：fa = FFT([3, 2, 5, 0]), fb = FFT([1, 4, 0, 0])
// 3. 频域点乘：fa[i] *= fb[i] (0 <= i < 4)
// 4. 逆 FFT 并取实部四舍五入 -> [3, 14, 13, 20]
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为不小于 |poly1| + |poly2| - 1 的最小 2 的幂。
// 空间复杂度：O(n)，用于存储长度为 n 的复数数组。
//
// 【语言实现说明】
// TypeScript 版本对短多项式（min(n1, n2) <= 64）直接退化为 O(n1*n2) 朴素卷积以减少常数开销，长多项式则使用分离的 Float64Array（re/im）实现无对象分配的原地 FFT。
// ============================================================================

export function multiply(poly1: number[], poly2: number[]): number[] {
    const n1 = poly1.length,
        n2 = poly2.length;
    if (!n1 || !n2) return [];

    // 短多项式直接朴素卷积，避免小规模 FFT 常数开销
    if (Math.min(n1, n2) <= 64) {
        const m = n1 + n2 - 1,
            res = new Array<number>(m).fill(0);
        for (let i = 0; i < n1; ++i) for (let j = 0; j < n2; ++j) res[i + j] += poly1[i] * poly2[j];
        return res.map(v => Math.round(v));
    }

    let n = 1,
        m = n1 + n2 - 1;
    while (n < m) n <<= 1;

    // 使用分离的 Float64Array 存储实部与虚部，减少对象分配
    const reA = new Float64Array(n);
    const imA = new Float64Array(n);
    for (let i = 0; i < n1; ++i) reA[i] = poly1[i];

    const reB = new Float64Array(n);
    const imB = new Float64Array(n);
    for (let i = 0; i < n2; ++i) reB[i] = poly2[i];

    fft(reA, imA, false);
    fft(reB, imB, false);

    for (let i = 0; i < n; ++i) {
        const a = reA[i],
            b = imA[i],
            c = reB[i],
            d = imB[i];
        reA[i] = a * c - b * d;
        imA[i] = a * d + b * c;
    }

    fft(reA, imA, true);

    const out = new Array<number>(m);
    for (let i = 0; i < m; ++i) out[i] = Math.round(reA[i]);
    return out;
}

function fft(re: Float64Array, im: Float64Array, invert: boolean): void {
    const n = re.length;

    // 位逆序置换重排实部与虚部数组
    for (let i = 1, j = 0; i < n; ++i) {
        let bit = n >> 1;
        for (; j & bit; bit >>= 1) j ^= bit;
        j ^= bit;
        if (i < j) {
            [re[i], re[j]] = [re[j], re[i]];
            [im[i], im[j]] = [im[j], im[i]];
        }
    }

    // 迭代蝴蝶变换计算正/逆 FFT
    for (let len = 2; len <= n; len <<= 1) {
        const ang = ((2 * Math.PI) / len) * (invert ? -1 : 1);
        const wlenCos = Math.cos(ang),
            wlenSin = Math.sin(ang);

        for (let i = 0; i < n; i += len) {
            let wRe = 1,
                wIm = 0;
            const half = len >> 1;
            for (let j = 0; j < half; ++j) {
                const uRe = re[i + j],
                    uIm = im[i + j];
                const vRe0 = re[i + j + half],
                    vIm0 = im[i + j + half];
                const vRe = vRe0 * wRe - vIm0 * wIm;
                const vIm = vRe0 * wIm + vIm0 * wRe;
                re[i + j] = uRe + vRe;
                im[i + j] = uIm + vIm;
                re[i + j + half] = uRe - vRe;
                im[i + j + half] = uIm - vIm;
                const nextWRe = wRe * wlenCos - wIm * wlenSin;
                wIm = wRe * wlenSin + wIm * wlenCos;
                wRe = nextWRe;
            }
        }
    }

    if (invert) {
        for (let i = 0; i < n; ++i) {
            re[i] /= n;
            im[i] /= n;
        }
    }
}
