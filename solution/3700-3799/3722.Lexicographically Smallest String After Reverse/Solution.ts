// ============================================================================
// 3722. 反转后字典序最小的字符串 - 方法一：枚举
//
// 【算法思路】
// 题目要求必须恰好执行一次操作：选择长度 k (1 <= k <= n)，反转前 k 个字符或后 k 个字符。
// 由于 n <= 1000，直接枚举所有可能的 k，分别构造反转前缀得到的 t1 和反转后缀得到的 t2，
// 在所有候选字符串中取字典序最小者即可。
//
// 【图示推演】
// 以 s = 「dcab」(n = 4) 为例：
// k = 1: t1 = 「dcab」, t2 = 「dcab」 -> ans = 「dcab」
// k = 2: t1 = 「cdab」, t2 = 「dcba」 -> ans = 「cdab」
// k = 3: t1 = 「acdb」, t2 = 「dbac」 -> ans = 「acdb」
// k = 4: t1 = 「bacd」, t2 = 「bacd」 -> ans = 「acdb」
// 最终返回 「acdb」。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为字符串长度，枚举 k 共 n 次，每次构造与比较耗时 O(n)。
// 空间复杂度：O(n)，用于存储反转后的临时字符串。
// ============================================================================

function lexSmallest(s: string): string {
    let ans = s;
    const n = s.length;
    // 枚举反转长度 k（1 到 n）
    for (let k = 1; k <= n; ++k) {
        // 反转前 k 个字符并拼接剩余后缀得到 t1
        const t1 = reverse(s.slice(0, k)) + s.slice(k);
        // 反转后 k 个字符并拼接前缀得到 t2
        const t2 = s.slice(0, n - k) + reverse(s.slice(n - k));
        // 通过排序取三者中字典序最小的字符串
        ans = [ans, t1, t2].sort()[0];
    }
    return ans;
}

function reverse(s: string): string {
    return s.split('').reverse().join('');
}
