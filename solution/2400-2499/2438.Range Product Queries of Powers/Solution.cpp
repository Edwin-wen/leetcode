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
public:
    vector<int> productQueries(int n, vector<vector<int>>& queries) {
        vector<int> powers;
        while (n) {
            // 利用 lowbit 提取 n 二进制最低位的 2 的幂
            int x = n & -n;
            powers.push_back(x);
            // 消去已提取的最低位，保证 powers 严格递增
            n -= x;
        }
        vector<int> ans;
        const int mod = 1e9 + 7;
        for (const auto& q : queries) {
            int l = q[0], r = q[1];
            long long x = 1;
            for (int j = l; j <= r; ++j) {
                // 区间连乘并实时对 10^9 + 7 取模防止溢出
                x = x * powers[j] % mod;
            }
            ans.push_back(x);
        }
        return ans;
    }
};
