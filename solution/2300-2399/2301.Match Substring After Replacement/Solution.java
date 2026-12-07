// clang-format off
// ============================================================================
// 2301. 替换字符后匹配 - 方法一：哈希表 + 枚举
//
// 【题目描述】
// 给你两个字符串 s 和 sub 。同时给你一个二维字符数组 mappings ，其中 mappings[i] = [old_i, new_i] 表示你可以将 sub 中任意数目的 old_i 字符替换为 new_i 。sub 中每个字符 不能 被替换超过一次。
//
// 如果使用 mappings 替换 0 个或者若干个字符，可以将 sub 变成 s 的一个子字符串，请你返回 true，否则返回 false 。
//
// 一个 子字符串 是字符串中连续非空的字符序列。
//
// 示例 1：
//
// 输入：s = "fool3e7bar", sub = "leet", mappings = [["e","3"],["t","7"],["t","8"]]
// 输出：true
// 解释：将 sub 中第一个 'e' 用 '3' 替换，将 't' 用 '7' 替换。
// 现在 sub = "l3e7" ，它是 s 的子字符串，所以我们返回 true 。
//
// 示例 2：
//
// 输入：s = "fooleetbar", sub = "f00l", mappings = [["o","0"]]
// 输出：false
// 解释：字符串 "f00l" 不是 s 的子串且没有可以进行的修改。
// 注意我们不能用 'o' 替换 '0' 。
//
// 示例 3：
//
// 输入：s = "Fool33tbaR", sub = "leetd", mappings = [["e","3"],["t","7"],["t","8"],["d","b"],["p","b"]]
// 输出：true
// 解释：将 sub 里第一个和第二个 'e' 用 '3' 替换，用 'b' 替换 sub 里的 'd' 。
// 得到 sub = "l33tb" ，它是 s 的子字符串，所以我们返回 true 。
//
// 提示：
//
// - 1 <= sub.length <= s.length <= 5000
//
// - 0 <= mappings.length <= 1000
//
// - mappings[i].length == 2
//
// - old_i != new_i
//
// - s 和 sub 只包含大写和小写英文字母和数字。
//
// - old_i 和 new_i 是大写、小写字母或者是个数字。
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