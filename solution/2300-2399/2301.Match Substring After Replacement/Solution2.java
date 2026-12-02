// clang-format off
// ============================================================================
// 2301. 替换字符后匹配 - 方法二：数组 + 枚举
//
// 【算法思路】
// 由于字符均为 ASCII 字符（大小写字母与数字），可用 128 x 128 的布尔二维数组 d 替代哈希表，以 O(1) 无散列开销记录 d[old][new] = true。
// 枚举 s 中每个长度为 len(sub) 的子串起点 i，逐位检查 a == b 或 d[b][a] 是否成立，一旦整段匹配即返回 true。
//
// 【图示推演】
// 以 s = 「fool3e7bar」, sub = 「leet」, mappings = [[e,3],[t,7]] 为例：
//   布尔表置 d['e']['3'] = true, d['t']['7'] = true
//   i=3 对齐 「l3e7」 与 「leet」：逐位查表均成立 -> 返回 true。
//
// 【复杂度分析】
// 时间复杂度：O(m * n + |mappings|)，其中 m、n 分别为 s 与 sub 的长度，常数更优。
// 空间复杂度：O(C^2)，其中 C = 128 为 ASCII 字符集大小。
// ============================================================================
// clang-format on

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] d = new boolean[128][128];
        for (var e : mappings) {
            // 用 128x128 布尔数组直接标记字符替换关系
            d[e[0]][e[1]] = true;
        }
        int m = s.length(), n = sub.length();
        for (int i = 0; i < m - n + 1; ++i) {
            boolean ok = true;
            for (int j = 0; j < n && ok; ++j) {
                char a = s.charAt(i + j), b = sub.charAt(j);
                // 若字符不相等且布尔表 d[b][a] 为假，则当前起点匹配失败
                if (a != b && !d[b][a]) {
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