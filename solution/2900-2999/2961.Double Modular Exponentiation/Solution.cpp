// clang-format off
// ============================================================================
// 2961. 双模幂运算 - 方法一：模拟 + 快速幂
//
// 【算法思路】
// 逐个遍历 variables[i] = [a, b, c, m]，按题意计算 ((a^b % 10)^c) % m 并判断是否等于 target。
// 由于指数 b、c 可达 1000，直接连乘容易溢出，采用快速幂（二进制幂）在 O(log b + log c) 时间内安全完成取模幂运算。
//
// 【图示推演】
// 以 variables = [[2,3,3,10], [3,3,3,1], [6,1,1,4]], target = 2 为例：
//   i=0: (2^3 % 10)^3 % 10 = 8^3 % 10 = 512 % 10 = 2 == target -> 加入 0
//   i=1: (3^3 % 10)^3 % 1  = 0 != target
//   i=2: (6^1 % 10)^1 % 4  = 6 % 4 = 2 == target -> 加入 2
//   返回 [0, 2]
//
// 【复杂度分析】
// 时间复杂度：O(n log M)，n 为数组长度，M 为指数 b、c 的最大值。
// 空间复杂度：O(1)，不计返回结果数组，仅使用常数级额外变量。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> getGoodIndices(vector<vector<int>>& variables, int target) {
        vector<int> ans;
        // 快速幂计算 (a^n) % mod，时间复杂度 O(log n)
        auto qpow = [&](long long a, int n, int mod) {
            long long ans = 1;
            for (; n; n >>= 1) {
                if (n & 1) {
                    ans = ans * a % mod;
                }
                a = a * a % mod;
            }
            return (int) ans;
        };
        for (int i = 0; i < variables.size(); ++i) {
            auto e = variables[i];
            int a = e[0], b = e[1], c = e[2], m = e[3];
            // 嵌套两次快速幂校验 ((a^b % 10)^c) % m == target
            if (qpow(qpow(a, b, 10), c, m) == target) {
                // 满足条件时将下标 i 加入好下标列表
                ans.push_back(i);
            }
        }
        return ans;
    }
};