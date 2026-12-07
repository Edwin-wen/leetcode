// ============================================================================
// 2903. 找出满足差值条件的下标 I - 方法一：双指针 + 维护最大最小值
//
// 【算法思路】
// 对于右端点 i（i >= indexDifference），所有满足下标差条件的左端点构成前缀区间 [0, i - indexDifference]。
// 要最大化 |nums[i] - nums[j]|，只需将该前缀中的最小值下标 mi 和最大值下标 mx 与 nums[i] 比较即可。
// 右移 i 时，先用新进入前缀的 j = i - indexDifference 更新 mi 和 mx，再检查 nums[i] - nums[mi] 或 nums[mx] - nums[i] 是否达到 valueDifference。
//
// 【图示推演】
// 示例：nums = [5, 1, 4, 1], indexDifference = 2, valueDifference = 4
// i=2, j=0: mi=0(5), mx=0(5) -> |4-5|=1 < 4
// i=3, j=1: nums[1]=1 < 5 => mi=1(1), mx=0(5)
//   检查 nums[mx]-nums[3] = 5-1 = 4 >= 4 => 返回 [0, 3]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，单次遍历数组。
// - 空间复杂度：O(1)，仅维护两个极值下标。
// ============================================================================

impl Solution {
    pub fn find_indices(nums: Vec<i32>, index_difference: i32, value_difference: i32) -> Vec<i32> {
        let index_difference = index_difference as usize;
        let mut mi = 0;
        let mut mx = 0;

        for i in index_difference..nums.len() {
            // j 为新进入合法前缀的下标，更新 mi 和 mx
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
