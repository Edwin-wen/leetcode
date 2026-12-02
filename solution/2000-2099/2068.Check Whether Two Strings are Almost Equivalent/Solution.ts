// ============================================================================
// 2068. 检查两个字符串是否几乎相等 - 方法一：计数
// 【算法思路】
// 两个字符串仅包含 26 个小写英文字母，可以用一个计数数组或哈希表统计每个字母在 word1 和 word2 中的频次差。
// 遍历 word1 时将对应字母计数加一，遍历 word2 时将对应字母计数减一。
// 最后检查所有字母的计数绝对值是否都不超过 3，若全部满足则返回 true，否则返回 false。
// 【图示推演】
// 示例: word1 = 「aaaa」, word2 = 「bccb」
// 遍历 word1: cnt[a] = +4
// 遍历 word2: cnt[b] = -2, cnt[c] = -2
// 检查绝对值: |cnt[a]| = 4 > 3 -> 返回 false
// 【复杂度分析】
// 时间复杂度：O(n + C)，其中 n 为字符串长度，C = 26 为字符集大小。
// 空间复杂度：O(C)，需要长度为 26 的计数数组（或哈希表）。
// ============================================================================

function checkAlmostEquivalent(word1: string, word2: string): boolean {
    // 创建长度为 26 的数组统计两串各字母频次差
    const cnt: number[] = new Array(26).fill(0);
    for (const c of word1) {
        // 累加 word1 频次并扣减 word2 频次
        ++cnt[c.charCodeAt(0) - 97];
    }
    for (const c of word2) {
        --cnt[c.charCodeAt(0) - 97];
    }
    // 检查所有字母频次差的绝对值是否均 <= 3
    return cnt.every(x => Math.abs(x) <= 3);
}
