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

public class Solution {
    private bool?[,] f;
    private char[] s;
    private char[] p;
    private int m;
    private int n;

    public bool IsMatch(string s, string p) {
        this.s = s.ToCharArray();
        this.p = p.ToCharArray();
        m = s.Length;
        n = p.Length;
        f = new bool?[m, n];
        return Dfs(0, 0);
    }

    private bool Dfs(int i, int j) {
        // s 到达末尾后，要求 p 剩余部分全为「*」或同样到达末尾
        if (i >= m) {
            return j >= n || (p[j] == '*' && Dfs(i, j + 1));
        }
        if (j >= n) {
            return false;
        }
        // 若状态 (i, j) 已求解过则直接复用缓存结果
        if (f[i, j] != null) {
            return f[i, j].Value;
        }
        if (p[j] == '*') {
            // 「*」对应三种转移：匹配多字符、匹配单字符或匹配空串
            f[i, j] = Dfs(i + 1, j) || Dfs(i + 1, j + 1) || Dfs(i, j + 1);
        } else {
            // 非「*」字符必须当前位匹配成功且剩余后缀也能匹配
            f[i, j] = (p[j] == '?' || s[i] == p[j]) && Dfs(i + 1, j + 1);
        }
        return f[i, j].Value;
    }
}
