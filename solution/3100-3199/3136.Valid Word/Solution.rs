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

impl Solution {
    pub fn is_valid(word: String) -> bool {
        // 长度不足 3 直接返回 false
        if word.len() < 3 {
            return false;
        }

        let mut has_vowel = false;
        let mut has_consonant = false;
        let vowels = ['a', 'e', 'i', 'o', 'u'];

        for c in word.chars() {
            // 非字母数字字符非法，立即终止
            if !c.is_alphanumeric() {
                return false;
            }
            if c.is_alphabetic() {
                let lower_c = c.to_ascii_lowercase();
                // 将字母转小写并检查是否在元音数组中
                if vowels.contains(&lower_c) {
                    has_vowel = true;
                } else {
                    has_consonant = true;
                }
            }
        }

        has_vowel && has_consonant
    }
}
