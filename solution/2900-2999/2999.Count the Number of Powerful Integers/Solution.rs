// ============================================================================
// 2999. 统计强大整数的数目 - 方法一：数位 DP（记忆化搜索）
// 【算法思路】
// 利用前缀和思想将区间 [start, finish] 的计数转化为 count(finish) - count(start - 1)，其中 count(x) 表示 [0, x] 内满足后缀为 s 且各位不超过 limit 的整数个数。
// 将上界转为字符串 t，定义 dfs(pos, lim) 表示当前填到第 pos 位、是否受上界紧约束 lim 时的合法方案数：高位枚举 0..min(上界位, limit)，剩余位数等于 |s| 时，若不受限则直接返回 1，受限时需判断 s <= t[pos:]。
// 【图示推演】
// 以 start = 1, finish = 6000, limit = 4, s = 「124」 为例：
//   1. count(start - 1 = 0)：len(「0」) < len(「124」)，直接返回 0
//   2. count(finish = 6000)：共 4 位，后 3 位固定匹配 「124」
//      pos=0（最高位）：受限上界 6 与 limit=4 取较小值 up = 4
//      枚举 i in {0, 1, 2, 3, 4}，均满足 i < 6，故后续 lim = false，直接返回 1
//      共 5 种方案（124, 1124, 2124, 3124, 4124），答案 = 5 - 0 = 5。
// 【复杂度分析】
// 时间复杂度 O(log(finish) * limit)，状态数不超过上界位数；空间复杂度 O(log(finish))。
// ============================================================================

impl Solution {
    pub fn number_of_powerful_int(start: i64, finish: i64, limit: i32, s: String) -> i64 {
        fn count(x: i64, limit: i32, s: &str) -> i64 {
            let t = x.to_string();
            if t.len() < s.len() {
                return 0;
            }

            let t_bytes: Vec<u8> = t.bytes().collect();
            let mut f = [-1_i64; 20];

            fn dfs(pos: usize, lim: bool, t: &[u8], s: &str, limit: i32, f: &mut [i64; 20]) -> i64 {
                if t.len() < s.len() {
                    return 0;
                }

                if !lim && f[pos] != -1 {
                    return f[pos];
                }

                // 剩余位数恰好等于后缀长度时，受限需检查后缀是否不小于 s
                if t.len() - pos == s.len() {
                    if lim {
                        let suffix = &t[pos..];
                        let suffix_str = String::from_utf8_lossy(suffix);
                        return if suffix_str.as_ref() >= s { 1 } else { 0 };
                    } else {
                        return 1;
                    }
                }

                let mut ans = 0;
                // 当前位可选数字上限受上界字符与 limit 双重约束
                let up = if lim {
                    (t[pos] - b'0').min(limit as u8)
                } else {
                    limit as u8
                };

                for i in 0..=up {
                    let next_lim = lim && i == t[pos] - b'0';
                    ans += dfs(pos + 1, next_lim, t, s, limit, f);
                }

                if !lim {
                    f[pos] = ans;
                }

                ans
            }

            dfs(0, true, &t_bytes, s, limit, &mut f)
        }

        let a = count(start - 1, limit, &s);
        let b = count(finish, limit, &s);
        // 利用前缀相减得到区间 [start, finish] 内的强大整数数目
        b - a
    }
}
