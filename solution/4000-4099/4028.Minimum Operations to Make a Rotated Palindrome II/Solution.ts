// ============================================================================
// 4028. 得到旋转回文字符串的最少操作次数 II - 方法一：FFT
// 【题目描述】
// 给你一个由小写英文字母组成的字符串 s 。
//
// 你可以按任意顺序执行以下操作任意次（包括零次）：
//
// - 递增：选择任意一个下标 i 并将 s[i] 替换为下一个小写英文字母。'z' 之后的字母是 'a' 。
//
// - 左旋：将字符串的第一个字符移动到末尾。
//
// 返回使 s 成为 回文串 所需的 最少 操作次数。
//
// 示例 1：
//
// 输入： s = "abc"
//
// 输出： 2
//
// 解释：
//
// 一种最优方案：
//
// - 左旋字符串："abc" -> "bca" 。
//
// - 递增 'a' 为 'b'："bca" -> "bcb" 。
//
// - "bcb" 是一个回文串。因此，答案是 2 。
//
// 示例 2：
//
// 输入： s = "yb"
//
// 输出： 3
//
// 解释：
//
// - 将第一个字符递增三次："yb" -> "zb" -> "ab" -> "bb" 。
//
// - "bb" 是一个回文串。因此，答案是 3 。
//
// 提示：
//
// - 2 <= s.length <= 5 * 10^4
//
// - s 仅由小写英文字母组成。
//
// 【算法思路】
// 左旋 k 次后，回文配对 (i, n-1-i) 在原串中的下标之和模 n 恒等于 c = (2k + n - 1) % n，一对字母的递增代价为环上较短弧长 min(d, 26-d)。
// 将代价函数在 Z/26Z 上做离散傅里叶变换展开：对每个频率 t，把字符映射为相位 e^(2*pi*i*t*x/26)，通过 FFT 圆周卷积一次性求出所有下标和 c 对应的配对总代价。
// 利用代价函数的偶对称性仅需计算 t = 0..13 共 14 个频率，卷积结果除以 52（每对计两次且含 DFT 因子 26）后四舍五入，再枚举 k 取 k + d 的最小值。
// 【图示推演】
// 示例 s = 「abc」(n=3)：
//   k=0 -> c = (0+2)%3 = 2，原串配对 (0,2)='a','c' -> 弧长 2，总代价 0+2 = 2
//   k=1 -> c = (2+2)%3 = 1，原串配对 (0,1)='a','b' -> 弧长 1，总代价 1+1 = 2
//   k=2 -> c = (4+2)%3 = 0，原串配对 (1,2)='b','c' -> 弧长 1，总代价 2+1 = 3
//   FFT 一次性算出所有 c 的配对总弧长 dp[c]/52，取 min(k + d) = 2
// 【复杂度分析】
// 时间复杂度：O(n log n)，固定 14 个频率，每次执行长度为 2^k (>= 2n) 的 FFT。
// 空间复杂度：O(n)，用于存储 FFT 复数数组与代价数组 dp。
// ============================================================================

function minOperations(s: string): number {
    const n = s.length;

    let size = 1;
    while (size < 2 * n) {
        size <<= 1;
    }

    const nums: number[] = [];
    for (const c of s) {
        nums.push(c.charCodeAt(0) - 97);
    }

    const cost = Array(26).fill(0);

    // 预计算环上较短弧长代价函数的 26 点 DFT 系数
    for (let t = 0; t < 26; t++) {
        for (let z = 0; z < 26; z++) {
            const d = Math.min(z, 26 - z);
            cost[t] += d * Math.cos((-2 * Math.PI * t * z) / 26);
        }
    }

    const dp = Array(n).fill(0);

    const re = Array(size).fill(0);
    const im = Array(size).fill(0);
    const bre = Array(size).fill(0);
    const bim = Array(size).fill(0);

    function fft(re: number[], im: number[], inv: boolean): void {
        const n = re.length;

        // 位逆序置换，为迭代 FFT 蝶形运算做准备
        for (let i = 1, j = 0; i < n; i++) {
            let bit = n >> 1;

            while (j & bit) {
                j ^= bit;
                bit >>= 1;
            }

            j ^= bit;

            if (i < j) {
                [re[i], re[j]] = [re[j], re[i]];
                [im[i], im[j]] = [im[j], im[i]];
            }
        }

        for (let len = 2; len <= n; len <<= 1) {
            let ang = (2 * Math.PI) / len;

            if (inv) {
                ang = -ang;
            }

            const wr = Math.cos(ang);
            const wi = Math.sin(ang);
            const half = len >> 1;

            for (let i = 0; i < n; i += len) {
                let cr = 1;
                let ci = 0;

                for (let j = 0; j < half; j++) {
                    const x = i + j;
                    const y = x + half;

                    const tr = re[y] * cr - im[y] * ci;
                    const ti = re[y] * ci + im[y] * cr;

                    const ur = re[x];
                    const ui = im[x];

                    re[x] = ur + tr;
                    im[x] = ui + ti;

                    re[y] = ur - tr;
                    im[y] = ui - ti;

                    const nr = cr * wr - ci * wi;
                    const ni = cr * wi + ci * wr;

                    cr = nr;
                    ci = ni;
                }
            }
        }

        if (inv) {
            for (let i = 0; i < n; i++) {
                re[i] /= n;
                im[i] /= n;
            }
        }
    }

    // 仅遍历 14 个频率，利用 FFT 圆周卷积累加各下标和 c 的代价
    for (let t = 0; t < 14; t++) {
        const theta = (2 * Math.PI * t) / 26;

        for (let i = 0; i < n; i++) {
            const angle = theta * nums[i];

            re[i] = Math.cos(angle);
            im[i] = Math.sin(angle);
        }

        for (let i = n; i < size; i++) {
            re[i] = 0;
            im[i] = 0;
        }

        fft(re, im, false);

        for (let i = 0; i < size; i++) {
            const j = (size - i) & (size - 1);

            const ar = re[i];
            const ai = im[i];

            const br = re[j];
            const bi = -im[j];

            bre[i] = ar * br - ai * bi;
            bim[i] = -(ar * bi + ai * br);
        }

        fft(bre, bim, false);

        const mult = t === 0 || t === 13 ? 1 : 2;
        const factor = (mult * cost[t]) / size;

        for (let c = 0; c < n; c++) {
            dp[c] += factor * (bre[c] + bre[c + n]);
        }
    }

    let ans = Number.MAX_SAFE_INTEGER;

    // 枚举左旋次数 k，结合对应下标和 c 的递增代价取最小值
    for (let k = 0; k < n; k++) {
        const c = (2 * k + n - 1) % n;
        const d = Math.round(dp[c] / 52);

        ans = Math.min(ans, k + d);
    }

    return ans;
}
