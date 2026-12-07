// ============================================================================
// 3272. 统计好整数的数目 - 方法一：枚举 + 组合数学
// 【题目描述】
// 给你两个 正 整数 n 和 k 。
//
// 如果一个整数 x 满足以下条件，那么它被称为 k 回文 整数 。
//
// - x 是一个 回文整数 。
//
// - x 能被 k 整除。
//
// 如果一个整数的数位重新排列后能得到一个 k 回文整数 ，那么我们称这个整数为 好 整数。比方说，k = 2 ，那么 2020 可以重新排列得到 2002 ，2002 是一个 k 回文串，所以 2020 是一个好整数。而 1010 无法重新排列数位得到一个 k 回文整数。
//
// 请你返回 n 个数位的整数中，有多少个 好 整数。
//
// 注意 ，任何整数在重新排列数位之前或者之后 都不能 有前导 0 。比方说 1010 不能重排列得到 101 。
//
// 示例 1：
//
// 输入：n = 3, k = 5
//
// 输出：27
//
// 解释：
//
// 部分好整数如下：
//
// - 551 ，因为它可以重排列得到 515 。
//
// - 525 ，因为它已经是一个 k 回文整数。
//
// 示例 2：
//
// 输入：n = 1, k = 4
//
// 输出：2
//
// 解释：
//
// 两个好整数分别是 4 和 8 。
//
// 示例 3：
//
// 输入：n = 5, k = 6
//
// 输出：2468
//
// 提示：
//
// - 1 <= n <= 10
//
// - 1 <= k <= 9
//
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
