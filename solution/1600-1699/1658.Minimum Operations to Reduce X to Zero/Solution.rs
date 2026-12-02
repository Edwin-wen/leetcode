// ============================================================================
// 1658. 将 x 减到 0 的最小操作数 - 方法一：哈希表 + 前缀和
//
// 【算法思路】
// 从数组两端移除最少元素使其和为 x，等价于在数组中间保留和为 s = sum(nums) - x 的最长连续子数组。
// 遍历数组维护前缀和 t，用哈希表 vis 记录每个前缀和首次出现的下标（初始化 vis[0] = -1）。
// 若 t - s 已在 vis 中，则区间 [vis[t - s] + 1, i] 的和为 s，更新最长长度 mx；最终答案为 n - mx（若不存在返回 -1）。
//
// 【图示推演】
// 示例：nums = [1, 1, 4, 2, 3], x = 5 -> sum = 11, 目标子数组和 s = 6
//   i=0: t=1, vis={0:-1, 1:0}
//   i=1: t=2, vis={..., 2:1}
//   i=2: t=6, t-s=0 在 vis[-1] -> mx = 2 - (-1) = 3（子数组 [1,1,4]）
//   最终 mx = 3 -> 最少移除次数 n - mx = 5 - 3 = 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历数组。
// 空间复杂度：O(n)，哈希表存储前缀和下标。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn min_operations(nums: Vec<i32>, x: i32) -> i32 {
        // 计算中间保留子数组的目标和 s = sum(nums) - x
        let s = nums.iter().sum::<i32>() - x;
        let mut vis: HashMap<i32, i32> = HashMap::new();
        vis.insert(0, -1);
        let mut mx = -1;
        let mut t = 0;
        for (i, v) in nums.iter().enumerate() {
            t += v;
            // 仅记录前缀和首次出现的下标以最大化子数组长度
            if !vis.contains_key(&t) {
                vis.insert(t, i as i32);
            }
            // 若 t - s 存在，更新最长子数组长度 mx
            if let Some(&j) = vis.get(&(t - s)) {
                mx = mx.max((i as i32) - j);
            }
        }
        if mx == -1 {
            -1
        } else {
            (nums.len() as i32) - mx
        }
    }
}
