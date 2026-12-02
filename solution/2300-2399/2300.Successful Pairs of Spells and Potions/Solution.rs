// ============================================================================
// 2300. 咒语和药水的成功对数 - 方法一：排序 + 二分查找
//
// 【算法思路】
// 将药水数组 potions 升序排序后，对于每个咒语强度 v，成功配对条件 potions[j] * v >= success 具有单调性。
// 使用二分查找定位第一瓶满足 potions[j] >= ceil(success / v)（或 potions[j] * v >= success）的药水下标 i，则下标 [i, m - 1] 共 m - i 瓶药水均能与该咒语成功配对。
//
// 【图示推演】
// 以 spells = [5, 1, 3], potions = [1, 2, 3, 4, 5], success = 7 为例：
//   v = 5: 阈值 7/5 = 1.4 -> 首个 >= 1.4 的下标为 1 (值2) -> 成功数 5 - 1 = 4
//   v = 1: 阈值 7/1 = 7.0 -> 无满足元素，下标 5 -> 成功数 5 - 5 = 0
//   v = 3: 阈值 7/3 = 2.33 -> 首个 >= 2.33 的下标为 2 (值3) -> 成功数 5 - 2 = 3
//   返回 [4, 0, 3]。
//
// 【复杂度分析】
// 时间复杂度：O((m + n) log m)，排序 potions 耗时 O(m log m)，n 次二分查找耗时 O(n log m)。
// 空间复杂度：O(log m)，为排序所需的栈空间（不计返回值数组）。
// ============================================================================

impl Solution {
    pub fn successful_pairs(spells: Vec<i32>, mut potions: Vec<i32>, success: i64) -> Vec<i32> {
        potions.sort();
        let m = potions.len();
        let mut ans = Vec::with_capacity(spells.len());

        for &v in &spells {
            // 向上取整计算满足乘积 >= success 的最小药水强度 target
            let target = (success + v as i64 - 1) / v as i64;
            // 二分查找首个不小于 target 的药水下标
            let idx = potions.partition_point(|&p| (p as i64) < target);
            ans.push((m - idx) as i32);
        }

        ans
    }
}
