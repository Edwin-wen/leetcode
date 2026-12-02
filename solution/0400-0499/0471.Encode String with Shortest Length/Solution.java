// clang-format off
// ============================================================================
// 471. 编码最短长度的字符串 - 方法一：区间动态规划
//
// 【算法思路】
// 定义 f[i][j] 为子串 s[i..j] 经过合法编码后能得到的最短字符串。当子串长度小于 5 时（例如 「aaaa」 编码为 「4[a]」 长度仍为 4），压缩无法缩短长度，直接保留原串。
// 对于任意区间 [i, j]，有两种编码方式取更短者：
// 1) 整段周期压缩 g(i, j)：利用双倍串 (t + t).find(t, 1) 找出 t = s[i..j] 的最小周期长度 k；若 k < len(t)，则可编码为 (len(t)/k) + 「[」 + f[i][i + k - 1] + 「]」（括号内递归复用已求得的最短周期编码）；
// 2) 枚举分割点 k in [i, j - 1]，将区间拆为左右两部分拼接 f[i][k] + f[k + 1][j]。
// 按区间左端点 i 从大到小、右端点 j 从小到大的顺序递推，保证所有子区间均先于大区间计算完毕。
//
// 【图示推演】
// 以 s = 「aaaaa」(n = 5) 为例：
// 长度 <= 4 的区间均不压缩，如 f[0][0]=「a」, ..., f[0][3]=「aaaa」
// 计算 [0, 4] (t = 「aaaaa」, 长度 5):
// 1) g(0, 4): (t+t).find(t, 1) = 1 < 5 -> cnt = 5, f[0][0] = 「a」 -> 「5[a]」(长 4)
// 2) 分割比较: min(f[0][k]+f[k+1][4]) 最小长度为 5 > 4
// 最终 f[0][4] = 「5[a]」。
//
// 【复杂度分析】
// 时间复杂度：O(n^3)，状态数为 O(n^2)，每个状态枚举分割点与字符串操作（若计入字符串拼接开销最坏可到 O(n^4)，n <= 150）。
// 空间复杂度：O(n^2)，（不计结果串长度总和）DP 表共有 O(n^2) 个子串状态。
// ============================================================================
// clang-format on

class Solution {
    private String s;
    private String[][] f;

    public String encode(String s) {
        this.s = s;
        int n = s.length();
        f = new String[n][n];
        for (int i = n - 1; i >= 0; --i) {
            for (int j = i; j < n; ++j) {
                f[i][j] = g(i, j);
                if (j - i + 1 > 4) {
                    // 当区间长度大于 4 时枚举拆分点 k，尝试组合两个更短的子编码
                    for (int k = i; k < j; ++k) {
                        String t = f[i][k] + f[k + 1][j];
                        if (f[i][j].length() > t.length()) {
                            f[i][j] = t;
                        }
                    }
                }
            }
        }
        return f[0][n - 1];
    }

    private String g(int i, int j) {
        String t = s.substring(i, j + 1);
        // 长度不足 5 直接保留原文，避免无效或变长的压缩
        if (t.length() < 5) {
            return t;
        }
        // 通过双倍字符串匹配最小周期 k，并填入周期子串的最优编码 f[i][i+k-1]
        int k = (t + t).indexOf(t, 1);
        if (k < t.length()) {
            int cnt = t.length() / k;
            return String.format("%d[%s]", cnt, f[i][i + k - 1]);
        }
        return t;
    }
}