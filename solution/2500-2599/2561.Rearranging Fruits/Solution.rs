// ============================================================================
// 2561. 重排水果 - 方法一：贪心 + 构造
//
// 【算法思路】
// 统计两个果篮中每种水果的频次差 cnt[x] = count1[x] - count2[x]。
// 若存在某种水果的频次差为奇数，则无论如何交换都无法使两篮相等，直接返回 -1；
// 否则每种水果需移出 |cnt[x]| / 2 个参与交换，将所有待交换的水果统一收集到数组 nums 并升序排序。
// 贪心配对时，最小的一半元素应与最大的一半元素配对，直接交换的代价为较小元素 nums[i]；
// 此外还可借助全局最小水果 mi 作为跳板交换两次，代价为 2 * mi，故每对取 min(nums[i], 2 * mi) 累加。
//
// 【图示推演】
// 以 basket1 = [4, 2, 2, 2], basket2 = [1, 4, 1, 2] 为例：
//   频次差 cnt：{4: 0, 2: +2, 1: -2}，全为偶数，全局最小值 mi = 1
//   待交换列表 nums = [1, 2]（各取 |v|/2 = 1 个），排序后长度 m = 2
//   只需处理前 m/2 = 1 个：min(nums[0]=1, 2*mi=2) = 1，返回 1。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为果篮长度，排序待交换数组耗时 O(n log n)。
// 空间复杂度：O(n)，哈希表与待交换数组占用 O(n) 空间。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn min_cost(basket1: Vec<i32>, basket2: Vec<i32>) -> i64 {
        let n = basket1.len();
        let mut cnt: HashMap<i32, i32> = HashMap::new();

        for i in 0..n {
            // 用频次差抵消两篮中已相同的元素
            *cnt.entry(basket1[i]).or_insert(0) += 1;
            *cnt.entry(basket2[i]).or_insert(0) -= 1;
        }

        let mut mi = i32::MAX;
        let mut nums = Vec::new();

        for (x, v) in cnt {
            // 存在奇数频次差则无法使两篮相等，返回 -1
            if v % 2 != 0 {
                return -1;
            }
            for _ in 0..(v.abs() / 2) {
                nums.push(x);
            }
            mi = mi.min(x);
        }

        nums.sort();

        let m = nums.len();
        let mut ans = 0;

        for i in 0..(m / 2) {
            // 贪心选择直接交换或借全局最小元素 mi 两次交换的最小成本
            ans += nums[i].min(mi * 2) as i64;
        }

        ans
    }
}
