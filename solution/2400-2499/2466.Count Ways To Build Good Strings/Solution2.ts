// ============================================================================
// 2466. 统计构造好字符串的方案数 - 方法二：动态规划（正序）
// 【算法思路】
// 设 f[i] 表示恰好构造出长度为 i 的不同字符串方案数，初始 f[0] = 1（空串）。
// 从 i = 1 到 high 正序递推：若 i >= zero 则加上 f[i - zero]，若 i >= one 则加上 f[i - one]，并对 10^9 + 7 取模。
// 最终将长度在 [low, high] 范围内的 f[i] 累加取模即为答案。
// 【图示推演】
// 示例: low = 2, high = 3, zero = 1, one = 2
// f[0] = 1 (空串)
// f[1] = f[0] = 1 (「0」)
// f[2] = f[1] + f[0] = 2 (「00」,「11」)
// f[3] = f[2] + f[1] = 3 (「000」,「110」,「011」)
// 答案 = f[2] + f[3] = 2 + 3 = 5。
// 【复杂度分析】
// 时间复杂度：O(high)，单层循环递推与区间求和均为线性时间。
// 空间复杂度：O(high)，一维 DP 数组占用 O(high) 空间。
// ============================================================================

function countGoodStrings(low: number, high: number, zero: number, one: number): number {
    const mod = 10 ** 9 + 7;
    const f: number[] = new Array(high + 1).fill(0);
    // 空字符串长度为 0，方案数为 1
    f[0] = 1;

    for (let i = 1; i <= high; i++) {
        // 由长度 i-zero 追加 zero 个 0 转移而来
        if (i >= zero) f[i] += f[i - zero];
        if (i >= one) f[i] += f[i - one];
        f[i] %= mod;
    }

    // 累加区间 [low, high] 内的全部方案数
    const ans = f.slice(low, high + 1).reduce((acc, cur) => acc + cur, 0);

    return ans % mod;
}
