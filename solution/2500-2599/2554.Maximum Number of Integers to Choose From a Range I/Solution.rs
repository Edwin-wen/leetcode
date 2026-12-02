// ============================================================================
// 2554. 从一个范围内选择最多整数 I - 方法一：贪心 + 枚举
//
// 【算法思路】
// 要在总和不超过 maxSum 的前提下选择尽可能多的整数，根据贪心策略应优先选择最小的可用正整数。
// 先将 banned 存入哈希集合以便 O(1) 判禁，然后从 1 到 n 从小到大枚举整数 i：
// 若当前和 s + i > maxSum，由于后续整数更大，直接结束循环；否则若 i 不在禁选集合中就选入。
//
// 【图示推演】
// 以 banned = [1, 6, 5], n = 5, maxSum = 6 为例：
//   i=1: 在 banned 中，跳过
//   i=2: 可选，s = 0+2 = 2 <= 6 -> 选 2, ans = 1
//   i=3: 可选，s = 2+3 = 5 <= 6 -> 选 3, ans = 2
//   i=4: s+4 = 9 > 6 -> 超出上限，提前终止，返回 2。
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 m 为 banned 长度，建表耗时 O(m)，枚举耗时 O(n)。
// 空间复杂度：O(m)，哈希集合存储禁选元素。
// ============================================================================

use std::collections::HashSet;
impl Solution {
    pub fn max_count(banned: Vec<i32>, n: i32, max_sum: i32) -> i32 {
        // 将 banned 转为 HashSet 便于快速判禁
        let mut set = banned.into_iter().collect::<HashSet<i32>>();
        let mut sum = 0;
        let mut ans = 0;
        for i in 1..=n {
            // 累加超限时提前结束贪心循环
            if sum + i > max_sum {
                break;
            }
            // 跳过禁选数字
            if set.contains(&i) {
                continue;
            }
            sum += i;
            ans += 1;
        }
        ans
    }
}
