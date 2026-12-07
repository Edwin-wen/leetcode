// clang-format off
// ============================================================================
// 3881. 恰好看到 K 个人的方向选择 - 方法一：组合数学 + 枚举
// 【算法思路】
// 下标 pos 左侧有 l = pos 人，右侧有 r = n - pos - 1 人；左侧选「L」可见、右侧选「R」可见，而 pos 自身选「L」或「R」均不影响计数，故有 2 种选法。
// 预处理阶乘与模逆元后，枚举左侧可见人数 a（0 <= a <= min(k, l)），则右侧需可见 b = k - a 人，若 b <= r 则累加 2 * C(l, a) * C(r, b) 并取模。
// 【图示推演】
// 以 n = 3, pos = 2, k = 1 为例：左侧 l = 2 人，右侧 r = 0 人：
//   a = 0 -> b = 1 > r(0)，跳过
//   a = 1 -> b = 0 <= r(0)，方案数 += 2 * C(2, 1) * C(0, 0) = 2 * 2 * 1 = 4
//   最终答案为 4
// 【复杂度分析】
// 时间复杂度：O(n)（含预处理），单次查询 O(min(k, pos))；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    private static final int N = 100001;
    private static final int MOD = (int) 1e9 + 7;
    private static final long[] F = new long[N];
    private static final long[] G = new long[N];

    static {
        F[0] = 1;
        G[0] = 1;
        for (int i = 1; i < N; ++i) {
            // 预处理阶乘 F[i] 及其模逆元 G[i]
            F[i] = F[i - 1] * i % MOD;
            G[i] = qmi(F[i], MOD - 2, MOD);
        }
    }

    public static long qmi(long a, long k, long p) {
        long res = 1;
        while (k != 0) {
            if ((k & 1) == 1) {
                res = res * a % p;
            }
            k >>= 1;
            a = a * a % p;
        }
        return res;
    }

    public static long comb(int n, int k) {
        // O(1) 计算组合数 C(n, k) mod MOD
        return (F[n] * G[k] % MOD) * G[n - k] % MOD;
    }

    public int countVisiblePeople(int n, int pos, int k) {
        // 计算 pos 左侧人数 l 与右侧人数 r
        int l = pos, r = n - pos - 1;
        long ans = 0;

        for (int a = 0; a <= Math.min(k, l); ++a) {
            int b = k - a;
            if (b <= r) {
                // 枚举左侧可见人数 a，累加左右组合方案并乘以 pos 自身的 2 种选法
                ans = (ans + 2 * comb(l, a) % MOD * comb(r, b) % MOD) % MOD;
            }
        }
        return (int) ans;
    }
}
