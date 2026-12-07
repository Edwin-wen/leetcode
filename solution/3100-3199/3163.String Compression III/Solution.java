// clang-format off
// ============================================================================
// 3163. 压缩字符串 III - 方法一：双指针
//
// 【题目描述】
// 给你一个字符串 word，请你使用以下算法进行压缩：
//
// - 从空字符串 comp 开始。当 word 不为空 时，执行以下操作：
//
// - 移除 word 的最长单字符前缀，该前缀由单一字符 c 重复多次组成，且该前缀长度 最多 为 9 。
//
// - 将前缀的长度和字符 c 追加到 comp 。
//
// 返回字符串 comp 。
//
// 示例 1：
//
// 输入：word = "abcde"
//
// 输出："1a1b1c1d1e"
//
// 解释：
//
// 初始时，comp = "" 。进行 5 次操作，每次操作分别选择 "a"、"b"、"c"、"d" 和 "e" 作为前缀。
//
// 对每个前缀，将 "1" 和对应的字符追加到 comp。
//
// 示例 2：
//
// 输入：word = "aaaaaaaaaaaaaabb"
//
// 输出："9a5a2b"
//
// 解释：
//
// 初始时，comp = ""。进行 3 次操作，每次操作分别选择 "aaaaaaaaa"、"aaaaa" 和 "bb" 作为前缀。
//
// - 对于前缀 "aaaaaaaaa"，将 "9" 和 "a" 追加到 comp。
//
// - 对于前缀 "aaaaa"，将 "5" 和 "a" 追加到 comp。
//
// - 对于前缀 "bb"，将 "2" 和 "b" 追加到 comp。
//
// 提示：
//
// - 1 <= word.length <= 2 * 10^5
//
// - word 仅由小写英文字母组成。
//
// 【算法思路】
// 使用双指针（或 groupby）将字符串 word 划分为若干段连续相同字符的区间，每段字符为 c、长度为 k。
// 按照题目要求，每次最多取 9 个相同字符，因此反复取 x = min(9, k) 并将 x 与 c 追加到结果中，同时令 k -= x，直至整段消费完毕。
//
// 【图示推演】
// 示例：word = 「aaaaaaaaaaaaaabb」
//   第 1 段：字符 'a' 连续出现 k = 14 次
//     取 x = min(9, 14) = 9 -> 追加 「9a」，剩余 k = 5
//     取 x = min(9, 5) = 5  -> 追加 「5a」，剩余 k = 0
//   第 2 段：字符 'b' 连续出现 k = 2 次 -> 追加 「2b」
//   拼接结果：「9a5a2b」
//
// 【复杂度分析】
// 时间复杂度：O(n)，双指针线性扫描字符串，每个字符访问一次，n 为 word 长度。
// 空间复杂度：O(n)，用于构建压缩结果字符串。
// ============================================================================
// clang-format on

class Solution {
    public String compressedString(String word) {
        StringBuilder ans = new StringBuilder();
        int n = word.length();
        for (int i = 0; i < n;) {
            int j = i + 1;
            // 扩展右指针 j 统计连续相同字符的长度 k
            while (j < n && word.charAt(j) == word.charAt(i)) {
                ++j;
            }
            int k = j - i;
            while (k > 0) {
                // 每次最多取 9 个字符追加到 StringBuilder
                int x = Math.min(9, k);
                ans.append(x).append(word.charAt(i));
                k -= x;
            }
            // 将左指针移动到下一段起点
            i = j;
        }
        return ans.toString();
    }
}