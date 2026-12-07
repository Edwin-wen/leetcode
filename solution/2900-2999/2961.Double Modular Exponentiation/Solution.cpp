// clang-format off
// ============================================================================
// 2961. 双模幂运算 - 方法一：模拟 + 快速幂
//
// 【题目描述】
// 给你一个下标从 0 开始的二维数组 variables ，其中 variables[i] = [a_i, b_i, c_i, m_i]，以及一个整数 target 。
//
// 如果满足以下公式，则下标 i 是 好下标：
//
// - 0 <= i < variables.length
//
// - ((a_i^b_i % 10)^c_i) % m_i == target
//
// 返回一个由 好下标 组成的数组，顺序不限 。
//
// 示例 1：
//
// 输入：variables = [[2,3,3,10],[3,3,3,1],[6,1,1,4]], target = 2
// 输出：[0,2]
// 解释：对于 variables 数组中的每个下标 i ：
// 1) 对于下标 0 ，variables[0] = [2,3,3,10] ，(2^3 % 10)^3 % 10 = 2 。
// 2) 对于下标 1 ，variables[1] = [3,3,3,1] ，(3^3 % 10)^3 % 1 = 0 。
// 3) 对于下标 2 ，variables[2] = [6,1,1,4] ，(6^1 % 10)^1 % 4 = 2 。
// 因此，返回 [0,2] 作为答案。
//
// 示例 2：
//
// 输入：variables = [[39,3,1000,1000]], target = 17
// 输出：[]
// 解释：对于 variables 数组中的每个下标 i ：
// 1) 对于下标 0 ，variables[0] = [39,3,1000,1000] ，(39^3 % 10)^1000 % 1000 = 1 。
// 因此，返回 [] 作为答案。
//
// 提示：
//
// - 1 <= variables.length <= 100
//
// - variables[i] == [a_i, b_i, c_i, m_i]
//
// - 1 <= a_i, b_i, c_i, m_i <= 10^3
//
// - 0 <= target <= 10^3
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