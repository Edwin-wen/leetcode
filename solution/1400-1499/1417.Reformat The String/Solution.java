// clang-format off
// ============================================================================
// 1417. 重新格式化字符串 - 方法一：模拟
// 【题目描述】
// 给你一个混合了数字和字母的字符串 s，其中的字母均为小写英文字母。
//
// 请你将该字符串重新格式化，使得任意两个相邻字符的类型都不同。也就是说，字母后面应该跟着数字，而数字后面应该跟着字母。
//
// 请你返回 重新格式化后 的字符串；如果无法按要求重新格式化，则返回一个 空字符串 。
//
// 示例 1：
//
// 输入：s = "a0b1c2"
// 输出："0a1b2c"
// 解释："0a1b2c" 中任意两个相邻字符的类型都不同。 "a0b1c2", "0a1b2c", "0c2a1b" 也是满足题目要求的答案。
//
// 示例 2：
//
// 输入：s = "leetcode"
// 输出：""
// 解释："leetcode" 中只有字母，所以无法满足重新格式化的条件。
//
// 示例 3：
//
// 输入：s = "1229857369"
// 输出：""
// 解释："1229857369" 中只有数字，所以无法满足重新格式化的条件。
//
// 示例 4：
//
// 输入：s = "covid2019"
// 输出："c2o0v1i9d"
//
// 示例 5：
//
// 输入：s = "ab123"
// 输出："1a2b3"
//
// 提示：
//
// - 1 <= s.length <= 500
//
// - s 仅由小写英文字母和/或数字组成。
//
// 【算法思路】
// 将字符串 s 中的字母与数字分别收集到两个序列 a 和 b 中；若两者长度之差大于 1，则不可能交替排列，直接返回空串。
// 令较长的一类排在前面（下标 0, 2, 4, ...），将两类字符两两交错拼接；若一类比另一类多 1 个字符，最后把多余的那个字符追加到末尾即可。
// 【图示推演】
// 以 s = 「ab123」 为例：
// 分离得字母 「ab」(长 2)、数字 「123」(长 3)，差值为 1 <= 1
// 较长的数字在前，两两交错：「1a」 + 「2b」
// 追加多余数字 「3」 -> 返回 「1a2b3」
// 【复杂度分析】
// 时间复杂度：O(n)，单次分离与单次拼接；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public String reformat(String s) {
        StringBuilder a = new StringBuilder();
        StringBuilder b = new StringBuilder();
        for (char c : s.toCharArray()) {
            // 将数字与字母分别分离到 a 和 b
            if (Character.isDigit(c)) {
                a.append(c);
            } else {
                b.append(c);
            }
        }
        int m = a.length(), n = b.length();
        // 两类字符数量差超过 1 时无法交错排列
        if (Math.abs(m - n) > 1) {
            return "";
        }
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < Math.min(m, n); ++i) {
            // 让数量较多的一类字符排在前面进行交错拼接
            if (m > n) {
                ans.append(a.charAt(i));
                ans.append(b.charAt(i));
            } else {
                ans.append(b.charAt(i));
                ans.append(a.charAt(i));
            }
        }
        if (m > n) {
            ans.append(a.charAt(m - 1));
        }
        if (m < n) {
            ans.append(b.charAt(n - 1));
        }
        return ans.toString();
    }
}