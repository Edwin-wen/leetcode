// clang-format off
// ============================================================================
// 3405. 统计恰好有 K 个相等相邻元素的数组数目 - 方法一：组合数学 + 快速幂
//
// 【算法思路】
// 长度为 n 的数组共有 n - 1 个相邻位置，其中恰好 k 处相等、其余 n - 1 - k 处不等，等价于将数组划分为 n - k 个连续常值段。
// 从 n - 1 个相邻位置中选出 k 个相等位置的方案数为 C(n - 1, k)；首段有 m 种取值，后续每段须与前段不同各有 m - 1 种取值。
// 预处理阶乘数组 f 与阶乘逆元数组 g，结合快速幂即可计算 C(n - 1, k) * m * (m - 1)^(n - k - 1) mod (10^9 + 7)。
//
// 【图示推演】
// 示例: n = 3, m = 2, k = 1 -> 划分成 n - k = 2 个常值段
// 相邻空隙共 n - 1 = 2 处，选 k = 1 处相等：C(2, 1) = 2 种切法
//   切法 1: [a, a | b]  切法 2: [a | b, b]
// 每段填数: 首段 m = 2 种，次段 m - 1 = 1 种 -> 2 * 1 = 2 种
// 总方案数: C(2, 1) * 2 * 1^1 = 4
//
// 【复杂度分析】
// 时间复杂度：O(log(n - k))（忽略预处理阶乘与逆元的时间）。
// 空间复杂度：O(1)（忽略预处理数组空间）。
// ============================================================================
// clang-format on

const int MX = 1e5 + 10;
const int MOD = 1e9 + 7;
long long f[MX];
long long g[MX];

// 快速幂计算 a^k mod MOD
long long qpow(long a, int k) {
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

// 静态初始化预处理阶乘数组 f 与逆元数组 g
int init = []() {
    f[0] = g[0] = 1;
    for (int i = 1; i < MX; ++i) {
        f[i] = f[i - 1] * i % MOD;
        g[i] = qpow(f[i], MOD - 2);
    }
    return 0;
}();

long long comb(int m, int n) {
    // 利用阶乘及逆元计算组合数 C(m, n) mod MOD
    return f[m] * g[n] % MOD * g[m - n] % MOD;
}

class Solution {
public:
    int countGoodArrays(int n, int m, int k) {
        // 套用组合公式 C(n - 1, k) * m * (m - 1)^(n - k - 1) mod MOD
        return comb(n - 1, k) * m % MOD * qpow(m - 1, n - k - 1) % MOD;
    }
};