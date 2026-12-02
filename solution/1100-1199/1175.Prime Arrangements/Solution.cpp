// clang-format off
// ============================================================================
// 1175. 质数排列 - 方法一：埃氏筛 + 乘法原理
//
// 【算法思路】
// 在 1..n 的索引中，质数位置只能放质数，合数位置（含 1）只能放合数，两者内部可以任意全排列。
// 使用埃拉托斯特尼筛法统计 [1, n] 内的质数个数 cnt：从小到大枚举 i，若未被标记则计数加 1，并将其倍数 2i, 3i, ... 全部筛掉。
// 根据乘法原理，合法排列总数为 (cnt! * (n - cnt)!) mod (10^9 + 7)。
//
// 【图示推演】
// n = 5: 筛法标记 2, 3, 5 为质数 -> cnt = 3；非质数 {1, 4} -> n - cnt = 2
// 质数下标 {2, 3, 5} 内部全排列: 3! = 6 种
// 合数下标 {1, 4} 内部全排列: 2! = 2 种
// 总方案数 = 6 * 2 = 12
//
// 【复杂度分析】
// 时间复杂度 O(n log log n)，主要为埃氏筛耗时；空间复杂度 O(n)，用于筛法布尔数组。
// ============================================================================
// clang-format on

using ll = long long;
const int MOD = 1e9 + 7;

class Solution {
public:
    int numPrimeArrangements(int n) {
        // 统计 [1, n] 内质数个数 cnt，剩余 n - cnt 个为非质数
        int cnt = count(n);
        ll ans = f(cnt) * f(n - cnt);
        return (int) (ans % MOD);
    }

    ll f(int n) {
        // 边乘边对 10^9 + 7 取模计算阶乘
        ll ans = 1;
        for (int i = 2; i <= n; ++i) ans = (ans * i) % MOD;
        return ans;
    }

    int count(int n) {
        vector<bool> primes(n + 1, true);
        int cnt = 0;
        for (int i = 2; i <= n; ++i) {
            if (primes[i]) {
                ++cnt;
                // 埃氏筛：将质数 i 的所有倍数标记为合数
                for (int j = i + i; j <= n; j += i) primes[j] = false;
            }
        }
        return cnt;
    }
};