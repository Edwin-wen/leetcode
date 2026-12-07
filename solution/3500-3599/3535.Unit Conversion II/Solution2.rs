// ============================================================================
// 3535. 单位转换 II - 方法二：显式栈 + 模逆元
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
