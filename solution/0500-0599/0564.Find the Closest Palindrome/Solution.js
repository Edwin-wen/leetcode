// ============================================================================
// 564. 寻找最近的回文数 - 方法一：构造候选回文数
//
// 【算法思路】
// 与长度为 l 的整数 x 最近的回文数只可能来自五类候选：位数退化边界 10^(l-1)-1、进位边界 10^l+1，
// 以及将原数前半部分 left（含中间位）分别加 -1、0、+1 后按长度奇偶镜像拼接得到的回文数。
// 剔除原数本身后，按与 x 的绝对差最小、差值相同时数值更小的规则选出最优候选。
//
// 【图示推演】
//   例 n = 「123」 (l=3, left=12):
//   边界候选: 10^2 - 1 = 99,  10^3 + 1 = 1001
//   前缀 +-1 镜像: 11 -> 111,  12 -> 121,  13 -> 131
//   候选集 {99, 111, 121, 131, 1001} 剔除 123 后距 123 最近为 121。
//
// 【复杂度分析】
// 时间复杂度 O(l)，空间复杂度 O(l)，其中 l 为字符串 n 的长度。
//
// 【语言实现说明】
// 使用 BigInt 表示大整数，并通过字符串反转切片实现前半段镜像。
// ============================================================================

/**
 * @param {string} n
 * @return {string}
 */

function nearestPalindromic(n) {
    const x = BigInt(n);
    let ans = null;

    // 遍历有限个候选回文数，按绝对差优先、数值其次选取最优解
    for (const t of getCandidates(n)) {
        if (
            ans === null ||
            absDiff(t, x) < absDiff(ans, x) ||
            (absDiff(t, x) === absDiff(ans, x) && t < ans)
        ) {
            ans = t;
        }
    }

    return ans.toString();
}

function getCandidates(n) {
    const length = n.length;
    const res = new Set();

    // 加入 10^(l-1)-1 与 10^l+1 两个位数变化时的最近回文边界
    res.add(10n ** BigInt(length - 1) - 1n);
    res.add(10n ** BigInt(length) + 1n);

    const left = BigInt(n.substring(0, Math.ceil(length / 2)));

    // 对前半部分增减 1 并按奇偶长度切片反转拼接为回文数
    for (let i = left - 1n; i <= left + 1n; i++) {
        const prefix = i.toString();
        const t =
            prefix +
            prefix
                .split('')
                .reverse()
                .slice(length % 2)
                .join('');
        res.add(BigInt(t));
    }

    res.delete(BigInt(n));
    return res;
}

function absDiff(a, b) {
    return a > b ? a - b : b - a;
}
