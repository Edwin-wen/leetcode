// clang-format off
// ============================================================================
// 1657. 确定两个字符串是否接近 - 方法一：计数 + 排序
//
// 【题目描述】
// 如果可以使用以下操作从一个字符串得到另一个字符串，则认为两个字符串 接近 ：
//
// - 操作 1：交换任意两个 现有 字符。
//
// - 例如，abcde -> aecdb
//
// - 操作 2：将一个 现有 字符的每次出现转换为另一个 现有 字符，并对另一个字符执行相同的操作。
//
// - 例如，aacabb -> bbcbaa（所有 a 转化为 b ，而所有的 b 转换为 a ）
//
// 你可以根据需要对任意一个字符串多次使用这两种操作。
//
// 给你两个字符串，word1 和 word2 。如果 word1 和 word2 接近 ，就返回 true ；否则，返回 false 。
//
// 示例 1：
//
// 输入：word1 = "abc", word2 = "bca"
// 输出：true
// 解释：2 次操作从 word1 获得 word2 。
// 执行操作 1："abc" -> "acb"
// 执行操作 1："acb" -> "bca"
//
// 示例 2：
//
// 输入：word1 = "a", word2 = "aa"
// 输出：false
// 解释：不管执行多少次操作，都无法从 word1 得到 word2 ，反之亦然。
//
// 示例 3：
//
// 输入：word1 = "cabbba", word2 = "abbccc"
// 输出：true
// 解释：3 次操作从 word1 获得 word2 。
// 执行操作 1："cabbba" -> "caabbb"
// 执行操作 2："caabbb" -> "baaccc"
// 执行操作 2："baaccc" -> "abbccc"
//
// 提示：
//
// - 1 <= word1.length, word2.length <= 10^5
//
// - word1 和 word2 仅包含小写英文字母
//
// 【算法思路】
// 操作 1（交换任意两字符）允许任意重排字符顺序；操作 2（两种现有字符互换）允许任意交换不同字符之间的频次，但不能凭空产生新字符。
// 因此两字符串接近的充要条件为：
// 1）两个字符串包含的字符种类集合完全相同；2）两个字符串各字符出现频次排序后的多重集合完全相同。
//
// 【图示推演】
// 示例：word1 = 「cabbba」, word2 = 「abbccc」
//   字符集合：word1 为 {a, b, c}，word2 为 {a, b, c} -> 种类相同
//   频次统计：word1 为 [a:2, b:3, c:1]，word2 为 [a:1, b:2, c:3]
//   频次排序：均为 [1, 2, 3] -> 相等，返回 true
//
// 【复杂度分析】
// 时间复杂度：O(m + n + C log C)，其中 m、n 为两串长度，C = 26 为字符集大小。
// 空间复杂度：O(C)，使用两个长度为 26 的计数数组。
// ============================================================================
// clang-format on

class Solution {
    public boolean closeStrings(String word1, String word2) {
        int[] cnt1 = new int[26];
        int[] cnt2 = new int[26];
        for (int i = 0; i < word1.length(); ++i) {
            // 分别统计 word1 和 word2 的字母频次
            ++cnt1[word1.charAt(i) - 'a'];
        }
        for (int i = 0; i < word2.length(); ++i) {
            ++cnt2[word2.charAt(i) - 'a'];
        }
        for (int i = 0; i < 26; ++i) {
            // 若某个字母只出现在其中一个串中，则不可能接近
            if ((cnt1[i] == 0) != (cnt2[i] == 0)) {
                return false;
            }
        }
        // 对频次排序后比较两数组是否相等
        Arrays.sort(cnt1);
        Arrays.sort(cnt2);
        return Arrays.equals(cnt1, cnt2);
    }
}