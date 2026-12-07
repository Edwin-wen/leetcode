// clang-format off
// ============================================================================
// 3610. 目标和所需的最小质数个数 - 方法一：预处理 + 动态规划
//
// 【算法思路】
// 问题等价于完全背包求最小物品数：先预处理出前 1000 个质数存入 primes。
// 定义 f[i] 表示凑出总和 i 所需的最少质数个数，初始化 f[0] = 0，其余为正无穷。
// 遍历前 m 个质数 x，按容量 i 从 x 到 n 正序更新 f[i] = min(f[i], f[i - x] + 1) 以允许同一质数重复使用；最终若 f[n] 仍为正无穷则返回 -1，否则返回 f[n]。
//
// 【图示推演】
// 以 n = 10, m = 2（前 2 个质数 [2, 3]）为例：
// 初始：f = [0, inf, inf, ..., inf]
// 用质数 2 更新：f[2]=1, f[4]=2, f[6]=3, f[8]=4, f[10]=5
// 用质数 3 更新：f[3]=1, f[5]=2, f[6]=2, f[7]=3, f[8]=3, f[9]=3, f[10]=min(5, f[7]+1)=4
// 最终 f[10] = 4
//
// 【复杂度分析】
// 时间复杂度 O(m * n)，空间复杂度 O(n + M)，其中 M = 1000 为预处理的质数个数。
// ============================================================================
// clang-format on

class Solution {
public:
    int minNumberOfPrimes(int n, int m) {
        static vector<int> primes;
        if (primes.empty()) {
            int x = 2;
            int M = 1000;
            // 静态预处理前 1000 个质数，避免多次调用重复计算
            while ((int) primes.size() < M) {
                bool is_prime = true;
                for (int p : primes) {
                    if (p * p > x) break;
                    if (x % p == 0) {
                        is_prime = false;
                        break;
                    }
                }
                if (is_prime) primes.push_back(x);
                x++;
            }
        }

        vector<int> f(n + 1, INT_MAX);
        f[0] = 0;
        // 完全背包：外层枚举前 m 个质数，内层正序枚举目标和 i
        for (int x : vector<int>(primes.begin(), primes.begin() + m)) {
            for (int i = x; i <= n; ++i) {
                if (f[i - x] != INT_MAX) {
                    // 状态转移：尝试使用一个质数 x 凑出和 i
                    f[i] = min(f[i], f[i - x] + 1);
                }
            }
        }
        return f[n] < INT_MAX ? f[n] : -1;
    }
};
