// ============================================================================
// 383. 赎金信 - 方法一：字符频次统计
//
// 【题目描述】
// 给你两个字符串：ransomNote 和 magazine ，判断 ransomNote 能不能由 magazine 里面的字符构成。
//
// 如果可以，返回 true ；否则返回 false 。
//
// magazine 中的每个字符只能在 ransomNote 中使用一次。
//
// 示例 1：
//
// 输入：ransomNote = "a", magazine = "b"
// 输出：false
//
// 示例 2：
//
// 输入：ransomNote = "aa", magazine = "ab"
// 输出：false
//
// 示例 3：
//
// 输入：ransomNote = "aa", magazine = "aab"
// 输出：true
//
// 提示：
//
// - 1 <= ransomNote.length, magazine.length <= 10^5
//
// - ransomNote 和 magazine 由小写英文字母组成
//
// 【算法思路】
// 判断 ransomNote 能否由 magazine 中的字符（每个最多用一次）拼成，等价于：
// ransomNote 中每种小写字母的出现次数都不超过 magazine 中该字母的出现次数。
// 由于仅包含 26 个小写英文字母，可以用长度 26 的计数数组（或哈希表）先统计 magazine 中各字符频次，
// 再遍历 ransomNote 逐个将对应计数减 1；一旦某个字符计数减为负数，立即返回 false。
// 若全部遍历完成均未透支，则返回 true。
//
// 【图示推演】
// 示例 ransomNote = 「aa」, magazine = 「aab」：
//   统计 magazine：cnt['a'] = 2, cnt['b'] = 1
//   遍历 ransomNote：
//     第 1 个 'a'：cnt['a'] 变为 1 >= 0
//     第 2 个 'a'：cnt['a'] 变为 0 >= 0
//   未出现负数，返回 true。
//
// 【复杂度分析】
// 时间复杂度：O(m + n)，其中 m、n 分别为两字符串长度；空间复杂度：O(|Sigma|)，|Sigma| = 26。
//
// 【语言实现说明】
// PHP 版本使用关联数组 $hashtable 统计字符频次，并在消耗前检查键是否存在或已归零。
// ============================================================================

class Solution {
    /**
     * @param String $ransomNote
     * @param String $magazine
     * @return Boolean
     */
    function canConstruct($ransomNote, $magazine) {
        $arrM = str_split($magazine);
        for ($i = 0; $i < strlen($magazine); $i++) {
            // 统计 magazine 每个字符的出现次数到关联数组
            $hashtable[$arrM[$i]] += 1;
        }
        for ($j = 0; $j < strlen($ransomNote); $j++) {
            // 若字符未出现或剩余次数已为 0，则直接返回 false
            if (!isset($hashtable[$ransomNote[$j]]) || $hashtable[$ransomNote[$j]] == 0) {
                return false;
            } else {
                // 消耗一个对应字符并更新剩余次数
                $hashtable[$ransomNote[$j]] -= 1;
            }
        }
        return true;
    }
}
