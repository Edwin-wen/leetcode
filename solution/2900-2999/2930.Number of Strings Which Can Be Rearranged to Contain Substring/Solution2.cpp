// clang-format off
// ============================================================================
// 2930. 重新排列后包含指定子字符串的字符串数目 - 方法二：逆向思维 + 容斥原理
//
// 【算法思路】
// 正面统计较繁琐，转为用总串数 26^n 减去不合法串数。记集合 A 为缺 'l'、B 为缺 't'、C 为 'e' 不足 2 个（0 个或 1 个）。
// 由容斥原理 |A U B U C| = |A| + |B| + |C| - |A∩B| - |A∩C| - |B∩C| + |A∩B∩C|，各项均可直接用快速幂计算，最后对 10^9 + 7 取模（注意处理减法可能产生的负数）。
//
// 【图示推演】
// 以 n = 4 为例，各集合大小：
//   tot = 26^4 = 456976
//   a = b = 25^4, c = 25^4 + 4 * 25^3
//   ab = 24^4, ac = bc = 24^4 + 4 * 24^3, abc = 23^4 + 4 * 23^3
//   tot - (a + b + c - ab - ac - bc + abc) = 12
//
// 【复杂度分析】
// 时间复杂度：O(log n)，仅需常数次快速幂运算。
// 空间复杂度：O(1)，仅使用常数级额外变量。
// ============================================================================
// clang-format on

class Solution {
public:
    int stringCount(int n) {
        const int mod = 1e9 + 7;
        using ll = long long;
        auto qpow = [&](ll a, int n) {
            ll ans = 1;
            for (; n; n >>= 1) {
                if (n & 1) {
                    ans = ans * a % mod;
                }
                a = a * a % mod;
            }
            return ans;
        };
        ll a = qpow(25, n);
        ll b = a;
        // 不含 e 或恰含 1 个 e 的方案数：25^n + n * 25^(n-1)
        ll c = (qpow(25, n) + n * qpow(25, n - 1) % mod) % mod;
        ll ab = qpow(24, n);
        ll ac = (qpow(24, n) + n * qpow(24, n - 1) % mod) % mod;
        ll bc = ac;
        // 同时缺 l、t 且 e 不足 2 个的方案数：23^n + n * 23^(n-1)
        ll abc = (qpow(23, n) + n * qpow(23, n - 1) % mod) % mod;
        ll tot = qpow(26, n);
        // 总方案 26^n 减去容斥并集，加 mod 再取模保证结果非负
        return ((tot - (a + b + c - ab - ac - bc + abc)) % mod + mod) % mod;
    }
};