// clang-format off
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
// clang-format on

class Solution {
    public int[] findIndices(int[] nums, int indexDifference, int valueDifference) {
        int mi = 0;
        int mx = 0;
        for (int i = indexDifference; i < nums.length; ++i) {
            // j 为新进入合法前缀的下标，用来更新前缀最值下标
            int j = i - indexDifference;
            if (nums[j] < nums[mi]) {
                mi = j;
            }
            if (nums[j] > nums[mx]) {
                mx = j;
            }
            // 检查当前值与前缀最小值的差是否满足条件
            if (nums[i] - nums[mi] >= valueDifference) {
                return new int[] {mi, i};
            }
            // 检查前缀最大值与当前值的差是否满足条件
            if (nums[mx] - nums[i] >= valueDifference) {
                return new int[] {mx, i};
            }
        }
        return new int[] {-1, -1};
    }
}