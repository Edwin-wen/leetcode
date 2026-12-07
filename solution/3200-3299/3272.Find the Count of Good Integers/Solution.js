// ============================================================================
// 3272. 统计好整数的数目 - 方法一：枚举 + 组合数学
// 【算法思路】
// 长度为 n 的回文数由其前半部分（长度为 ceil(n/2)）唯一决定，枚举范围 [base, 10*base)（其中 base = 10^((n-1)//2)），反转拼接（n 为奇数时跳过中间重复位）即得全部无前导零的 n 位回文数。
// 若该回文数能被 k 整除，则将其各位数字排序成规范串 t 存入集合 vis 去重；对每个未统计过的数位多重集合，用组合公式 (n - cnt[0]) * (n - 1)! / (cnt[0]! * ... * cnt[9]!) 计算无前导零的不同排列数并累加。
// 【图示推演】
// 以 n = 3, k = 5 为例，base = 10，枚举前半 i ∈ [10, 99]：
// i = 51 -> 回文 「515」，515 % 5 == 0 -> 排序串 「155」
// 数位计数 cnt[1]=1, cnt[5]=2, cnt[0]=0 -> 排列数 = (3-0)*2! / (1!*2!) = 3（155,515,551）
// 遍历全部 k 回文数并按排序串去重累加，共得 27 个好整数。
// 【复杂度分析】
// 时间复杂度 O(10^m * n log n)，空间复杂度 O(10^m * n)，其中 m = floor((n - 1) / 2)。
// ============================================================================

/**
 * @param {number} n
 * @param {number} k
 * @return {number}
 */
var countGoodIntegers = function (n, k) {
    const fac = factorial(n);
    let ans = 0;
    const vis = new Set();
    const base = Math.pow(10, Math.floor((n - 1) / 2));

    for (let i = base; i < base * 10; i++) {
        let s = String(i);
        const rev = reverseString(s);
        if (n % 2 === 1) {
            // 按 n 的奇偶性拼接反转串构造 n 位回文数
            s += rev.substring(1);
        } else {
            s += rev;
        }

        if (parseInt(s, 10) % k !== 0) {
            continue;
        }

        const bs = Array.from(s).sort();
        const t = bs.join('');

        // 按排序后的字符集合去重，避免重复累加
        if (vis.has(t)) {
            continue;
        }

        vis.add(t);

        const cnt = Array(10).fill(0);
        for (const c of t) {
            cnt[parseInt(c, 10)]++;
        }

        // 计算最高位非零的多重集排列数
        let res = (n - cnt[0]) * fac[n - 1];
        for (const x of cnt) {
            res /= fac[x];
        }
        ans += res;
    }

    return ans;
};

function factorial(n) {
    const fac = Array(n + 1).fill(1);
    for (let i = 1; i <= n; i++) {
        fac[i] = fac[i - 1] * i;
    }
    return fac;
}

function reverseString(s) {
    return s.split('').reverse().join('');
}
