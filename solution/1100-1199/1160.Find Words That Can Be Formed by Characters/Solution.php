// ============================================================================
// 1160. 拼写单词 - 方法一：计数
// 【题目描述】
// 给定一个字符串数组 words 和一个字符串 chars。
//
// 如果字符串可以由 chars 中的字符组成（每个字符在 每个 words 中只能使用一次），则认为它是好的。
//
// 返回 words 中所有好的字符串的长度之和。
//
// 示例 1：
//
// 输入：words = ["cat","bt","hat","tree"], chars = "atach"
// 输出：6
// 解释：
// 可以形成字符串 "cat" 和 "hat"，所以答案是 3 + 3 = 6。
//
// 示例 2：
//
// 输入：words = ["hello","world","leetcode"], chars = "welldonehoneyr"
// 输出：10
// 解释：
// 可以形成字符串 "hello" 和 "world"，所以答案是 5 + 5 = 10。
//
// 提示：
//
// - 1 <= words.length <= 1000
//
// - 1 <= words[i].length, chars.length <= 100
//
// - words[i] 和 chars 中都仅包含小写英文字母
//
// 【算法思路】
// 一个单词能由 chars 拼出，当且仅当该单词中每种字母的出现次数都不超过其在 chars 中的出现次数。
// 先统计 chars 的 26 字母频次 cnt，再逐个遍历 words 中的单词并统计其字母频次 wc，若任一字母超限则跳过，否则将单词长度累加到答案。
// 【图示推演】
// 以 words = [「cat」, 「bt」, 「hat」], chars = 「atach」为例：
//   chars 频次: a:2, c:1, h:1, t:1
//   「cat」 -> a:1≤2, c:1≤1, t:1≤1 ✓ -> ans += 3
//   「bt」  -> b:1 > 0 ✗
//   「hat」 -> h:1≤1, a:1≤2, t:1≤1 ✓ -> ans += 3，总计 6。
// 【复杂度分析】
// 时间复杂度：O(L)，L 为所有字符串总长度；空间复杂度：O(C)，字符集大小 C = 26。
// ============================================================================

class Solution {
    /**
     * @param String[] $words
     * @param String $chars
     * @return Integer
     */
    function countCharacters($words, $chars) {
        $sum = 0;
        for ($i = 0; $i < strlen($chars); $i++) {
            // 用哈希表统计 chars 中各字符的可用次数
            $hashtable[$chars[$i]] += 1;
        }
        for ($j = 0; $j < count($words); $j++) {
            // 复制一份频次表用于当前单词的消耗校验
            $tmp = $hashtable;
            $sum += strlen($words[$j]);
            for ($k = 0; $k < strlen($words[$j]); $k++) {
                // 若字符不存在或已耗尽，扣回预先加上的长度并跳出
                if (!isset($tmp[$words[$j][$k]]) || $tmp[$words[$j][$k]] === 0) {
                    $sum -= strlen($words[$j]);
                    break;
                }
                $tmp[$words[$j][$k]] -= 1;
            }
        }
        return $sum;
    }
}
