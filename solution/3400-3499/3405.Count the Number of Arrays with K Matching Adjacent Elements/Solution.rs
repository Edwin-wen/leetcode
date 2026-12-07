// ============================================================================
// 3405. 统计恰好有 K 个相等相邻元素的数组数目 - 方法一：组合数学 + 快速幂
//
// 【算法思路】
// 长度为 n 的数组共有 n - 1 个相邻位置，其中恰好 k 处相等、其余 n - 1 - k 处不等，等价于将数组划分为 n - k 个连续常值段。
// 从 n - 1 个相邻位置中选出 k 个相等位置的方案数为 C(n - 1, k)；首段有 m 种取值，后续每段须与前段不同各有 m - 1 种取值。
// 预处理阶乘数组 f 与阶乘逆元数组 g，结合快速幂即可计算 C(n - 1, k) * m * (m - 1)^(n - k - 1) mod (10^9 + 7)。
//
// 【图示推演】
// 示例: n = 3, m = 2, k = 1 -> 划分成 n - k = 2 个常值段
// 相邻空隙共 n - 1 = 2 处，选 k = 1 处相等：C(2, 1) = 2 种切法
//   切法 1: [a, a | b]  切法 2: [a | b, b]
// 每段填数: 首段 m = 2 种，次段 m - 1 = 1 种 -> 2 * 1 = 2 种
// 总方案数: C(2, 1) * 2 * 1^1 = 4
//
// 【复杂度分析】
// 时间复杂度：O(log(n - k))（忽略预处理阶乘与逆元的时间）。
// 空间复杂度：O(1)（忽略预处理数组空间）。
// ============================================================================

impl Solution {
    pub fn count_good_arrays(n: i32, m: i32, k: i32) -> i32 {
        const N: usize = 1e5 as usize + 10;
        const MOD: i64 = 1_000_000_007;
        use std::sync::OnceLock;

        static F: OnceLock<Vec<i64>> = OnceLock::new();
        static G: OnceLock<Vec<i64>> = OnceLock::new();

        // 快速幂计算 a^k mod m
        fn qpow(mut a: i64, mut k: i64, m: i64) -> i64 {
            let mut res = 1;
            while k != 0 {
                if k & 1 == 1 {
                    res = res * a % m;
                }
                a = a * a % m;
                k >>= 1;
            }
            res
        }

        // 使用 OnceLock 惰性预处理阶乘与逆元数组
        fn init() -> (&'static Vec<i64>, &'static Vec<i64>) {
            F.get_or_init(|| {
                let mut f = vec![1i64; N];
                for i in 1..N {
                    f[i] = f[i - 1] * i as i64 % MOD;
                }
                f
            });

            G.get_or_init(|| {
                let f = F.get().unwrap();
                let mut g = vec![1i64; N];
                for i in 1..N {
                    g[i] = qpow(f[i], MOD - 2, MOD);
                }
                g
            });

            (F.get().unwrap(), G.get().unwrap())
        }

        fn comb(f: &[i64], g: &[i64], m: usize, n: usize) -> i64 {
            // 利用阶乘及逆元计算组合数 C(m, n) mod MOD
            f[m] * g[n] % MOD * g[m - n] % MOD
        }

        let (f, g) = init();
        let n = n as usize;
        let m = m as i64;
        let k = k as usize;

        let c = comb(f, g, n - 1, k);
        let pow = qpow(m - 1, (n - 1 - k) as i64, MOD);
        // 套用组合公式返回好数组总数
        (c * m % MOD * pow % MOD) as i32
    }
}
