// clang-format off
// ============================================================================
// 1967. 作为子字符串出现在单词中的字符串数目 - 方法一：遍历模拟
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