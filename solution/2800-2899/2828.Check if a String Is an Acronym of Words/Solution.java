// clang-format off
// ============================================================================
// 2828. 判别首字母缩略词 - 方法一：模拟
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
// 按顺序遍历字符串数组 words，取出每个单词的首字符拼接成新字符串 t。
// 最后判断拼接结果 t 是否与目标字符串 s 完全相等。
//
// 【图示推演】
// 以 words = [「alice」, 「bob」, 「charlie」], s = 「abc」 为例：
//   w = 「alice」   -> 取首字母 'a'，t = 「a」
//   w = 「bob」     -> 取首字母 'b'，t = 「ab」
//   w = 「charlie」 -> 取首字母 'c'，t = 「abc」
//   比较 t == s -> 「abc」 == 「abc」 => true
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为 words 的长度。
// 空间复杂度：O(n)，需要额外空间存储拼接后的字符串 t。
// ============================================================================
// clang-format on

class Solution {
    public boolean isAcronym(List<String> words, String s) {
        StringBuilder t = new StringBuilder();
        for (var w : words) {
            // 使用 StringBuilder 拼接每个单词的首字符
            t.append(w.charAt(0));
        }
        // 比较拼接结果与目标字符串 s
        return t.toString().equals(s);
    }
}