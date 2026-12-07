// ============================================================================
// 3136. 有效单词 - 方法一：模拟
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

public class Solution {
    public bool IsValid(string word) {
        // 有效单词长度至少为 3
        if (word.Length < 3) {
            return false;
        }

        bool hasVowel = false, hasConsonant = false;
        bool[] vs = new bool[26];
        foreach (char c in "aeiou") {
            vs[c - 'a'] = true;
        }

        foreach (char c in word) {
            if (char.IsLetter(c)) {
                char lower = char.ToLower(c);
                // 字母转小写后查表更新元音或辅音标记
                if (vs[lower - 'a']) {
                    hasVowel = true;
                } else {
                    hasConsonant = true;
                }
            // 非字母且非数字字符不满足条件，直接返回 false
            } else if (!char.IsDigit(c)) {
                return false;
            }
        }

        return hasVowel && hasConsonant;
    }
}
