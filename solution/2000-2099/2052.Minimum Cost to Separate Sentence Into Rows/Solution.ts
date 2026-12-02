// ============================================================================
// 2052. 将句子分隔成行的最低成本 - 方法一：前缀和 + 记忆化搜索
// 【算法思路】
// 用前缀和 s[i] 记录前 i 个单词的长度之和，则第 i 到第 j-1 个单词排在同一行的总宽度为 m = s[j] - s[i] + (j - i - 1)（含单词间空格），可 O(1) 计算。
// 定义 dfs(i) 表示从第 i 个单词开始排版的最小总成本：若剩余所有单词能放入最后一行（宽度 <= k）则成本为 0；否则枚举下一行起点 j，取 (k - m)^2 + dfs(j) 的最小值并记忆化缓存。
// 【图示推演】
// 示例：sentence = 「i love leetcode」, k = 12，词长 [1, 4, 8]，前缀和 s = [0, 1, 5, 13]
//   dfs(0)：总宽 13+2=15 > 12，枚举下一行起点 j：
//     j=1（本行「i」, m=1）：(12-1)^2 + dfs(1) = 121 + 64 = 185
//     j=2（本行「i love」, m=6）：(12-6)^2 + dfs(2) = 36 + 0 = 36
//   返回最小值 36。
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为单词数，共 n 个状态，每个状态最多转移 O(n) 次。
// 空间复杂度：O(n)，用于存储前缀和、记忆化数组及递归栈。
// ============================================================================

function minimumCost(sentence: string, k: number): number {
    const s: number[] = [0];
    for (const w of sentence.split(' ')) {
        // 预处理单词长度前缀和 s
        s.push(s.at(-1)! + w.length);
    }
    const n = s.length - 1;
    const f: number[] = Array(n).fill(-1);
    const dfs = (i: number): number => {
        // 剩余单词可完整放入最后一行，返回 0
        if (s[n] - s[i] + n - i - 1 <= k) {
            return 0;
        }
        if (f[i] !== -1) {
            return f[i];
        }
        let ans = Infinity;
        // 枚举下一行起点 j，更新最小分隔成本
        for (let j = i + 1; j < n && s[j] - s[i] + j - i - 1 <= k; ++j) {
            const m = s[j] - s[i] + j - i - 1;
            ans = Math.min(ans, dfs(j) + (k - m) ** 2);
        }
        return (f[i] = ans);
    };
    return dfs(0);
}
