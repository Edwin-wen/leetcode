// ============================================================================
// 2068. 检查两个字符串是否几乎相等 - 方法一：计数
// 【题目描述】
// 如果两个字符串 word1 和 word2 中从 'a' 到 'z' 每一个字母出现频率之差都 不超过 3 ，那么我们称这两个字符串 word1 和 word2 几乎相等 。
//
// 给你两个长度都为 n 的字符串 word1 和 word2 ，如果 word1 和 word2 几乎相等 ，请你返回 true ，否则返回 false 。
//
// 一个字母 x 的出现 频率 指的是它在字符串中出现的次数。
//
// 示例 1：
//
// 输入：word1 = "aaaa", word2 = "bccb"
// 输出：false
// 解释：字符串 "aaaa" 中有 4 个 'a' ，但是 "bccb" 中有 0 个 'a' 。
// 两者之差为 4 ，大于上限 3 。
//
// 示例 2：
//
// 输入：word1 = "abcdeef", word2 = "abaaacc"
// 输出：true
// 解释：word1 和 word2 中每个字母出现频率之差至多为 3 ：
// - 'a' 在 word1 中出现了 1 次，在 word2 中出现了 4 次，差为 3 。
// - 'b' 在 word1 中出现了 1 次，在 word2 中出现了 1 次，差为 0 。
// - 'c' 在 word1 中出现了 1 次，在 word2 中出现了 2 次，差为 1 。
// - 'd' 在 word1 中出现了 1 次，在 word2 中出现了 0 次，差为 1 。
// - 'e' 在 word1 中出现了 2 次，在 word2 中出现了 0 次，差为 2 。
// - 'f' 在 word1 中出现了 1 次，在 word2 中出现了 0 次，差为 1 。
//
// 示例 3：
//
// 输入：word1 = "cccddabba", word2 = "babababab"
// 输出：true
// 解释：word1 和 word2 中每个字母出现频率之差至多为 3 ：
// - 'a' 在 word1 中出现了 2 次，在 word2 中出现了 4 次，差为 2 。
// - 'b' 在 word1 中出现了 2 次，在 word2 中出现了 5 次，差为 3 。
// - 'c' 在 word1 中出现了 3 次，在 word2 中出现了 0 次，差为 3 。
// - 'd' 在 word1 中出现了 2 次，在 word2 中出现了 0 次，差为 2 。
//
// 提示：
//
// - n == word1.length == word2.length
//
// - 1 <= n <= 100
//
// - word1 和 word2 都只包含小写英文字母。
//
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

class Solution {
    /**
     * @param String $word1
     * @param String $word2
     * @return Boolean
     */
    function checkAlmostEquivalent($word1, $word2) {
        // 同时遍历等长的 word1 和 word2，用关联数组记录频次差
        for ($i = 0; $i < strlen($word1); $i++) {
            // word1 对应字母加一，word2 对应字母减一
            $hashtable[$word1[$i]] += 1;
            $hashtable[$word2[$i]] -= 1;
        }
        $keys = array_keys($hashtable);
        for ($j = 0; $j < count($keys); $j++) {
            // 遍历所有出现过的字母，检查频次差绝对值是否大于 3
            if (abs($hashtable[$keys[$j]]) > 3) {
                return false;
            }
        }
        return true;
    }
}
