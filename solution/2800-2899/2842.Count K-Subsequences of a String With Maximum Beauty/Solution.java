// clang-format off
// ============================================================================
// 2842. 统计一个字符串的 k 子序列美丽值最大的数目 - 方法一：贪心 + 组合数学
//
// 【算法思路】
// 统计每个字符的频次 f[c]；若不同字符数 cnt < k 则无解返回 0。将所有非零频次降序排列得到 vs，第 k 大的频次为 val = vs[k - 1]。
// 为使美丽值最大，所有频次严格大于 val 的字符必选，每种字符有 v 种下标选法，累乘入 ans 并递减剩余名额 k。
// 设频次恰好等于 val 的字符共有 x 个，还需从中任选 k 个字符，且每个被选字符有 val 种下标选法，
// 故最终方案数为 ans * C(x, k) * val^k (mod 10^9 + 7)，其中组合数用杨辉三角、幂次用快速幂计算。
//
// 【图示推演】
// 以 s = 「bcca」, k = 2 为例：
//   频次：f('c')=2, f('b')=1, f('a')=1 -> 降序 vs = [2, 1, 1]
//   阈值 val = vs[1] = 1，等于 val 的字符数 x = 2 ('b', 'a')
//   大于 val 的字符：'c' (频次 2) 必选 -> ans = 2，剩余 k = 1
//   从 2 个频次为 1 的字符中选 1 个：ans = 2 * C(2, 1) * 1^1 = 4
//
// 【复杂度分析】
// 时间复杂度：O(n + |Σ|^2)，其中 n 为字符串长度，|Σ| = 26（排序与组合数预处理均为常数级）。
// 空间复杂度：O(|Σ|^2)，用于存储频次数组及杨辉三角组合数表。
// ============================================================================
// clang-format on

class Solution {
    private final int mod = (int) 1e9 + 7;

    public int countKSubsequencesWithMaxBeauty(String s, int k) {
        int[] f = new int[26];
        int n = s.length();
        int cnt = 0;
        for (int i = 0; i < n; ++i) {
            if (++f[s.charAt(i) - 'a'] == 1) {
                ++cnt;
            }
        }
        if (cnt < k) {
            return 0;
        }
        Integer[] vs = new Integer[cnt];
        for (int i = 0, j = 0; i < 26; ++i) {
            if (f[i] > 0) {
                vs[j++] = f[i];
            }
        }
        // 将所有出现过的字符频次降序排列
        Arrays.sort(vs, (a, b) -> b - a);
        long ans = 1;
        // 第 k 大的频次为阈值 val，统计并列频次为 val 的字符数 x
        int val = vs[k - 1];
        int x = 0;
        for (int v : vs) {
            if (v == val) {
                ++x;
            }
        }
        for (int v : vs) {
            if (v == val) {
                break;
            }
            --k;
            // 频次严格大于 val 的字符必选，累乘其出现次数
            ans = ans * v % mod;
        }
        int[][] c = new int[x + 1][x + 1];
        for (int i = 0; i <= x; ++i) {
            c[i][0] = 1;
            for (int j = 1; j <= i; ++j) {
                c[i][j] = (c[i - 1][j - 1] + c[i - 1][j]) % mod;
            }
        }
        // 乘以组合数 C(x,k) 与快速幂 val^k
        ans = ((ans * c[x][k]) % mod) * qpow(val, k) % mod;
        return (int) ans;
    }

    private long qpow(long a, int n) {
        long ans = 1;
        for (; n > 0; n >>= 1) {
            if ((n & 1) == 1) {
                ans = ans * a % mod;
            }
            a = a * a % mod;
        }
        return ans;
    }
}