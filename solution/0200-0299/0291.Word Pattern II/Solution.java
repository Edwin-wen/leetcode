// clang-format off
// ============================================================================
// 291. 单词规律 II - 方法一：DFS 回溯枚举子串与双射剪枝
//
// 【算法思路】
// 由于字符串 s 中没有空格分隔，每个模式字符对应的非空子串长度未知，需要通过回溯搜索所有可能的切分方案。
// 定义 dfs(i, j) 表示 pattern[i..] 能否与 s[j..] 匹配。在当前状态中，枚举 s[j..k) 作为 pattern[i] 的候选子串 t，并用哈希表 d 记录「字符 -> 子串」、集合 vis 记录「已被其他字符占用的子串」以维护双射：
// 1. 若 c = pattern[i] 已有映射 d[c]，仅当 d[c] == t 时才继续递归 dfs(i + 1, k)；
// 2. 若 c 尚未映射且 t 未在 vis 中出现，则临时建立绑定并递归，失败后撤销状态回溯。
// 剪枝：若剩余模式字符数 (m - i) 大于剩余字符串长度 (n - j)，由于每个字符至少匹配 1 个字符，直接返回 false。
//
// 【图示推演】
// 示例：pattern = 「abab」, s = 「redblueredblue」
// dfs(0,0): 'a' 试 「r」 -> ... 无法匹配完 -> 回溯
// dfs(0,0): 'a' 试 「red」 (d={'a':'red'}, vis={'red'})
//   dfs(1,3): 'b' 试 「blue」 (d={'a':'red','b':'blue'})
//     dfs(2,7): 'a' 命中 d['a']=='red' -> dfs(3,10): 'b' 命中 d['b']=='blue' -> dfs(4,14) 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n^m)，最坏情况下对每个模式字符需要枚举切分点，m、n 分别为 pattern 与 s 的长度。
// - 空间复杂度：O(m + n)，递归栈深度为 O(m)，哈希表与集合保存映射子串总长不超过 O(n)。
// ============================================================================
// clang-format on

class Solution {
    private Set<String> vis;
    private Map<Character, String> d;
    private String p;
    private String s;
    private int m;
    private int n;

    public boolean wordPatternMatch(String pattern, String s) {
        vis = new HashSet<>();
        d = new HashMap<>();
        this.p = pattern;
        this.s = s;
        m = p.length();
        n = s.length();
        return dfs(0, 0);
    }

    private boolean dfs(int i, int j) {
        // 双指针同步到达末尾返回 true，剩余长度不足时提前剪枝返回 false
        if (i == m && j == n) {
            return true;
        }
        if (i == m || j == n || m - i > n - j) {
            return false;
        }
        char c = p.charAt(i);
        for (int k = j + 1; k <= n; ++k) {
            String t = s.substring(j, k);
            // 若字符 c 已有映射且等于 t，直接沿该切分向下递归
            if (d.getOrDefault(c, "").equals(t)) {
                if (dfs(i + 1, k)) {
                    return true;
                }
            }
            // 若字符 c 尚未映射且子串 t 未被占用，试探绑定并在回溯时撤销
            if (!d.containsKey(c) && !vis.contains(t)) {
                d.put(c, t);
                vis.add(t);
                if (dfs(i + 1, k)) {
                    return true;
                }
                vis.remove(t);
                d.remove(c);
            }
        }
        return false;
    }
}