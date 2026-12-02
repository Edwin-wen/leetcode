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

/**
 * @param {string} word1
 * @param {string} word2
 * @return {boolean}
 */
var checkAlmostEquivalent = function (word1, word2) {
    // 使用哈希表 m 记录每个字母在 word1 与 word2 中的频次差
    const m = new Map();
    for (let i = 0; i < word1.length; i++) {
        // 同一次遍历中对 word1[i] 计数加一、对 word2[i] 计数减一
        m.set(word1[i], (m.get(word1[i]) || 0) + 1);
        m.set(word2[i], (m.get(word2[i]) || 0) - 1);
    }
    for (const v of m.values()) {
        // 若任意字母的频次差绝对值大于 3，返回 false
        if (Math.abs(v) > 3) {
            return false;
        }
    }
    return true;
};
