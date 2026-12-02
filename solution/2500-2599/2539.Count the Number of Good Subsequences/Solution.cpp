// clang-format off
// ============================================================================
// 2539. 好子序列的个数 - 方法一：枚举公共频次 + 组合计数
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

int N = 10001;
int MOD = 1e9 + 7;
long f[10001];
long g[10001];

long qmi(long a, long k, long p) {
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

int init = []() {
    f[0] = 1;
    g[0] = 1;
    for (int i = 1; i < N; ++i) {
        // 预处理阶乘 f[i] 及其模逆元 g[i]
        f[i] = f[i - 1] * i % MOD;
        g[i] = qmi(f[i], MOD - 2, MOD);
    }
    return 0;
}();

int comb(int n, int k) {
    return (f[n] * g[k] % MOD) * g[n - k] % MOD;
}

class Solution {
public:
    int countGoodSubsequences(string s) {
        int cnt[26]{};
        int mx = 1;
        for (char& c : s) {
            mx = max(mx, ++cnt[c - 'a']);
        }
        long ans = 0;
        for (int i = 1; i <= mx; ++i) {
            long x = 1;
            for (int j = 0; j < 26; ++j) {
                if (cnt[j] >= i) {
                    // 频次 >= i 的字母可选 i 个或不选，累乘方案数
                    x = (x * (comb(cnt[j], i) + 1)) % MOD;
                }
            }
            // 减去全不选的空子序列，累加到总答案
            ans = (ans + x - 1) % MOD;
        }
        return ans;
    }
};