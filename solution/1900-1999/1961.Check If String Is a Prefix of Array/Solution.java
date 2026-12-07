// clang-format off
// ============================================================================
// 1961. 检查字符串是否为数组前缀 - 方法一：遍历拼接
//
// 【题目描述】
// 给你一个字符串 s 和一个字符串数组 words ，请你判断 s 是否为 words 的 前缀字符串 。
//
// 字符串 s 要成为 words 的 前缀字符串 ，需要满足：s 可以由 words 中的前 k（k 为 正数 ）个字符串按顺序相连得到，且 k 不超过 words.length 。
//
// 如果 s 是 words 的 前缀字符串 ，返回 true ；否则，返回 false 。
//
// 示例 1：
//
// 输入：s = "iloveleetcode", words = ["i","love","leetcode","apples"]
// 输出：true
// 解释：
// s 可以由 "i"、"love" 和 "leetcode" 相连得到。
//
// 示例 2：
//
// 输入：s = "iloveleetcode", words = ["apples","i","love","leetcode"]
// 输出：false
// 解释：
// 数组的前缀相连无法得到 s 。
//
// 提示：
//
// - 1 <= words.length <= 100
//
// - 1 <= words[i].length <= 20
//
// - 1 <= s.length <= 1000
//
// - words[i] 和 s 仅由小写英文字母组成
//
// 【算法思路】
// 1. s 为 words 的前缀字符串，意味着存在某个正整数 k，使 words[0..k-1] 顺次拼接后恰好等于 s。
// 2. 顺序遍历 words，不断累加已遍历单词（或其总长度）：若累计长度超过 |s|，说明不可能匹配，直接返回 false。
// 3. 若累计长度恰好等于 |s|，比较拼接结果与 s 是否相等即可；遍历完仍不足 |s| 则返回 false。
//
// 【图示推演】
// 示例：s = 「iloveleetcode」, words = [「i」, 「love」, 「leetcode」, 「apples」]
//   w = 「i」        -> 累计长度 1  < 13
//   w = 「love」     -> 累计长度 5  < 13
//   w = 「leetcode」 -> 累计长度 13 == 13 -> 拼接为 「iloveleetcode」 == s -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 s 的长度，拼接与比较的字符总数不超过 n + max(|words[i]|)。
// 空间复杂度：O(n)，用于存储拼接后的临时字符串。
// ============================================================================
// clang-format on

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder t = new StringBuilder();
        for (var w : words) {
            // 使用 StringBuilder 顺序拼接当前单词
            t.append(w);
            // 拼接长度超过 s 时提前返回 false
            if (t.length() > s.length()) {
                return false;
            }
            // 长度恰好相等时比较拼接结果与 s
            if (t.length() == s.length()) {
                return s.equals(t.toString());
            }
        }
        return false;
    }
}