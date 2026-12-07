// clang-format off
// ============================================================================
// 2109. 向字符串添加空格 - 方法一：双指针
// 【题目描述】
// 给你一个下标从 0 开始的字符串 s ，以及一个下标从 0 开始的整数数组 spaces 。
//
// 数组 spaces 描述原字符串中需要添加空格的下标。每个空格都应该插入到给定索引处的字符值 之前 。
//
// - 例如，s = "EnjoyYourCoffee" 且 spaces = [5, 9] ，那么我们需要在 'Y' 和 'C' 之前添加空格，这两个字符分别位于下标 5 和下标 9 。因此，最终得到 "Enjoy Your Coffee" 。
//
// 请你添加空格，并返回修改后的字符串。
//
// 示例 1：
//
// 输入：s = "LeetcodeHelpsMeLearn", spaces = [8,13,15]
// 输出："Leetcode Helps Me Learn"
// 解释：
// 下标 8、13 和 15 对应 "LeetcodeHelpsMeLearn" 中加粗斜体字符。
// 接着在这些字符前添加空格。
//
// 示例 2：
//
// 输入：s = "icodeinpython", spaces = [1,5,7,9]
// 输出："i code in py thon"
// 解释：
// 下标 1、5、7 和 9 对应 "icodeinpython" 中加粗斜体字符。
// 接着在这些字符前添加空格。
//
// 示例 3：
//
// 输入：s = "spacing", spaces = [0,1,2,3,4,5,6]
// 输出：" s p a c i n g"
// 解释：
// 字符串的第一个字符前可以添加空格。
//
// 提示：
//
// - 1 <= s.length <= 3 * 10^5
//
// - s 仅由大小写英文字母组成
//
// - 1 <= spaces.length <= 3 * 10^5
//
// - 0 <= spaces[i] <= s.length - 1
//
// - spaces 中的所有值 严格递增
//
// 【算法思路】
// 数组 spaces 严格递增，表示在原字符串 s 的哪些下标字符之前插入空格。
// 使用双指针 i 遍历字符串 s，指针 j 指向下一个待插入空格的目标下标 spaces[j]：
// 每当 i == spaces[j] 时，先向结果缓冲追加一个空格并令 j 自增，再追加字符 s[i]，从而避免原地插入带来的 O(n^2) 搬移开销。
// 【图示推演】
// 示例: s = 「EnjoyYourCoffee」, spaces = [5, 9]
// i=0..4: 追加 「Enjoy」, j 停在 0 (spaces[0]=5)
// i=5 == spaces[0]: 先追加 ' ' 且 j=1，再追加 'Y' -> 「Enjoy Y」
// i=6..8: 追加 「our」 -> 「Enjoy Your」
// i=9 == spaces[1]: 先追加 ' ' 且 j=2，再追加 'C' -> 最终 「Enjoy Your Coffee」
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为 s 的长度，m 为 spaces 的长度。
// 空间复杂度：O(n + m)，用于存储构造后的结果字符串。
// ============================================================================
// clang-format on

class Solution {
    public String addSpaces(String s, int[] spaces) {
        StringBuilder ans = new StringBuilder();
        for (int i = 0, j = 0; i < s.length(); ++i) {
            // 当前下标命中 spaces[j] 时先插入空格并递增 j
            if (j < spaces.length && i == spaces[j]) {
                ans.append(' ');
                ++j;
            }
            // 追加原字符串第 i 个字符
            ans.append(s.charAt(i));
        }
        return ans.toString();
    }
}