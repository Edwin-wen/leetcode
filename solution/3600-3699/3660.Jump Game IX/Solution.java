// clang-format off
// ============================================================================
// 3660. 跳跃游戏 IX - 方法一：动态规划
// 【题目描述】
// 给你一个整数数组 nums。
//
// 从任意下标 i 出发，你可以根据以下规则跳跃到另一个下标 j：
//
// - 仅当 nums[j] < nums[i] 时，才允许跳跃到下标 j，其中 j > i。
//
// - 仅当 nums[j] > nums[i] 时，才允许跳跃到下标 j，其中 j < i。
//
// 对于每个下标 i，找出从 i 出发且可以跳跃 任意 次，能够到达 nums 中的 最大值 是多少。
//
// 返回一个数组 ans，其中 ans[i] 是从下标 i 出发可以到达的最大值。
//
// 示例 1:
//
// 输入: nums = [2,1,3]
//
// 输出: [2,2,3]
//
// 解释:
//
// - 对于 i = 0：没有跳跃方案可以获得更大的值。
//
// - 对于 i = 1：跳到 j = 0，因为 nums[j] = 2 大于 nums[i]。
//
// - 对于 i = 2：由于 nums[2] = 3 是 nums 中的最大值，没有跳跃方案可以获得更大的值。
//
// 因此，ans = [2, 2, 3]。
//
// 示例 2:
//
// 输入: nums = [2,3,1]
//
// 输出: [3,3,3]
//
// 解释:
//
// - 对于 i = 0：向后跳到 j = 2，因为 nums[j] = 1 小于 nums[i] = 2，然后从 i = 2 跳到 j = 1，因为 nums[j] = 3 大于 nums[2]。
//
// - 对于 i = 1：由于 nums[1] = 3 是 nums 中的最大值，没有跳跃方案可以获得更大的值。
//
// - 对于 i = 2：跳到 j = 1，因为 nums[j] = 3 大于 nums[2] = 1。
//
// 因此，ans = [3, 3, 3]。
//
// 提示:
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^9
//
// 【算法思路】
// 向左只能跳到更大的数，因此从位置 i 向左最多能抬升到前缀最大值 preMax[i]；向右只能跳到更小的数，因此能否跨越 i 到达右侧取决于 preMax[i] 是否严格大于右侧后缀最小值 sufMin。
// 先预处理前缀最大值数组 preMax，再从右到左扫描维护 sufMin：若 preMax[i] > sufMin，说明 i 可先跳到 preMax[i] 再跳到右侧 sufMin 从而与 i + 1 连通，故 ans[i] = ans[i + 1]；否则无法跨越，ans[i] = preMax[i]。
// 【图示推演】
// 示例 nums = [2, 3, 1]：
//   preMax = [2, 3, 3]
//   倒序扫描：i=2: preMax[2]=3 <= inf -> ans[2]=3, sufMin=1
//            i=1: preMax[1]=3 > 1 -> ans[1]=ans[2]=3, sufMin=1
//            i=0: preMax[0]=2 > 1 -> ans[0]=ans[1]=3 -> 返回 [3, 3, 3]
// 【复杂度分析】
// 时间复杂度：O(n)，正反各扫描一次；空间复杂度：O(n)，用于存储前缀最大值数组。
// ============================================================================
// clang-format on

class Solution {
    public int[] maxValue(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        int[] preMax = new int[n];
        preMax[0] = nums[0];
        for (int i = 1; i < n; ++i) {
            // 预处理前缀最大值 preMax[i]，表示从 i 向左能到达的最大值
            preMax[i] = Math.max(preMax[i - 1], nums[i]);
        }
        int sufMin = 1 << 30;
        for (int i = n - 1; i >= 0; --i) {
            // 若前缀最大值大于右侧最小值，则可经由右侧连通到 ans[i+1]
            ans[i] = preMax[i] > sufMin ? ans[i + 1] : preMax[i];
            // 更新后缀最小值 sufMin 供左侧位置判断
            sufMin = Math.min(sufMin, nums[i]);
        }
        return ans;
    }
}
