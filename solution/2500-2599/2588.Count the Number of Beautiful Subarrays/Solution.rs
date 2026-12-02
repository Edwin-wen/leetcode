// ============================================================================
// 2588. 统计美丽子数组数目 - 方法一：前缀异或 + 哈希表
//
// 【算法思路】
// 1. 每次操作同时消除两个数在同一二进制位上的 1，因此子数组能变为全 0 当且仅当其所有元素的按位异或和为 0。
// 2. 子数组 nums[l..r] 异或和为 0 等价于前缀异或 pre[r] == pre[l-1]；用哈希表 cnt 统计各前缀异或值的出现次数，初始 cnt[0] = 1 以覆盖从下标 0 开始的子数组。
// 3. 遍历数组更新当前前缀异或 mask，先将 cnt[mask] 累加到答案中，再令 cnt[mask] 加一。
//
// 【图示推演】
// 示例: nums = [4, 3, 1, 2, 4]
// 初始 cnt = {0: 1}, mask = 0, ans = 0
// x=4: mask=4, ans+=0, cnt[4]=1 | x=3: mask=7, ans+=0, cnt[7]=1
// x=1: mask=6, ans+=0, cnt[6]=1 | x=2: mask=4, ans+=cnt[4]=1, cnt[4]=2
// x=4: mask=0, ans+=cnt[0]=1, cnt[0]=2 -> 最终 ans = 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn beautiful_subarrays(nums: Vec<i32>) -> i64 {
        let mut cnt = HashMap::new();
        // 初始化前缀异或 0 出现 1 次
        cnt.insert(0, 1);
        let mut ans = 0;
        let mut mask = 0;
        for &x in nums.iter() {
            // 更新当前前缀异或值
            mask ^= x;
            // 累加此前出现相同前缀异或的次数
            ans += *cnt.get(&mask).unwrap_or(&0);
            *cnt.entry(mask).or_insert(0) += 1;
        }
        ans
    }
}
