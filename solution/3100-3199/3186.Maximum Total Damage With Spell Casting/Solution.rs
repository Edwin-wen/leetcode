// ============================================================================
// 3186. 施咒的最大总伤害 - 方法一：二分查找 + 记忆化搜索
//
// 【题目描述】
// 一个魔法师有许多不同的咒语。
//
// 给你一个数组 power ，其中每个元素表示一个咒语的伤害值，可能会有多个咒语有相同的伤害值。
//
// 已知魔法师使用伤害值为 power[i] 的咒语时，他们就 不能 使用伤害为 power[i] - 2 ，power[i] - 1 ，power[i] + 1 或者 power[i] + 2 的咒语。
//
// 每个咒语最多只能被使用 一次 。
//
// 请你返回这个魔法师可以达到的伤害值之和的 最大值 。
//
// 示例 1：
//
// 输入：power = [1,1,3,4]
//
// 输出：6
//
// 解释：
//
// 可以使用咒语 0，1，3，伤害值分别为 1，1，4，总伤害值为 6 。
//
// 示例 2：
//
// 输入：power = [7,1,6,6]
//
// 输出：13
//
// 解释：
//
// 可以使用咒语 1，2，3，伤害值分别为 1，6，6，总伤害值为 13 。
//
// 提示：
//
// - 1 <= power.length <= 10^5
//
// - 1 <= power[i] <= 10^9
//
// 【算法思路】
// 选定伤害值 x 后，所有相同值的咒语都可以一并选取，但不能再选 [x - 2, x + 2] 内的其他伤害值。
// 先对 power 升序排序，统计每个伤害值的出现次数 cnt[x]，并利用二分查找预计算每个位置 i 之后第一个严格大于 power[i] + 2 的下标 nxt[i]。
// 定义记忆化递归 dfs(i) 表示从下标 i 开始能获得的最大总伤害：不选当前值则跳过全部相同副本到 i + cnt[x]；选当前值则获得 x * cnt[x] 并跳到 nxt[i]，二者取较大值。
//
// 【图示推演】
// 以 power = [1, 1, 3, 4] 为例：
//   排序后: [1, 1, 3, 4], cnt={1:2, 3:1, 4:1}, nxt=[3, 3, 4, 4]
//   dfs(0): 跳过 1 -> dfs(2) = max(dfs(3)=4, 3+dfs(4)=3) = 4
//           选 1   -> 1*2 + dfs(nxt[0]=3) = 2 + 4 = 6
//   最终返回 max(4, 6) = 6
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为数组 power 的长度。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn maximum_total_damage(mut power: Vec<i32>) -> i64 {
        power.sort();
        let n = power.len();
        let mut cnt = HashMap::new();
        let mut nxt = vec![0; n];
        let mut f = vec![-1_i64; n];

        for i in 0..n {
            *cnt.entry(power[i]).or_insert(0) += 1;
            // 二分查找第一个大于等于 power[i] + 3 的下标
            let j = match power[i + 1..].binary_search_by(|&x| x.cmp(&(power[i] + 2 + 1))) {
                Ok(pos) | Err(pos) => i + 1 + pos,
            };
            nxt[i] = j;
        }

        fn dfs(
            i: usize,
            n: usize,
            power: &Vec<i32>,
            nxt: &Vec<usize>,
            f: &mut Vec<i64>,
            cnt: &HashMap<i32, i32>,
        ) -> i64 {
            if i >= n {
                return 0;
            }
            if f[i] != -1 {
                return f[i];
            }
            let c = *cnt.get(&power[i]).unwrap();
            // 不选当前值，跳过所有相同副本
            let a = dfs(i + c as usize, n, power, nxt, f, cnt);
            // 全选当前值并跳转到 nxt[i]
            let b = power[i] as i64 * c as i64 + dfs(nxt[i], n, power, nxt, f, cnt);
            f[i] = a.max(b);
            f[i]
        }

        dfs(0, n, &power, &nxt, &mut f, &cnt)
    }
}
