// ============================================================================
// 3535. 单位转换 II - 方法一：DFS + 模逆元
// 【算法思路】
// 转换关系构成一棵以 0 为根的有向树。先从根节点 0 出发 DFS 累乘边权，求出 res[i] 表示 1 个单位 0 等于多少个单位 i（对 MOD = 10^9 + 7 取模）。
// 对于任意查询 (unitA, unitB)，1 个 unitA 等于 res[unitB] / res[unitA] 个 unitB。
// 由于 MOD = 10^9 + 7 是质数，根据费马小定理，res[unitA] 的乘法逆元为 res[unitA]^(MOD - 2) % MOD，用快速幂计算即可。
// 【图示推演】
// 以 conversions = [[0, 1, 2], [0, 2, 6]], queries = [[1, 2], [1, 0]] 为例：
// 1. DFS 求基准转换值：res[0] = 1, res[1] = 2, res[2] = 6
// 2. 查询 [1, 2]：res[2] * inv(res[1]) = 6 * 2^(-1) ≡ 3 (mod 10^9+7)
// 3. 查询 [1, 0]：res[0] * inv(res[1]) = 1 * 2^(-1) ≡ 500000004 (mod 10^9+7)
// 【复杂度分析】
// 时间复杂度：O(n + q log MOD)，DFS 遍历 O(n)，每次查询快速幂求逆元 O(log MOD)。
// 空间复杂度：O(n)，用于存储邻接表、res 数组与递归栈。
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

        fn dfs(s: usize, mul: i64, g: &Vec<Vec<(usize, i64)>>, res: &mut Vec<i64>) {
            res[s] = mul;
            for &(t, w) in &g[s] {
                // DFS 累乘边权并取模，记录每个单位相对 0 的倍数
                dfs(t, mul * w % MOD, g, res);
            }
        }

        dfs(0, 1, &g, &mut res);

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
            // 通过费马小定理计算 res[y] * res[x]^(MOD-2) % MOD
            ans.push((res[y] * qpow(res[x], 1_000_000_005) % MOD) as i32);
        }
        ans
    }
}
