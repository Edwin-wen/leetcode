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
    public List<Integer> getGoodIndices(int[][] variables, int target) {
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < variables.length; ++i) {
            var e = variables[i];
            // 嵌套调用快速幂校验 ((a^b % 10)^c) % m == target
            int a = e[0], b = e[1], c = e[2], m = e[3];
            // 满足条件时收集下标 i
            if (qpow(qpow(a, b, 10), c, m) == target) {
                ans.add(i);
            }
        }
        return ans;
    }

    private int qpow(long a, int n, int mod) {
        // 快速幂按二进制位累乘底数并实时取模
        long ans = 1;
        for (; n > 0; n >>= 1) {
            if ((n & 1) == 1) {
                ans = ans * a % mod;
            }
            a = a * a % mod;
        }
        return (int) ans;
    }
}