// clang-format off
// ============================================================================
// 44. 通配符匹配 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i, j) 表示 s[i..] 与 p[j..] 这一对后缀能否完全匹配，原问题等价于 dfs(0, 0)。
// 遇到普通字符或「?」时只能一对一消耗并转移到 (i + 1, j + 1)；遇到「*」时可匹配多字符 (i + 1, j)、单字符 (i + 1, j + 1) 或空串 (i, j + 1)。
// 利用记忆化表缓存每个 (i, j) 的匹配结果，消除「*」分叉带来的大量重复子问题搜索。
//
// 【图示推演】
// 以 s = 「adceb」, p = 「*a*b」 为例：
// dfs(0, 0) 遇 '*': 尝试跳过「*」-> dfs(0, 1)('a'匹配'a') -> dfs(1, 2)('*')
// dfs(1, 2) 遇 '*': 连续吞掉 'd','c','e' -> dfs(4, 2) -> 跳过「*」-> dfs(4, 3)
// dfs(4, 3)('b'=='b') -> dfs(5, 4) 双串同时到达末尾 -> 返回 true
//
// 【复杂度分析】
// 时间复杂度 O(mn)：状态数为 mn，每个状态在记忆化下只计算常数次转移。
// 空间复杂度 O(mn)：记忆化表格与递归调用栈空间均为 O(mn) 量级。
// ============================================================================
// clang-format on

class Solution {
    private Boolean[][] f;
    private char[] s;
    private char[] p;
    private int m;
    private int n;

    public boolean isMatch(String s, String p) {
        this.s = s.toCharArray();
        this.p = p.toCharArray();
        m = s.length();
        n = p.length();
        f = new Boolean[m][n];
        return dfs(0, 0);
    }

    private boolean dfs(int i, int j) {
        // 当 s 已遍历完毕时，只有 p 也结束或余下全为「*」才算匹配
        if (i >= m) {
            return j >= n || (p[j] == '*' && dfs(i, j + 1));
        }
        if (j >= n) {
            return false;
        }
        // 查询记忆化数组 f[i][j]，避免重复展开同一后缀对
        if (f[i][j] != null) {
            return f[i][j];
        }
        if (p[j] == '*') {
            // 「*」分支依次尝试吞多字符、吞单字符及匹配空串
            f[i][j] = dfs(i + 1, j) || dfs(i + 1, j + 1) || dfs(i, j + 1);
        } else {
            // 非「*」模式只能一对一匹配当前字符后同步后移
            f[i][j] = (p[j] == '?' || s[i] == p[j]) && dfs(i + 1, j + 1);
        }
        return f[i][j];
    }
}
