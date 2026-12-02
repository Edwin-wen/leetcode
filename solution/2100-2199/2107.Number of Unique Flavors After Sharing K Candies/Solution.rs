// ============================================================================
// 2107. 分享 K 个糖果后独特口味的数量 - 方法一：滑动窗口 + 哈希表
//
// 【算法思路】
// 1. 分享给妹妹的是连续 k 颗糖果（固定长度为 k 的滑动窗口），自己保留的是窗口之外的全部糖果。
// 2. 用哈希表 cnt 统计窗口之外每种口味的剩余数量，初始窗口为 [0, k-1]，故先将 candies[k..n-1] 放入 cnt，初始答案 ans = cnt.size()。
// 3. 窗口右移一格（i 从 k 到 n-1）：原窗口左端 candies[i - k] 回到自己手中（频次 +1），新进入窗口的 candies[i] 分给妹妹（频次 -1，归零则删除键），每次更新 ans = max(ans, cnt.size())。
//
// 【图示推演】
// candies = [1, 2, 2, 3, 4, 3], k = 3
//   初始窗口 [1,2,2], 保留 [3,4,3] -> cnt={3:2, 4:1}, ans=2
//   i=3: 窗口 [2,2,3], +1 -3 -> cnt={3:1, 4:1, 1:1}, size=3 -> ans=3
//   i=4: 窗口 [2,3,4], +2 -4 -> cnt={3:1, 1:1, 2:1}, size=3 -> ans=3
//   i=5: 窗口 [3,4,3], +2 -3 -> cnt={1:1, 2:2}, size=2 -> 返回 3
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素进出哈希表各常数次。
// 空间复杂度：O(n)，哈希表最多存储 n 种不同口味。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn share_candies(candies: Vec<i32>, k: i32) -> i32 {
        let mut cnt = HashMap::new();
        let n = candies.len();

        for i in k as usize..n {
            // 统计初始窗口外（索引 k..n）的糖果口味频次
            *cnt.entry(candies[i]).or_insert(0) += 1;
        }

        let mut ans = cnt.len() as i32;

        for i in k as usize..n {
            // 窗口右移：左端糖果归还自己，右端糖果分出
            *cnt.entry(candies[i - (k as usize)]).or_insert(0) += 1;
            if let Some(x) = cnt.get_mut(&candies[i]) {
                *x -= 1;
                if *x == 0 {
                    // 频次归零时删除键，保证 cnt.len() 为独特口味数
                    cnt.remove(&candies[i]);
                }
            }

            ans = ans.max(cnt.len() as i32);
        }

        ans
    }
}
