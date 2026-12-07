// clang-format off
// ============================================================================
// 1967. 作为子字符串出现在单词中的字符串数目 - 方法一：遍历模拟
//
// 【题目描述】
// 给你一个字符串数组 patterns 和一个字符串 word ，统计 patterns 中有多少个字符串是 word 的子字符串。返回字符串数目。
//
// 子字符串 是字符串中的一个连续字符序列。
//
// 示例 1：
//
// 输入：patterns = ["a","abc","bc","d"], word = "abc"
// 输出：3
// 解释：
// - "a" 是 "abc" 的子字符串。
// - "abc" 是 "abc" 的子字符串。
// - "bc" 是 "abc" 的子字符串。
// - "d" 不是 "abc" 的子字符串。
// patterns 中有 3 个字符串作为子字符串出现在 word 中。
//
// 示例 2：
//
// 输入：patterns = ["a","b","c"], word = "aaaaabbbbb"
// 输出：2
// 解释：
// - "a" 是 "aaaaabbbbb" 的子字符串。
// - "b" 是 "aaaaabbbbb" 的子字符串。
// - "c" 不是 "aaaaabbbbb" 的字符串。
// patterns 中有 2 个字符串作为子字符串出现在 word 中。
//
// 示例 3：
//
// 输入：patterns = ["a","a","a"], word = "ab"
// 输出：3
// 解释：patterns 中的每个字符串都作为子字符串出现在 word "ab" 中。
//
// 提示：
//
// - 1 <= patterns.length <= 100
//
// - 1 <= patterns[i].length <= 100
//
// - 1 <= word.length <= 100
//
// - patterns[i] 和 word 由小写英文字母组成
//
// 【算法思路】
// 1. 题目数据规模较小（patterns 与 word 长度均不超过 100），无需构建复杂自动机。
// 2. 直接遍历 patterns 中的每个模式串 p，调用语言内置的子串匹配方法判断 p 是否为 word 的子串，若成立则计数器加 1。
//
// 【图示推演】
// 示例：patterns = [「a」, 「abc」, 「bc」, 「d」], word = 「abc」
//   「a」   in 「abc」 -> 是 (ans = 1)
//   「abc」 in 「abc」 -> 是 (ans = 2)
//   「bc」  in 「abc」 -> 是 (ans = 3)
//   「d」   in 「abc」 -> 否 (ans = 3)
//
// 【复杂度分析】
// 时间复杂度：O(n * m * L)，其中 n 为 patterns 长度，m 为 word 长度，L 为模式串平均长度。
// 空间复杂度：O(1)，仅使用常数级辅助变量。
// ============================================================================
// clang-format on

class Solution {
    public int numOfStrings(String[] patterns, String word) {
        int ans = 0;
        // 遍历每个模式串
        for (String p : patterns) {
            // 判断 p 是否为 word 的子串并累加计数
            if (word.contains(p)) {
                ++ans;
            }
        }
        return ans;
    }
}