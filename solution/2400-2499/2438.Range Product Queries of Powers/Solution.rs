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

impl Solution {
    pub fn product_queries(mut n: i32, queries: Vec<Vec<i32>>) -> Vec<i32> {
        let mut powers = Vec::new();
        while n > 0 {
            // 通过 lowbit 提取最低位对应的 2 的幂
            let x = n & -n;
            powers.push(x);
            // 从 n 中减去最低位
            n -= x;
        }
        let modulo = 1_000_000_007;
        let mut ans = Vec::with_capacity(queries.len());
        for q in queries {
            let l = q[0] as usize;
            let r = q[1] as usize;
            let mut x: i64 = 1;
            for j in l..=r {
                // 使用 i64 累乘区间 [l, r] 并对 10^9 + 7 取模
                x = x * powers[j] as i64 % modulo;
            }
            ans.push(x as i32);
        }
        ans
    }
}
