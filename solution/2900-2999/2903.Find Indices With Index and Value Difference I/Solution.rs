// ============================================================================
// 2903. 找出满足差值条件的下标 I - 方法一：双指针 + 维护最大最小值
//
// 【题目描述】
// 给你一个下标从 0 开始、长度为 n 的整数数组 nums ，以及整数 indexDifference 和整数 valueDifference 。
//
// 你的任务是从范围 [0, n - 1] 内找出 2 个满足下述所有条件的下标 i 和 j ：
//
// - abs(i - j) >= indexDifference 且
//
// - abs(nums[i] - nums[j]) >= valueDifference
//
// 返回整数数组 answer。如果存在满足题目要求的两个下标，则 answer = [i, j] ；否则，answer = [-1, -1] 。如果存在多组可供选择的下标对，只需要返回其中任意一组即可。
//
// 注意：i 和 j 可能 相等 。
//
// 示例 1：
//
// 输入：nums = [5,1,4,1], indexDifference = 2, valueDifference = 4
// 输出：[0,3]
// 解释：在示例中，可以选择 i = 0 和 j = 3 。
// abs(0 - 3) >= 2 且 abs(nums[0] - nums[3]) >= 4 。
// 因此，[0,3] 是一个符合题目要求的答案。
// [3,0] 也是符合题目要求的答案。
//
// 示例 2：
//
// 输入：nums = [2,1], indexDifference = 0, valueDifference = 0
// 输出：[0,0]
// 解释：
// 在示例中，可以选择 i = 0 和 j = 0 。
// abs(0 - 0) >= 0 且 abs(nums[0] - nums[0]) >= 0 。
// 因此，[0,0] 是一个符合题目要求的答案。
// [0,1]、[1,0] 和 [1,1] 也是符合题目要求的答案。
//
// 示例 3：
//
// 输入：nums = [1,2,3], indexDifference = 2, valueDifference = 4
// 输出：[-1,-1]
// 解释：在示例中，可以证明无法找出 2 个满足所有条件的下标。
// 因此，返回 [-1,-1] 。
//
// 提示：
//
// - 1 <= n == nums.length <= 100
//
// - 0 <= nums[i] <= 50
//
// - 0 <= indexDifference <= 100
//
// - 0 <= valueDifference <= 50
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
