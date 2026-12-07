// clang-format off
// ============================================================================
// 4002. 统计有效序列数目 - 方法一：组合数学
// 【算法思路】
// 将 n 拆分为 k 个正整数的有序方案总数为 C(n-1, k-1)。乘积为偶数等价于「至少含一个偶数」，用正难则反减去「全部为奇数」的方案数。
// 若全为奇数，令每项为 2a_i + 1 (a_i >= 0)，则 sum(a_i) = (n-k)/2，仅当 n 与 k 同奇偶时存在，方案数为 C((n+k)/2 - 1, k - 1)。预处理阶乘及逆元即可 O(1) 求组合数。
// 【图示推演】
// n = 5, k = 3: 总方案数 C(4, 2) = 6
// n + k = 8 为偶数，存在全奇数方案: (n+k)/2 - 1 = 3
// 全奇数方案数 C(3, 2) = 3 (对应 [1,1,3], [1,3,1], [3,1,1])
// 有效方案数 = 6 - 3 = 3
// 【复杂度分析】
// 预处理时间复杂度 O(N log M)，单次查询 O(1)，空间复杂度 O(N)，其中 N = 5*10^5, M = 10^9+7。
// ============================================================================
// clang-format on

class Solution {
    static final int MX = 500001;
    static final long MOD = 1000000007L;
    static long[] f = new long[MX];
    static long[] g = new long[MX];

    static {
        f[0] = 1;
        g[0] = 1;
        for (int i = 1; i < MX; i++) {
            // 预处理阶乘数组 f[i] = i! mod MOD
            f[i] = f[i - 1] * i % MOD;
            g[i] = pow(f[i], MOD - 2);
        }
    }

    static long pow(long a, long b) {
        long res = 1;
        while (b > 0) {
            if ((b & 1) == 1) {
                res = res * a % MOD;
            }
            a = a * a % MOD;
            b >>= 1;
        }
        return res;
    }

    static long comb(int n, int k) {
        return f[n] * g[k] % MOD * g[n - k] % MOD;
    }

    public int countValidSequences(int n, int k) {
        // 隔板法求将 n 拆分为 k 个正整数的总方案数 C(n-1, k-1)
        long ans = comb(n - 1, k - 1);
        if ((n + k) % 2 == 0) {
            // n 与 k 同奇偶时，减去全为奇数的方案数 C((n+k)/2-1, k-1)
            ans = (ans - comb((n + k) / 2 - 1, k - 1) + MOD) % MOD;
        }
        return (int) ans;
    }
}