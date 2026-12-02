// clang-format off
// ============================================================================
// 1312. 让字符串成为回文串的最少插入次数 - 方法一：记忆化搜索
// 【算法思路】
// 定义 dfs(i, j) 表示使子串 s[i..j] 成为回文串的最少插入次数；当 i >= j 时子串长度不超过 1，已是回文串，返回 0。
// 若 s[i] == s[j]，两端已匹配，转移至 dfs(i + 1, j - 1)；否则在左端或右端插入一个字符与另一端匹配，取 min(dfs(i + 1, j), dfs(i, j - 1)) + 1，并用缓存避免重复计算。
// 【图示推演】
// 示例：s = 「mbadm」
// dfs(0,4) [m==m] -> dfs(1,3) [b!=d]
//   ├─ 左插 d: 1 + dfs(1,2) [b!=a] -> 1 + min(dfs(2,2), dfs(1,1)) = 2
//   └─ 右插 b: 1 + dfs(2,3) [a!=d] -> 1 + min(dfs(3,3), dfs(2,2)) = 2
// 最终返回 dfs(0,4) = 2
// 【复杂度分析】
// 时间复杂度：O(n^2)，共有 O(n^2) 个子区间状态，每个状态仅计算一次。
// 空间复杂度：O(n^2)，用于记忆化表和递归栈空间。
// ============================================================================
// clang-format on

class Solution {
    private Integer[][] f;
    private String s;

    public int minInsertions(String s) {
        this.s = s;
        int n = s.length();
        f = new Integer[n][n];
        return dfs(0, n - 1);
    }

    private int dfs(int i, int j) {
        // 单字符或空区间已是回文，返回 0
        if (i >= j) {
            return 0;
        }
        // 若已记忆化则直接返回
        if (f[i][j] != null) {
            return f[i][j];
        }
        int ans = 1 << 30;
        if (s.charAt(i) == s.charAt(j)) {
            // 两端字符相同，直接递归内部子区间
            ans = dfs(i + 1, j - 1);
        } else {
            // 两端字符不同，插入一个字符后取两种方案的最小值
            ans = Math.min(dfs(i + 1, j), dfs(i, j - 1)) + 1;
        }
        return f[i][j] = ans;
    }
}