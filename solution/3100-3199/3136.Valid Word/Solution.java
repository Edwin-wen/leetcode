// clang-format off
// ============================================================================
// 3136. 有效单词 - 方法一：模拟
//
// 【题目描述】
// 有效单词 需要满足以下几个条件：
//
// - 至少 包含 3 个字符。
//
// - 由数字 0-9 和英文大小写字母组成。（不必包含所有这类字符。）
//
// - 至少 包含一个 元音字母 。
//
// - 至少 包含一个 辅音字母 。
//
// 给你一个字符串 word 。如果 word 是一个有效单词，则返回 true ，否则返回 false 。
//
// 注意：
//
// - 'a'、'e'、'i'、'o'、'u' 及其大写形式都属于 元音字母 。
//
// - 英文中的 辅音字母 是指那些除元音字母之外的字母。
//
// 示例 1：
//
// 输入：word = "234Adas"
//
// 输出：true
//
// 解释：
//
// 这个单词满足所有条件。
//
// 示例 2：
//
// 输入：word = "b3"
//
// 输出：false
//
// 解释：
//
// 这个单词的长度少于 3 且没有包含元音字母。
//
// 示例 3：
//
// 输入：word = "a3$e"
//
// 输出：false
//
// 解释：
//
// 这个单词包含了 '$' 字符且没有包含辅音字母。
//
// 提示：
//
// - 1 <= word.length <= 20
//
// - word 由英文大写和小写字母、数字、'@'、'#' 和 '$' 组成。
//
// 【算法思路】
// 有效单词需同时满足四个条件：长度至少为 3、仅包含数字和英文字母、至少含一个元音字母、至少含一个辅音字母。
// 先判断长度是否小于 3；随后一次遍历字符串，遇到非字母数字字符立即返回 false，遇到字母则按大小写无关的元音集合分别标记 has_vowel 与 has_consonant，遍历结束返回二者之与。
//
// 【图示推演】
// 示例：word = 「234Adas」
//   长度 = 7 >= 3，进入字符扫描：
//     '2','3','4' -> 数字，合法
//     'A' -> 字母且在元音集合中 -> has_vowel = true
//     'd' -> 字母且非元音 -> has_consonant = true
//     'a','s' -> 均合法
//   扫描结束：has_vowel && has_consonant == true
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历字符串，n 为 word 长度。
// 空间复杂度：O(1)，元音标记表大小固定为常数。
// ============================================================================
// clang-format on

class Solution {
    public boolean isValid(String word) {
        // 长度小于 3 直接返回 false
        if (word.length() < 3) {
            return false;
        }
        boolean hasVowel = false, hasConsonant = false;
        boolean[] vs = new boolean[26];
        for (char c : "aeiou".toCharArray()) {
            vs[c - 'a'] = true;
        }
        for (char c : word.toCharArray()) {
            if (Character.isAlphabetic(c)) {
                // 通过元音表区分当前字母是元音还是辅音
                if (vs[Character.toLowerCase(c) - 'a']) {
                    hasVowel = true;
                } else {
                    hasConsonant = true;
                }
            // 出现非字母非数字字符则单词无效
            } else if (!Character.isDigit(c)) {
                return false;
            }
        }
        return hasVowel && hasConsonant;
    }
}