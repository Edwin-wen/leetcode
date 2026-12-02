// clang-format off
// ============================================================================
// 2478. 完美分割的方案数 - 方法一：动态规划 + 前缀和优化
// 【算法思路】
// 若首字符不是质数或末字符是质数，则无法完成完美分割，直接返回 0。
// 设 f[i][j] 表示将前 i 个字符分成 j 段的完美分割方案数，初始 f[0][0] = 1；并维护前缀和 g[i][j] = sum_{t=0..i} f[t][j]。
// 位置 i 可作为某段结尾当且仅当 i >= minLength、s[i-1] 为非质数，且 i == n 或 s[i] 为质数；此时 f[i][j] = g[i - minLength][j - 1]，每步更新前缀和并取模 10^9 + 7。
// 【图示推演】
// 示例: s = 「23542185131」, k = 3, minLength = 2
// 合法切分点 (前非质数、后质数或末尾): i = 4 (「4|2」), i = 7 (「8|5」), i = 9 (「1|3」), i = 11 (末尾)
// i=4:  f[4][1] = g[2][0] = 1
// i=7:  f[7][2] = g[5][1] = 1
// i=9:  f[9][2] = g[7][1] = 1
// i=11: f[11][3] = g[9][2] = f[7][2] + f[9][2] + ... = 3 -> 返回 3。
// 【复杂度分析】
// 时间复杂度：O(nk)，其中 n 为字符串长度，k 为分割段数，借助前缀和将每次转移优化至 O(1)。
// 空间复杂度：O(nk)，二维 DP 数组与前缀和数组共占用 O(nk) 空间。
// ============================================================================
// clang-format on

class Solution {
    public int beautifulPartitions(String s, int k, int minLength) {
        int n = s.length();
        // 首字符须为质数且末字符须为非质数，否则无解
        if (!prime(s.charAt(0)) || prime(s.charAt(n - 1))) {
            return 0;
        }
        int[][] f = new int[n + 1][k + 1];
        int[][] g = new int[n + 1][k + 1];
        f[0][0] = 1;
        g[0][0] = 1;
        final int mod = (int) 1e9 + 7;
        for (int i = 1; i <= n; ++i) {
            // 检查位置 i 能否作为合法段尾（长度足够且后继为质数或末尾）
            if (i >= minLength && !prime(s.charAt(i - 1)) && (i == n || prime(s.charAt(i)))) {
                for (int j = 1; j <= k; ++j) {
                    // 借前缀和 g[i-minLength][j-1] 直接求和转移
                    f[i][j] = g[i - minLength][j - 1];
                }
            }
            for (int j = 0; j <= k; ++j) {
                g[i][j] = (g[i - 1][j] + f[i][j]) % mod;
            }
        }
        return f[n][k];
    }

    private boolean prime(char c) {
        return c == '2' || c == '3' || c == '5' || c == '7';
    }
}