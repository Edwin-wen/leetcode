// clang-format off
// ============================================================================
// 205. 同构字符串 - 方法一：双哈希表（双向映射校验）
//
// 【算法思路】
// 同构要求字符串 s 与 t 之间存在双射（一一对应）：相同字符必须映射到同一字符，且不同字符不能映射到同一字符。
// 仅校验 s -> t 的单向映射会漏判「ab」与「aa」这类多对一冲突，因此需要同时维护 d1 (s -> t) 和 d2 (t -> s) 两张映射表。
// 同步遍历 s[i] 和 t[i]：若任一方向的已有映射与当前字符对冲突则返回 false，否则双向写入映射。
//
// 【图示推演】
// 例1：s = 「egg」, t = 「add」
//   i=0: (e, a) -> d1[e]=a, d2[a]=e
//   i=1: (g, d) -> d1[g]=d, d2[d]=g
//   i=2: (g, d) -> d1[g]==d 且 d2[d]==g，一致，返回 true
// 例2：s = 「ab」, t = 「aa」 -> i=1 时 d2[a]=a != b，冲突返回 false
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串长度，单次线性遍历。
// 空间复杂度：O(|Σ|)，字符集大小不超过 ASCII 字符数。
// ============================================================================
// clang-format on

class Solution {
    public boolean isIsomorphic(String s, String t) {
        // d1 维护 s -> t 映射，d2 维护 t -> s 反向映射以保证双射
        Map<Character, Character> d1 = new HashMap<>();
        Map<Character, Character> d2 = new HashMap<>();
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            char a = s.charAt(i), b = t.charAt(i);
            // 校验正向映射冲突（同一 s 字符对应了不同 t 字符）
            if (d1.containsKey(a) && d1.get(a) != b) {
                return false;
            }
            // 校验反向映射冲突（不同 s 字符挤占了同一 t 字符）
            if (d2.containsKey(b) && d2.get(b) != a) {
                return false;
            }
            d1.put(a, b);
            d2.put(b, a);
        }
        return true;
    }
}