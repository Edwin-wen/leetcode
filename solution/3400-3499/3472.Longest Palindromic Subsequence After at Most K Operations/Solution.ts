// ============================================================================
// 3472. 至多 K 次操作后的最长回文子序列 - 方法一：记忆化搜索
// 【算法思路】
// 定义 dfs(i, j, k) 表示在区间 s[i..j] 内至多执行 k 次相邻字符替换操作后，能得到的最长回文子序列长度。
// 边界条件为 i > j 时返回 0，i == j 时单个字符本身构成长度为 1 的回文返回 1。
// 状态转移有三种选择：跳过左端点 s[i]、跳过右端点 s[j]，或花费环形字母距离 t = min(|s[i]-s[j]|, 26-|s[i]-s[j]|) 将两端配对（需满足 t <= k），长度加 2 并递归子区间。
// 【图示推演】
// 以 s = 「abced」, k = 2 为例（环形距离：a-d=3, b-c=1, b-e=3, c-e=2）：
//   dfs(0, 4, 2) [a..d]: 距离 3 > 2 无法配对
//     ├─ 跳过左端 -> dfs(1, 4, 2) [b..d]: 距离 2 <= 2，配对得 2 + dfs(2, 3, 0)
//     │              dfs(2, 3, 0) [c..e]: 距离 2 > 0，单字符返回 1 -> 总长 3
//     └─ 跳过右端 -> dfs(0, 3, 2) [a..e]: 距离 4 > 2 -> 跳过 a 后 dfs(1, 3, 2) [b..e] 等
//   最终最大回文子序列长度为 3（如 「ccc」）。
// 【复杂度分析】
// 时间复杂度：O(n^2 * k)，其中 n 为字符串 s 的长度，状态总数为 O(n^2 * k)，每个状态转移耗时 O(1)。
// 空间复杂度：O(n^2 * k)，用于存储三维记忆化数组及递归栈空间。
// ============================================================================

function longestPalindromicSubsequence(s: string, k: number): number {
    const n = s.length;
    // 预处理每个字符的 ASCII 码数组，便于直接计算字符距离
    const sCodes = s.split('').map(c => c.charCodeAt(0));
    const f: number[][][] = Array.from({ length: n }, () =>
        Array.from({ length: n }, () => Array(k + 1).fill(-1)),
    );

    function dfs(i: number, j: number, k: number): number {
        if (i > j) {
            return 0;
        }
        if (i === j) {
            return 1;
        }

        if (f[i][j][k] !== -1) {
            return f[i][j][k];
        }

        // 尝试跳过区间左端或右端，取较优的子问题结果
        let res = Math.max(dfs(i + 1, j, k), dfs(i, j - 1, k));
        const d = Math.abs(sCodes[i] - sCodes[j]);
        // 计算循环字母表中两端字符对齐的最小操作次数 t
        const t = Math.min(d, 26 - d);
        if (t <= k) {
            // 当 t <= k 时配对两端字符，递归求解内部区间
            res = Math.max(res, 2 + dfs(i + 1, j - 1, k - t));
        }
        return (f[i][j][k] = res);
    }

    return dfs(0, n - 1, k);
}
