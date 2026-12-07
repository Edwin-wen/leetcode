// ============================================================================
// 2905. 找出满足差值条件的下标 II - 方法一：双指针 + 维护最大最小值
//
// 【算法思路】
// 题意与 2903 题完全相同，但数组长度扩大至 n <= 10^5，必须使用 O(n) 线性算法。
// 枚举右端点 i（从 indexDifference 开始），合法左端点集合为单调扩张的前缀 [0, i - indexDifference]。
// 用 mi、mx 动态维护该前缀的最小值和最大值下标，只需检查 nums[i] 与 nums[mi]、nums[mx] 的差是否达到 valueDifference 即可。
//
// 【图示推演】
// 示例：nums = [5, 1, 4, 1], indexDifference = 2, valueDifference = 4
// i=2, j=0: mi=0(5), mx=0(5) -> 差值均为 1 < 4
// i=3, j=1: nums[1]=1 < 5 => mi=1(1), mx=0(5)
//   nums[mx] - nums[3] = 5 - 1 = 4 >= 4 => 返回 [0, 3]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，单次线性扫描数组。
// - 空间复杂度：O(1)，仅维护常数个下标变量。
// ============================================================================

impl Solution {
    pub fn find_indices(nums: Vec<i32>, index_difference: i32, value_difference: i32) -> Vec<i32> {
        let index_difference = index_difference as usize;
        let mut mi = 0;
        let mut mx = 0;

        for i in index_difference..nums.len() {
            // j 为新加入合法前缀的下标，更新 mi 和 mx
            let j = i - index_difference;

            if nums[j] < nums[mi] {
                mi = j;
            }

            if nums[j] > nums[mx] {
                mx = j;
            }

            // 检查当前元素与前缀最小值的差是否达标
            if nums[i] - nums[mi] >= value_difference {
                return vec![mi as i32, i as i32];
            }

            // 检查前缀最大值与当前元素的差是否达标
            if nums[mx] - nums[i] >= value_difference {
                return vec![mx as i32, i as i32];
            }
        }

        vec![-1, -1]
    }
}
