// ============================================================================
// 3535. 单位转换 II - 方法二：显式栈 + 模逆元
// 【题目描述】
// 有 n 种单位，编号从 0 到 n - 1。
//
// 给定一个二维整数数组 conversions，长度为 n - 1，其中 conversions[i] = [sourceUnit_i, targetUnit_i, conversionFactor_i] ，表示一个 sourceUnit_i 类型的单位等于 conversionFactor_i 个 targetUnit_i 类型的单位。
//
// 同时给定一个长度为 q 的 2 维整数数组 queries，其中 queries[i] = [unitA_i, unitB_i]。
//
// 返回一个长度为 q 的数组 answer，其中 answer[i] 表示多少个 unitB_i 类型的单位等于 1 个 unitA_i 类型的单位，并且当 p 和 q 互质的时候可以表示为 p/q。以 pq^-1 返回每个 answer[i] 对 10^9 + 7 取模 的值，其中 q^-1 表示 q 模 10^9 + 7 的乘法逆元。
//
// 示例 1：
//
// 输入：conversions = [[0,1,2],[0,2,6]], queries = [[1,2],[1,0]]
//
// 输出：[3,500000004]
//
// 解释：
//
// - 在第一次查询中，我们可以反向使用 conversions[0]，然后使用 conversions[1] 将单位 1 转换为 3 个单位的类型 2。
//
// - 在第二次查询中，我们可以反向使用 conversions[0] 将单位 1 转换为 1/2 个单位的类型 0。我们返回 500000004 因为它是 2 的乘法逆元。
//
// [图示见题面]
//
// 示例 2：
//
// 输入：conversions = [[0,1,2],[0,2,6],[0,3,8],[2,4,2],[2,5,4],[3,6,3]], queries = [[1,2],[0,4],[6,5],[4,6],[6,1]]
//
// 输出：[3,12,1,2,83333334]
//
// 解释：
//
// - 在第一次查询中，我们可以反向使用 conversions[0]，然后使用 conversions[1] 将单位 1 转换为 3 个单位的类型 2。
//
// - 在第二次查询中，我们可以使用 conversions[1]，然后使用 conversions[3] 将单位 0 转换为 12 个单位的类型 4。
//
// - 在第三次查询中，我们可以使用 conversions[5]，反向使用 conversions[2]，conversions[1]，然后使用 conversions[4] 将单位 6 转换为 1 个单位的类型 5。
//
// - 在第四次查询中，我们可以反向使用 conversions[3]，反向使用 conversions[1]，conversions[2]，然后使用 conversions[5] 将单位 4 转换为 2 个单位的类型 6。
//
// - 在第五次查询中，我们可以反向使用 conversions[5]，反向使用 conversions[2]，然后使用 conversions[0] 将单位 6 转换为 1/12 个单位的类型 1。我们返回 83333334 因为它是 12 的乘法逆元。
//
// [图示见题面]
//
// 提示：
//
// - 2 <= n <= 10^5
//
// - conversions.length == n - 1
//
// - 0 <= sourceUnit_i, targetUnit_i < n
//
// - 1 <= conversionFactor_i <= 10^9
//
// - 1 <= q <= 10^5
//
// - queries.length == q
//
// - 0 <= unitA_i, unitB_i < n
//
// - 保证 0 单位可以通过正向或反向转换的组合唯一地转换为任何其他单位。
//
// 【算法思路】
// 转换关系构成以 0 为根的有向树，为避免链状树导致递归 DFS 栈溢出，改用显式栈迭代遍历求出每个单位相对于单位 0 的转换倍数 res[i]。
// 栈中存放 (单位 s, 累计因子 mul)，初始压入 (0, 1)；每次弹出后写入 res[s]，并将后继 (t, mul * w % MOD) 压栈。
// 处理查询 (unitA, unitB) 时，利用费马小定理快速幂计算 res[unitB] * res[unitA]^(MOD - 2) % MOD。
// 【图示推演】
// 以 conversions = [[0, 1, 2], [0, 2, 6]] 为例：
// 1. 初始栈 [(0, 1)] -> 弹出 (0, 1)，res[0]=1，压入 (1, 2), (2, 6)
// 2. 依次弹出得 res[2]=6, res[1]=2
// 3. 查询 [1, 2] 得 6 * inv(2) % MOD = 3；查询 [1, 0] 得 1 * inv(2) % MOD = 500000004
// 【复杂度分析】
// 时间复杂度：O(n + q log MOD)，显式栈遍历 O(n)，每次查询快速幂求逆元 O(log MOD)。
// 空间复杂度：O(n)，邻接表、res 数组与显式栈共占用 O(n) 空间。
// ============================================================================

impl Solution {
    pub fn query_conversions(conversions: Vec<Vec<i32>>, queries: Vec<Vec<i32>>) -> Vec<i32> {
        const MOD: i64 = 1_000_000_007;
        let n = conversions.len() + 1;

        let mut g = vec![Vec::<(usize, i64)>::new(); n];
        for e in conversions {
            g[e[0] as usize].push((e[1] as usize, e[2] as i64));
        }

        let mut res = vec![0_i64; n];
        // 显式栈迭代遍历有向树，防止深链栈溢出
        let mut stk = vec![(0_usize, 1_i64)];
        while let Some((s, mul)) = stk.pop() {
            res[s] = mul;
            for &(t, w) in &g[s] {
                stk.push((t, mul * w % MOD));
            }
        }

        // 快速幂求模逆元
        fn qpow(mut x: i64, mut n: i32) -> i64 {
            let mut res = 1_i64;
            while n > 0 {
                if n & 1 == 1 {
                    res = res * x % MOD;
                }
                x = x * x % MOD;
                n >>= 1;
            }
            res
        }

        let mut ans = Vec::with_capacity(queries.len());
        for q in queries {
            let x = q[0] as usize;
            let y = q[1] as usize;
            // 计算 res[y] * res[x]^(MOD-2) % MOD
            ans.push((res[y] * qpow(res[x], 1_000_000_005) % MOD) as i32);
        }
        ans
    }
}
