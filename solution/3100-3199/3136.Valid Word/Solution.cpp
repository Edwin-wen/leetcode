// clang-format off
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
// clang-format on

class Solution {
public:
    bool isValid(string word) {
        // 长度不足 3 直接判定无效
        if (word.size() < 3) {
            return false;
        }
        bool has_vowel = false, has_consonant = false;
        bool vs[26]{};
        string vowels = "aeiou";
        for (char c : vowels) {
            vs[c - 'a'] = true;
        }
        for (char c : word) {
            if (isalpha(c)) {
                if (vs[tolower(c) - 'a']) {
                    has_vowel = true;
                // 将字母转小写后查表区分元音与辅音
                } else {
                    has_consonant = true;
                }
            } else if (!isdigit(c)) {
                return false;
            // 出现非字母且非数字的非法字符，立即返回 false
            }
        }
        return has_vowel && has_consonant;
    }
};