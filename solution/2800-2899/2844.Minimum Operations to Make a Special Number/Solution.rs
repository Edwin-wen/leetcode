// ============================================================================
// 2844. 生成特殊数字的最少操作 - 方法一：记忆化搜索
//
// 【算法思路】
// 能被 25 整除等价于最终留下的数字模 25 余数为 0（全部删除视为 0，余数也为 0）。
// 定义记忆化搜索 dfs(i, k)：处理到第 i 位且当前已保留前缀模 25 的余数为 k 时，使剩余部分合法所需的最少删除次数。
// 边界 i == n 时，若 k == 0 返回 0，否则返回 n（表示不合法）。
// 转移有两种选择：删除第 i 位（dfs(i+1, k) + 1）或保留第 i 位（dfs(i+1, (k*10 + num[i]) % 25)），取最小值。
//
// 【图示推演】
// 以 num = 「2245047」 为例：
//   保留 2,2,4,5,0 -> 余数依次 2 -> 22 -> 24 -> 20 -> 0
//   删除末尾 4, 7（操作数 +2），最终 i=7, k=0 -> 返回 0
//   总删除次数为 2（得到 「22450」，可被 25 整除）
//
// 【复杂度分析】
// 时间复杂度：O(25 * n)，共有 n × 25 个状态，每个状态 O(1) 转移。
// 空间复杂度：O(25 * n)，用于存储记忆化数组与递归栈。
// ============================================================================

impl Solution {
    pub fn minimum_operations(num: String) -> i32 {
        let n = num.len();
        let bytes = num.as_bytes();

        let mut memo = vec![vec![-1; 25]; n];

        fn dfs(i: usize, k: usize, n: usize, bytes: &[u8], memo: &mut Vec<Vec<i32>>) -> i32 {
            if i == n {
                // 遍历完所有位后，仅余数为 0 合法，否则返回 n
                return if k == 0 { 0 } else { n as i32 };
            }

            if memo[i][k] != -1 {
                return memo[i][k];
            }

            // delete current digit
            // 选择删除当前位，操作次数 +1
            let mut res = dfs(i + 1, k, n, bytes, memo) + 1;

            // keep current digit
            let digit = (bytes[i] - b'0') as usize;
            let nk = (k * 10 + digit) % 25;
            // 选择保留当前位，更新模 25 余数并取较小值
            res = res.min(dfs(i + 1, nk, n, bytes, memo));

            memo[i][k] = res;
            res
        }

        dfs(0, 0, n, &bytes, &mut memo)
    }
}
