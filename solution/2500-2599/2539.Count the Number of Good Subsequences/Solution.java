// clang-format off
// ============================================================================
// 2539. 好子序列的个数 - 方法一：枚举公共频次 + 组合计数
// 【题目描述】
// 如果字符串的某个 子序列 不为空，且其中每一个字符出现的频率都相同，就认为该子序列是一个好子序列。
//
// 给你一个字符串 s ，请你统计并返回它的好子序列的个数。由于答案的值可能非常大，请返回对 10^9 + 7 取余的结果作为答案。
//
// 字符串的 子序列 是指，通过删除一些（也可以不删除）字符且不改变剩余字符相对位置所组成的新字符串。
//
// 示例 1：
//
// 输入：s = "aabb"
// 输出：11
// 解释：s 的子序列的总数为 2^4 = 16 。其中，有 5 个子序列不是好子序列，分别是 "aabb"，"aabb"，"aabb"，"aabb" 以及空字符串。因此，好子序列的个数为 16 - 5 = 11 。
//
// 示例 2：
//
// 输入：s = "leet"
// 输出：12
// 解释：s 的子序列的总数为 2^4 = 16 。其中，有 4 个子序列不是好子序列，分别是 "leet"，"leet"，"leet" 以及空字符串。因此，好子序列的个数为 16 - 4 = 12 。
//
// 示例 3：
//
// 输入：s = "abcd"
// 输出：15
// 解释：s 所有非空子序列均为好子序列。因此，好子序列的个数为 16 - 1 = 15 。
//
// 提示：
//
// - 1 <= s.length <= 10^4
//
// - s 仅由小写英文字母组成
//
// 【算法思路】
// 好子序列要求非空且其中出现的每种字符频次完全相同。先统计 s 中 26 个小写字母各自的出现次数 cnt[c] 及最大频次 mx。
// 枚举好子序列中每个出现字符的公共频次 i（1 <= i <= mx）：对于原串中频次 v >= i 的字母，可以选择其中 i 个（C(v, i) 种）或完全不选（1 种），共 C(v, i) + 1 种选择；将所有满足 v >= i 的字母方案数相乘，再减去「所有字母都不选」的空子序列（减 1），即得频次为 i 的好子序列数。通过预处理阶乘数组 f 与逆元数组 g 实现 O(1) 组合数查询。
// 【图示推演】
// 以 s = 「aabb」 为例（cnt[a]=2, cnt[b]=2, mx=2）：
//   i=1: (C(2,1)+1) * (C(2,1)+1) - 1 = 3 * 3 - 1 = 8
//   i=2: (C(2,2)+1) * (C(2,2)+1) - 1 = 2 * 2 - 1 = 3
//   总计：8 + 3 = 11。
// 【复杂度分析】
// 时间复杂度：O(N + n * |Σ|)，|Σ|=26；空间复杂度：O(N)，预处理阶乘与逆元数组。
// ============================================================================
// clang-format on

class Solution {
    private static final int N = 10001;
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
        return (F[n] * G[k] % MOD) * G[n - k] % MOD;
    }

    public int countGoodSubsequences(String s) {
        int[] cnt = new int[26];
        int mx = 1;
        for (int i = 0; i < s.length(); ++i) {
            mx = Math.max(mx, ++cnt[s.charAt(i) - 'a']);
        }
        long ans = 0;
        for (int i = 1; i <= mx; ++i) {
            long x = 1;
            for (int j = 0; j < 26; ++j) {
                if (cnt[j] >= i) {
                    // 频次 >= i 的字母可选 i 个或不选，累乘方案数
                    x = x * (comb(cnt[j], i) + 1) % MOD;
                }
            }
            // 减去全不选的空子序列，累加到总答案
            ans = (ans + x - 1) % MOD;
        }
        return (int) ans;
    }
}