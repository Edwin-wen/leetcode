// clang-format off
// ============================================================================
// 10. 正则表达式匹配 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i, j) 表示字符串 s[i..] 与模式串 p[j..] 是否匹配，用记忆化数组缓存已计算的状态避免指数级重复递归。
// 若 j >= n（模式耗尽），仅当 i == m（字符串也耗尽）时匹配成功。
// 若 p[j+1] 为 '*'，则 p[j]* 有两种分支：匹配 0 次（跳过两字符转为 dfs(i, j + 2)），或在当前字符匹配时（i < m 且 s[i] == p[j] 或 p[j] == '.'）消耗 s[i] 并保持模式在 j（dfs(i + 1, j)）；否则直接比较当前单字符并进入 dfs(i + 1, j + 1)。
//
// 【图示推演】
// 示例：s = 「aa」, p = 「a*」
// dfs(0, 0): p[1]=='*' -> 选匹配0次 dfs(0,2)=F，或选匹配>=1次且 s[0]=='a' -> dfs(1,0)
// dfs(1, 0): p[1]=='*' -> 选匹配>=1次且 s[1]=='a' -> dfs(2,0)
// dfs(2, 0): p[1]=='*' -> 选匹配0次 dfs(2,2) -> j>=n 且 i==m -> true
//
// 【复杂度分析】
// - 时间复杂度：O(mn)，状态总数至多为 (m + 1)(n + 1)，每个状态至多计算一次，m、n 分别为 s 与 p 长度。
// - 空间复杂度：O(mn)，记忆化表及递归调用栈空间均为 O(mn)。
// ============================================================================
// clang-format on

class Solution {
    private Boolean[][] f;
    private String s;
    private String p;
    private int m;
    private int n;

    public boolean isMatch(String s, String p) {
        m = s.length();
        n = p.length();
        f = new Boolean[m + 1][n + 1];
        this.s = s;
        this.p = p;
        return dfs(0, 0);
    }

    private boolean dfs(int i, int j) {
        // 模式串到达末尾，只有主串也为空时才匹配
        if (j >= n) {
            return i == m;
        }
        // 若状态 (i, j) 已缓存则直接返回
        if (f[i][j] != null) {
            return f[i][j];
        }
        boolean res = false;
        // 若后一位为 '*'，可匹配 0 次或匹配当前字符后保留 '*'
        if (j + 1 < n && p.charAt(j + 1) == '*') {
            res = dfs(i, j + 2)
                || (i < m && (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.') && dfs(i + 1, j));
        } else {
            // 无 '*' 时要求当前位匹配且后续后缀也匹配
            res = i < m && (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.') && dfs(i + 1, j + 1);
        }
        return f[i][j] = res;
    }
}