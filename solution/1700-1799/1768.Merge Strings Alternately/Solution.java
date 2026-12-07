// clang-format off
// ============================================================================
// 1768. 交替合并字符串 - 方法一：直接模拟
//
// 【题目描述】
// 给你两个字符串 word1 和 word2 。请你从 word1 开始，通过交替添加字母来合并字符串。如果一个字符串比另一个字符串长，就将多出来的字母追加到合并后字符串的末尾。
//
// 返回 合并后的字符串 。
//
// 示例 1：
//
// 输入：word1 = "abc", word2 = "pqr"
// 输出："apbqcr"
// 解释：字符串合并情况如下所示：
// word1： a b c
// word2： p q r
// 合并后： a p b q c r
//
// 示例 2：
//
// 输入：word1 = "ab", word2 = "pqrs"
// 输出："apbqrs"
// 解释：注意，word2 比 word1 长，"rs" 需要追加到合并后字符串的末尾。
// word1： a b
// word2： p q r s
// 合并后： a p b q r s
//
// 示例 3：
//
// 输入：word1 = "abcd", word2 = "pq"
// 输出："apbqcd"
// 解释：注意，word1 比 word2 长，"cd" 需要追加到合并后字符串的末尾。
// word1： a b c d
// word2： p q
// 合并后： a p b q c d
//
// 提示：
//
// - 1
//
// - word1 和 word2 由小写英文字母组成
//
// 【算法思路】
// 从下标 0 开始同步遍历 word1 和 word2，每轮先判断 i < m 追加 word1[i]，再判断 i < n 追加 word2[i]。
// 当较短字符串遍历完毕后，循环继续把较长字符串剩余字符顺次追加到结果末尾。
//
// 【图示推演】
// 以 word1 = 「ab」, word2 = 「pqrs」 为例：
//   i=0: 取 'a', 取 'p' -> 「ap」
//   i=1: 取 'b', 取 'q' -> 「apbq」
//   i=2: word1 结束, 取 'r' -> 「apbqr」
//   i=3: word1 结束, 取 's' -> 「apbqrs」
//
// 【复杂度分析】
// 时间复杂度：O(m + n)，其中 m、n 分别为两字符串长度。
// 空间复杂度：O(1) 额外空间（不计返回结果字符串）。
// ============================================================================
// clang-format on

class Solution {
    public String mergeAlternately(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < m || i < n; ++i) {
            // word1 仍有字符时追加到 StringBuilder
            if (i < m) {
                ans.append(word1.charAt(i));
            }
            // word2 仍有字符时交替追加到 StringBuilder
            if (i < n) {
                ans.append(word2.charAt(i));
            }
        }
        return ans.toString();
    }
}