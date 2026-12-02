// clang-format off
// ============================================================================
// 1830. 使字符串有序的最少操作次数 - 方法一：康托展开（多重集排列 + 预处理逆元）
//
// 【算法思路】
// 题中每次操作恰好将字符串变为上一个字典序排列，因此最少操作次数等于字典序严格小于 s 的不同排列总数。
// 先预处理阶乘 f[i] = i! mod (10^9 + 7) 以及由费马小定理求得的阶乘逆元 g[i] = (i!)^(-1) mod (10^9 + 7)。
// 从左到右枚举位置 i，统计剩余字符中严格小于 s[i] 的字符总数 m：
// 若第 i 位放这些更小的字符之一，后续 n - i - 1 位的多重集排列数为 m * (n - i - 1)! / prod(cnt[c]!)，
// 累加该贡献并将 cnt[s[i]] 减 1，继续处理下一位。
//
// 【图示推演】
// 示例: s = 「cba」, 初始 cnt = {a:1, b:1, c:1}
//   i=0 ('c'): 小于 'c' 有 2 个 -> 贡献 2 * 2! / (1!*1!*1!) = 4, 移除 'c'
//   i=1 ('b'): 小于 'b' 有 1 个 -> 贡献 1 * 1! / (1!*1!) = 1, 移除 'b'
//   i=2 ('a'): 小于 'a' 有 0 个 -> 贡献 0
// 总计 4 + 1 + 0 = 5。
//
// 【复杂度分析】
// 时间复杂度：O(n * C)，其中 n 为字符串长度，字符集大小 C = 26。
// 空间复杂度：O(n + C)，存储预处理的阶乘与逆元数组。
// ============================================================================
// clang-format on

class Solution {
    private static final int N = 3010;
    private static final int MOD = (int) 1e9 + 7;
    private static final long[] f = new long[N];
    private static final long[] g = new long[N];

    static {
        f[0] = 1;
        g[0] = 1;
        for (int i = 1; i < N; ++i) {
            // 静态块预处理阶乘及费马小定理阶乘逆元
            f[i] = f[i - 1] * i % MOD;
            g[i] = qmi(f[i], MOD - 2);
        }
    }

    public static long qmi(long a, int k) {
        long res = 1;
        while (k != 0) {
            if ((k & 1) == 1) {
                res = res * a % MOD;
            }
            k >>= 1;
            a = a * a % MOD;
        }
        return res;
    }

    public int makeStringSorted(String s) {
        int[] cnt = new int[26];
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            ++cnt[s.charAt(i) - 'a'];
        }
        long ans = 0;
        for (int i = 0; i < n; ++i) {
            int m = 0;
            // 统计剩余字母中严格小于当前字符的总数 m
            for (int j = s.charAt(i) - 'a' - 1; j >= 0; --j) {
                m += cnt[j];
            }
            // 计算当前位放更小字母时的多重集排列贡献并累加
            long t = m * f[n - i - 1] % MOD;
            for (int v : cnt) {
                t = t * g[v] % MOD;
            }
            --cnt[s.charAt(i) - 'a'];
            ans = (ans + t + MOD) % MOD;
        }
        return (int) ans;
    }
}