// clang-format off
// ============================================================================
// 2301. 替换字符后匹配 - 方法一：哈希表 + 枚举
//
// 【算法思路】
// 题目规定 sub 中每个字符最多替换一次，因此先用哈希表 d 存储每个旧字符可一步替换成的新字符集合。
// 再枚举 s 中所有长度为 len(sub) 的起始位置 i，逐位核验 s[i + j] 是否等于 sub[j] 或可由 sub[j] 经映射表替换得到；若某一起点全部匹配则返回 true，否则返回 false。
//
// 【图示推演】
// 以 s = 「fool3e7bar」, sub = 「leet」, mappings = [[e,3],[t,7],[t,8]] 为例：
//   映射表 d = {'e': {'3'}, 't': {'7', '8'}}
//   i=3 对齐 「l3e7」 与 「leet」：
//     'l'=='l', '3' in d['e'], 'e'=='e', '7' in d['t'] -> 全部匹配，返回 true。
//
// 【复杂度分析】
// 时间复杂度：O(m * n + |mappings|)，其中 m、n 分别为 s 与 sub 的长度。
// 空间复杂度：O(|mappings|)，哈希表存储所有字符替换关系。
// ============================================================================
// clang-format on

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character, Set<Character>> d = new HashMap<>();
        for (var e : mappings) {
            // 建立字符替换映射表 d[old] -> {new...}
            d.computeIfAbsent(e[0], k -> new HashSet<>()).add(e[1]);
        }
        int m = s.length(), n = sub.length();
        for (int i = 0; i < m - n + 1; ++i) {
            boolean ok = true;
            for (int j = 0; j < n && ok; ++j) {
                char a = s.charAt(i + j), b = sub.charAt(j);
                // 若字符不相等且映射表中不可替换，则当前起点失败
                if (a != b && !d.getOrDefault(b, Collections.emptySet()).contains(a)) {
                    ok = false;
                }
            }
            // 当前对齐子串全部匹配，返回 true
            if (ok) {
                return true;
            }
        }
        return false;
    }
}