// ============================================================================
// 2845. 统计趣味子数组的数目 - 方法一：哈希表 + 前缀和
//
// 【题目描述】
// 给你一个下标从 0 开始的整数数组 nums ，以及整数 modulo 和整数 k 。
//
// 请你找出并统计数组中 趣味子数组 的数目。
//
// 如果 子数组 nums[l..r] 满足下述条件，则称其为 趣味子数组 ：
//
// - 在范围 [l, r] 内，设 cnt 为满足 nums[i] % modulo == k 的索引 i 的数量。并且 cnt % modulo == k 。
//
// 以整数形式表示并返回趣味子数组的数目。
//
// 注意：子数组是数组中的一个连续非空的元素序列。
//
// 示例 1：
//
// 输入：nums = [3,2,4], modulo = 2, k = 1
// 输出：3
// 解释：在这个示例中，趣味子数组分别是：
// 子数组 nums[0..0] ，也就是 [3] 。
// - 在范围 [0, 0] 内，只存在 1 个下标 i = 0 满足 nums[i] % modulo == k 。
// - 因此 cnt = 1 ，且 cnt % modulo == k 。
// 子数组 nums[0..1] ，也就是 [3,2] 。
// - 在范围 [0, 1] 内，只存在 1 个下标 i = 0 满足 nums[i] % modulo == k 。
// - 因此 cnt = 1 ，且 cnt % modulo == k 。
// 子数组 nums[0..2] ，也就是 [3,2,4] 。
// - 在范围 [0, 2] 内，只存在 1 个下标 i = 0 满足 nums[i] % modulo == k 。
// - 因此 cnt = 1 ，且 cnt % modulo == k 。
// 可以证明不存在其他趣味子数组。因此，答案为 3 。
//
// 示例 2：
//
// 输入：nums = [3,1,9,6], modulo = 3, k = 0
// 输出：2
// 解释：在这个示例中，趣味子数组分别是：
// 子数组 nums[0..3] ，也就是 [3,1,9,6] 。
// - 在范围 [0, 3] 内，只存在 3 个下标 i = 0, 2, 3 满足 nums[i] % modulo == k 。
// - 因此 cnt = 3 ，且 cnt % modulo == k 。
// 子数组 nums[1..1] ，也就是 [1] 。
// - 在范围 [1, 1] 内，不存在下标满足 nums[i] % modulo == k 。
// - 因此 cnt = 0 ，且 cnt % modulo == k 。
// 可以证明不存在其他趣味子数组，因此答案为 2 。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^9
//
// - 1 <= modulo <= 10^9
//
// - 0 <= k < modulo
//
// 【算法思路】
// 将原数组映射为 0-1 数组 arr：若 nums[i] % modulo == k 则 arr[i] = 1，否则为 0。
// 子数组 [l, r] 是趣味子数组等价于前缀和满足 (s[r] - s[l-1]) % modulo == k，即 s[l-1] % modulo == (s[r] - k + modulo) % modulo。
// 用哈希表 cnt 统计前缀和模 modulo 的出现次数（初始 cnt[0] = 1），遍历时累加匹配的前缀个数并更新 cnt[s % modulo]。
//
// 【图示推演】
// 以 nums = [3, 2, 4], modulo = 2, k = 1 为例：
//   arr = [1, 0, 0]，初始 cnt = {0: 1}, s = 0
//   x=1: s=1, 查 (1-1)%2=0 -> ans+=1, cnt={0:1, 1:1}
//   x=0: s=1, 查 (1-1)%2=0 -> ans+=1, cnt={0:1, 1:2}
//   x=0: s=1, 查 (1-1)%2=0 -> ans+=1, cnt={0:1, 1:3} => 返回 3
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历数组。
// 空间复杂度：O(n)，哈希表与辅助数组占用 O(n) 空间。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn count_interesting_subarrays(nums: Vec<i32>, modulo: i32, k: i32) -> i64 {
        let mut arr: Vec<i32> = nums
            .iter()
            // 将满足 x % modulo == k 的位置标记为 1
            .map(|&x| if x % modulo == k { 1 } else { 0 })
            .collect();
        let mut cnt: HashMap<i32, i64> = HashMap::new();
        cnt.insert(0, 1);

        let mut ans: i64 = 0;
        let mut s: i32 = 0;

        for x in arr {
            s += x;
            // 使用 rem_euclid 计算非负同余目标键
            let key = (s - k).rem_euclid(modulo);
            // 累加匹配的历史前缀个数
            ans += *cnt.get(&key).unwrap_or(&0);
            *cnt.entry(s % modulo).or_insert(0) += 1;
        }

        ans
    }
}
