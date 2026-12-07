// clang-format off
// ============================================================================
// 2828. 判别首字母缩略词 - 方法二：模拟（空间优化）
//
// 【题目描述】
// 给你一个字符串数组 words 和一个字符串 s ，请你判断 s 是不是 words 的 首字母缩略词 。
//
// 如果可以按顺序串联 words 中每个字符串的第一个字符形成字符串 s ，则认为 s 是 words 的首字母缩略词。例如，"ab" 可以由 ["apple", "banana"] 形成，但是无法从 ["bear", "aardvark"] 形成。
//
// 如果 s 是 words 的首字母缩略词，返回 true ；否则，返回 false 。
//
// 示例 1：
//
// 输入：words = ["alice","bob","charlie"], s = "abc"
// 输出：true
// 解释：words 中 "alice"、"bob" 和 "charlie" 的第一个字符分别是 'a'、'b' 和 'c'。因此，s = "abc" 是首字母缩略词。
//
// 示例 2：
//
// 输入：words = ["an","apple"], s = "a"
// 输出：false
// 解释：words 中 "an" 和 "apple" 的第一个字符分别是 'a' 和 'a'。
// 串联这些字符形成的首字母缩略词是 "aa" 。
// 因此，s = "a" 不是首字母缩略词。
//
// 示例 3：
//
// 输入：words = ["never","gonna","give","up","on","you"], s = "ngguoy"
// 输出：true
// 解释：串联数组 words 中每个字符串的第一个字符，得到字符串 "ngguoy" 。
// 因此，s = "ngguoy" 是首字母缩略词。
//
// 提示：
//
// - 1 <= words.length <= 100
//
// - 1 <= words[i].length <= 10
//
// - 1 <= s.length <= 100
//
// - words[i] 和 s 由小写英文字母组成
//
// 【算法思路】
// 无需构造新字符串：先检查 words 的长度是否等于 s 的长度，不等则直接返回 false。
// 再按下标 i 逐一比对 words[i] 的首字符与 s[i]，一旦不匹配立即提前返回 false。
//
// 【图示推演】
// 以 words = [「an」, 「apple」], s = 「a」 为例：
//   len(words) = 2 != len(s) = 1 -> 直接返回 false
// 以 words = [「alice」, 「bob」], s = 「ab」 为例：
//   i=0: 'a' == 'a'，i=1: 'b' == 'b' -> 全部匹配返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为 words 的长度。
// 空间复杂度：O(1)，仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
    public boolean isAcronym(List<String> words, String s) {
        // 长度不等直接返回 false
        if (words.size() != s.length()) {
            return false;
        }
        for (int i = 0; i < s.length(); ++i) {
            // 逐位比对第 i 个单词首字符与 s.charAt(i)
            if (words.get(i).charAt(0) != s.charAt(i)) {
                return false;
            }
        }
        return true;
    }
}