// clang-format off
// ============================================================================
// 2438. 二的幂数组中查询范围内的乘积 - 方法一：位运算 + 模拟
//
// 【算法思路】
// 将正整数 n 分解为最少个数的 2 的幂之和，等价于提取 n 的二进制表示中所有为 1 的位。反复取最低位的 1（lowbit：x = n & -n）并令 n -= x，即可按升序构造出数组 powers。
// 由于 n <= 10^9，powers 的长度至多为 30。对每个查询 [l, r]，直接遍历区间 [l, r] 连乘并对 10^9 + 7 取模即可。
//
// 【图示推演】
// 示例：n = 15 (二进制 1111), queries = [[0,1], [2,2], [0,3]]
// lowbit 分解: 15 -> 1, 14 -> 2, 12 -> 4, 8 -> 8 => powers = [1, 2, 4, 8]
// 查询 [0, 1]: 1 * 2 = 2
// 查询 [2, 2]: 4
// 查询 [0, 3]: 1 * 2 * 4 * 8 = 64 => 返回 [2, 4, 64]
//
// 【复杂度分析】
// - 时间复杂度：O(m log n)，其中 m 为 queries 长度，每次查询最多连乘 O(log n) 项。
// - 空间复杂度：O(log n)，用于存储数组 powers。
// ============================================================================
// clang-format on

class Solution {
    public int[] productQueries(int n, int[][] queries) {
        int[] powers = new int[Integer.bitCount(n)];
        for (int i = 0; n > 0; ++i) {
            // 使用 lowbit 按升序提取 n 的所有 2 的幂
            int x = n & -n;
            powers[i] = x;
            // 消除最低位的 1
            n -= x;
        }
        int m = queries.length;
        int[] ans = new int[m];
        final int mod = (int) 1e9 + 7;
        for (int i = 0; i < m; ++i) {
            int l = queries[i][0], r = queries[i][1];
            long x = 1;
            for (int j = l; j <= r; ++j) {
                // 用 long 累乘区间元素并取模避免整型溢出
                x = x * powers[j] % mod;
            }
            ans[i] = (int) x;
        }
        return ans;
    }
}
