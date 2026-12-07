// clang-format off
// ============================================================================
// 1671. 得到山形数组的最少删除次数 - 方法一：动态规划
//
// 【题目描述】
// 我们定义 arr 是 山形数组 当且仅当它满足：
//
// - arr.length >= 3
//
// - 存在某个下标 i （从 0 开始） 满足 0 < i < arr.length - 1 且：
//
// - arr[0] < arr[1] < ... < arr[i - 1] < arr[i]
//
// - arr[i] > arr[i + 1] > ... > arr[arr.length - 1]
//
// 给你整数数组 nums ，请你返回将 nums 变成 山形状数组 的 最少 删除次数。
//
// 示例 1：
//
// 输入：nums = [1,3,1]
// 输出：0
// 解释：数组本身就是山形数组，所以我们不需要删除任何元素。
//
// 示例 2：
//
// 输入：nums = [2,1,1,5,6,2,3,1]
// 输出：3
// 解释：一种方法是将下标为 0，1 和 5 的元素删除，剩余元素为 [1,5,6,3,1] ，是山形数组。
//
// 提示：
//
// - 3 <= nums.length <= 1000
//
// - 1 <= nums[i] <= 10^9
//
// - 题目保证 nums 删除一些元素后一定能得到山形数组。
//
// 【算法思路】
// 使删除次数最少等价于保留最长的山形子序列。
// 定义 left[i] 为以 nums[i] 结尾的最长严格上升子序列（LIS）长度，
// right[i] 为以 nums[i] 开头的最长严格下降子序列（LDS）长度。
// 枚举每个满足 left[i] > 1 且 right[i] > 1 的峰顶 i，最长山形长度为 max(left[i] + right[i] - 1)，答案为 n 减去该最大值。
//
// 【图示推演】
// 示例：nums = [2, 1, 1, 5, 6, 2, 3, 1]
//   left  = [1, 1, 1, 2, 3, 2, 3, 1]
//   right = [2, 1, 1, 3, 3, 2, 2, 1]
//   峰顶 i=4(值 6): left[4]=3, right[4]=3 -> 山形长 3+3-1 = 5（[1,5,6,3,1]）
//   最少删除次数 = 8 - 5 = 3
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，分别计算 left 和 right 的 DP 数组。
// 空间复杂度：O(n)，left 和 right 数组占用空间。
// ============================================================================
// clang-format on

class Solution {
    public int minimumMountainRemovals(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, 1);
        Arrays.fill(right, 1);
        for (int i = 1; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                if (nums[i] > nums[j]) {
                    // DP 求以 nums[i] 结尾的最长严格上升子序列长度
                    left[i] = Math.max(left[i], left[j] + 1);
                }
            }
        }
        for (int i = n - 2; i >= 0; --i) {
            for (int j = i + 1; j < n; ++j) {
                if (nums[i] > nums[j]) {
                    // DP 求以 nums[i] 开头的最长严格下降子序列长度
                    right[i] = Math.max(right[i], right[j] + 1);
                }
            }
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            // 合法峰顶需同时满足 left[i] > 1 且 right[i] > 1
            if (left[i] > 1 && right[i] > 1) {
                ans = Math.max(ans, left[i] + right[i] - 1);
            }
        }
        return n - ans;
    }
}