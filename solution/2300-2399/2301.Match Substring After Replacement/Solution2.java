// clang-format off
// ============================================================================
// 2301. 替换字符后匹配 - 方法二：数组 + 枚举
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