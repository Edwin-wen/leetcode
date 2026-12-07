// clang-format off
// ============================================================================
// 791. 自定义字符串排序 - 方法一：自定义排序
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
// 先遍历 order，用长度为 26 的数组（或哈希表）d 记录每个字符在 order 中的优先级下标。
// 未在 order 中出现的字符赋予统一的默认权重（0 或 order 长度），它们在结果中聚在一起且不影响 order 内字符的相对顺序。
// 最后直接以 d[c] 作为排序关键字对字符串 s 中的字符进行排序并拼接返回。
// 【图示推演】
// 以 order = 「cba」, s = 「abcd」 为例：
//   优先级映射: d['c']=0, d['b']=1, d['a']=2, d['d']=0(默认)
//   按 d 排序 s 中字符: 'c'(0), 'd'(0), 'b'(1), 'a'(2) -> 「cdba」
//   满足 c 在 b 前、b 在 a 前的顺序要求。
// 【复杂度分析】
// 时间复杂度：O(m + n log n)，其中 m、n 分别为 order 和 s 的长度。
// 空间复杂度：O(|Σ| + n) 或 O(|Σ| + log n)，|Σ|=26 为字符集大小。
// ============================================================================
// clang-format on

class Solution {
    public String customSortString(String order, String s) {
        int[] d = new int[26];
        for (int i = 0; i < order.length(); ++i) {
            // 记录 order 中各字符对应的排序优先级
            d[order.charAt(i) - 'a'] = i;
        }
        List<Character> cs = new ArrayList<>();
        for (int i = 0; i < s.length(); ++i) {
            cs.add(s.charAt(i));
        }
        // 按自定义优先级数组 d 对字符列表排序
        cs.sort((a, b) -> d[a - 'a'] - d[b - 'a']);
        return cs.stream().map(String::valueOf).collect(Collectors.joining());
    }
}