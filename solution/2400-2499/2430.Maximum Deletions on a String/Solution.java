// clang-format off
// ============================================================================
// 2430. 对字母串可执行的最大删除数 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i) 表示删除后缀 s[i..] 所需的最大操作数，答案为 dfs(0)。每次至少可以一步删除整个剩余后缀，故初始值为 1。
// 枚举删除前缀长度 j (1 <= j <= (n - i) / 2)，若 s[i..i+j) 与 s[i+j..i+2j) 相等，则可转移到 1 + dfs(i + j)。
// 为在 O(1) 时间内判断两段子串相等，预处理最长公共前缀数组 g[i][j]（表示 s[i..] 与 s[j..] 的 LCP 长度），当 g[i][i+j] >= j 时即满足相等条件。
//
// 【图示推演】
// 示例: s = 「aaabaab」, n = 7
// dfs(0): j=1 时 s[0:1]==s[1:2](「a」) -> 1 + dfs(1)
// dfs(1): j=3 时 s[1:4]==s[4:7](「aab」) -> 1 + dfs(4)
// dfs(4): j=1 时 s[4:5]==s[5:6](「a」) -> 1 + dfs(5)
// dfs(5): 「ab」无法拆分 -> dfs(5)=1, 回溯得 dfs(0)=4
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，预处理 LCP 表与记忆化搜索均为 O(n^2)，其中 n 为字符串长度。
// - 空间复杂度：O(n^2)，用于存储 LCP 二维数组 g（直接切片判等的实现为 O(n) 空间）。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private Integer[] f;
    private int[][] g;

    public int deleteString(String s) {
        n = s.length();
        f = new Integer[n];
        g = new int[n + 1][n + 1];
        for (int i = n - 1; i >= 0; --i) {
            for (int j = i + 1; j < n; ++j) {
                if (s.charAt(i) == s.charAt(j)) {
                    // 倒序递推计算最长公共前缀数组 g[i][j]
                    g[i][j] = g[i + 1][j + 1] + 1;
                }
            }
        }
        return dfs(0);
    }

    private int dfs(int i) {
        if (i == n) {
            return 0;
        }
        if (f[i] != null) {
            return f[i];
        }
        f[i] = 1;
        for (int j = 1; j <= (n - i) / 2; ++j) {
            // 当 g[i][i+j] >= j 时，前后两段长度为 j 的子串完全相同
            if (g[i][i + j] >= j) {
                // 尝试删除前 j 个字符并更新最大操作数
                f[i] = Math.max(f[i], 1 + dfs(i + j));
            }
        }
        return f[i];
    }
}