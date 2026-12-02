// clang-format off
// ============================================================================
// 791. 自定义字符串排序 - 方法一：自定义排序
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