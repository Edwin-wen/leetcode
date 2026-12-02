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

public class Solution {
    private string s;
    private string p;
    private int m;
    private int n;
    private int[,] f;

    public bool IsMatch(string s, string p) {
        m = s.Length;
        n = p.Length;
        f = new int[m + 1, n + 1];
        this.s = s;
        this.p = p;
        return dfs(0, 0);
    }

    private bool dfs(int i, int j) {
        // 模式串结束时，仅当主串也恰好结束才返回 true
        if (j >= n) {
            return i == m;
        }
        // 记忆化剪枝：已计算过直接返回缓存结果
        if (f[i, j] != 0) {
            return f[i, j] == 1;
        }
        int res = -1;
        // 若 p[j+1] == '*'，尝试跳过该组合或消费一个匹配的 s[i]
        if (j + 1 < n && p[j + 1] == '*') {
            if (dfs(i, j + 2) || (i < m && (s[i] == p[j] || p[j] == '.') && dfs(i + 1, j))) {
                res = 1;
            }
        // 否则检查当前字符是否匹配并向后推进
        } else if (i < m && (s[i] == p[j] || p[j] == '.') && dfs(i + 1, j + 1)) {
            res = 1;
        }
        f[i, j] = res;
        return res == 1;
    }
}
