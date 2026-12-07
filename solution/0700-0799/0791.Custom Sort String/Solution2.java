// clang-format off
// ============================================================================
// 791. 自定义字符串排序 - 方法二：字符计数
// 【题目描述】
// 给定两个字符串 order 和 s 。order 的所有字母都是 唯一 的，并且预先按照一些自定义的顺序排序。
//
// 对 s 的字符进行置换，使其与排序的 order 相匹配。更具体地说，如果在 order 中的字符 x 出现字符 y 之前，那么在排列后的字符串中， x 也应该出现在 y 之前。
//
// 返回 满足这个性质的 s 的任意一种排列 。
//
// 示例 1：
//
// 输入： order = "cba", s = "abcd"
//
// 输出： "cbad"
//
// 解释： "a"，"b"，"c" 在 order 中出现，所以 "a"，"b"，"c" 的顺序应该是 "c"，"b"，和 "a"。
//
// 由于 "d" 没有在 order 中出现，它可以在返回字符串的任意位置。"dcba"，"cdba"，"cbda" 也是合法的输出。
//
// 示例 2：
//
// 输入： order = "bcafg", s = "abcd"
//
// 输出： "bcad"
//
// 解释：order 中的字符 "b"、"c" 和 "a" 决定了 s 中字符的顺序。s 中的字符 "d" 没有出现在 order 中，因此其位置是可变的。
//
// 按照 order 中的出现顺序，"b"、"c" 和 "a" 应该按 "b"、"c"、"a" 的顺序排列。"d" 可以放在任何位置，因为它不受顺序限制。输出 "bcad" 正确遵循了这一规则。其他排列如 "dbca" 或 "bcda" 也是合法的，只要 "b"、"c"、"a" 的顺序保持不变。
//
// 提示:
//
// - 1 <= order.length <= 26
//
// - 1 <= s.length <= 200
//
// - order 和 s 由小写英文字母组成
//
// - order 中的所有字符都 不同
//
// 【算法思路】
// 为避免排序带来的 O(n log n) 开销，先遍历 s 统计每个小写字母的出现次数，存入长度为 26 的计数数组 cnt。
// 先按 order 的顺序遍历每个字符 c，将 cnt[c] 个 c 追加到答案中，并将 cnt[c] 清零。
// 最后遍历 26 个字母，把剩余计数大于 0（即未在 order 中出现）的字符全部追加到答案末尾。
// 【图示推演】
// 以 order = 「cba」, s = 「abcd」 为例：
//   计数 cnt: a:1, b:1, c:1, d:1
//   按 order 输出: 先放 c(1个) -> 「c」，再放 b(1个) -> 「cb」，再放 a(1个) -> 「cba」
//   追加剩余字符: 放 d(1个) -> 最终返回 「cbad」。
// 【复杂度分析】
// 时间复杂度：O(m + n + |Σ|)，线性遍历 order、s 和字符集，|Σ|=26。
// 空间复杂度：O(|Σ| + n)，用于计数数组与构造结果字符串。
// ============================================================================
// clang-format on

class Solution {
    public String customSortString(String order, String s) {
        int[] cnt = new int[26];
        for (int i = 0; i < s.length(); ++i) {
            // 统计字符串 s 中每个字符的出现次数
            ++cnt[s.charAt(i) - 'a'];
        }
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < order.length(); ++i) {
            char c = order.charAt(i);
            // 按 order 顺序输出字符并将对应计数减至 0
            while (cnt[c - 'a']-- > 0) {
                ans.append(c);
            }
        }
        for (int i = 0; i < 26; ++i) {
            // 将剩余未出现在 order 中的字符全部追加到结果
            while (cnt[i]-- > 0) {
                ans.append((char) ('a' + i));
            }
        }
        return ans.toString();
    }
}