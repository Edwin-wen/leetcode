// clang-format off
// ============================================================================
// 1119. 删去字符串中的元音 - 方法一：模拟
// 【题目描述】
// 给你一个字符串 s ，请你删去其中的所有元音字母 'a'，'e'，'i'，'o'，'u'，并返回这个新字符串。
//
// 示例 1：
//
// 输入：s = "leetcodeisacommunityforcoders"
// 输出："ltcdscmmntyfrcdrs"
//
// 示例 2：
//
// 输入：s = "aeiou"
// 输出：""
//
// 提示：
//
// - 1 <= S.length <= 1000
//
// - s 仅由小写英文字母组成
//
// 【算法思路】
// 从左到右遍历字符串 s 中的每个字符，若当前字符不是元音字母（a、e、i、o、u），则追加到结果字符串中。
// 单次线性扫描即可完成过滤，避免多次替换带来的重复遍历开销。
// 【图示推演】
// 示例：s = 「leetcode」
// 遍历: l(留) -> e(删) -> e(删) -> t(留) -> c(留) -> o(删) -> d(留) -> e(删)
// 结果: 「ltcd」
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 s 的长度。
// 空间复杂度：O(1)（不计返回结果字符串空间）。
// ============================================================================
// clang-format on

class Solution {
    public String removeVowels(String s) {
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            // 判断当前字符是否不为元音
            if (!(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')) {
                // 使用 StringBuilder 拼接保留字符
                ans.append(c);
            }
        }
        return ans.toString();
    }
}