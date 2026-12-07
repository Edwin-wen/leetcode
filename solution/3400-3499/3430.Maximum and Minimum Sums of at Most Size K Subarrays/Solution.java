// clang-format off
// ============================================================================
// 3430. 最多 K 个元素的子数组的最值之和 - 方法一：单调栈（贡献计数）
//
// 【题目描述】
// 给你一个整数数组 nums 和一个 正 整数 k 。 返回 最多 有 k 个元素的所有子数组的 最大 和 最小 元素之和。
//
// 子数组 是数组中的一个连续、非空 的元素序列。
//
// 示例 1：
//
// 输入：nums = [1,2,3], k = 2
//
// 输出：20
//
// 解释：
//
// 最多 2 个元素的 nums 的子数组：
//
// | 子数组 |
// | 最小 |
// | 最大 |
// | 和 |
//
// | [1] |
// | 1 |
// | 1 |
// | 2 |
//
// | [2] |
// | 2 |
// | 2 |
// | 4 |
//
// | [3] |
// | 3 |
// | 3 |
// | 6 |
//
// | [1, 2] |
// | 1 |
// | 2 |
// | 3 |
//
// | [2, 3] |
// | 2 |
// | 3 |
// | 5 |
//
// | 总和 |
// | |
// | |
// | 20 |
//
// 输出为 20 。
//
// 示例 2：
//
// 输入：nums = [1,-3,1], k = 2
//
// 输出：-6
//
// 解释：
//
// 最多 2 个元素的 nums 的子数组：
//
// | 子数组 |
// | 最小 |
// | 最大 |
// | 和 |
//
// | [1] |
// | 1 |
// | 1 |
// | 2 |
//
// | [-3] |
// | -3 |
// | -3 |
// | -6 |
//
// | [1] |
// | 1 |
// | 1 |
// | 2 |
//
// | [1, -3] |
// | -3 |
// | 1 |
// | -2 |
//
// | [-3, 1] |
// | -3 |
// | 1 |
// | -2 |
//
// | 总和 |
// | |
// | |
// | -6 |
//
// 输出为 -6 。
//
// 提示：
//
// - 1 <= nums.length <= 80000
//
// - 1 <= k <= nums.length
//
// - -10^6 <= nums[i] <= 10^6
//
// 【算法思路】
// 枚举子数组右端点 endIdx，维护所有以 endIdx 结尾且长度不超过 k 的合法子数组的最大值之和 windowMaxSum 与最小值之和 windowMinSum。
// 用两个双端队列 maxStack、minStack 分别存三元组 (idx, val, shares)，记录元素在当前窗口内作为最值的贡献次数。
// 窗口左边界 startIdx 右移时，先扣减队首元素的 1 次贡献并在其越界时出队；再按单调性从队尾合并被新元素覆盖的旧段，同步更新 windowMaxSum / windowMinSum，最后累加两者之和。
//
// 【图示推演】
// 示例: nums = [1, 2, 3], k = 2
//   end=0(1): maxStack=[(0,1,1)] maxSum=1, minStack=[(0,1,1)] minSum=1 -> total=2
//   end=1(2): 2覆盖1的max -> maxStack=[(1,2,2)] maxSum=4; minSum=1+2=3 -> total=9
//   end=2(3): start=1滑出0，再合并2 -> maxSum=6, minSum=5 -> total=20
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素至多入队和出队各一次。
// 空间复杂度：O(k)，两个双端队列长度均不超过 k。
// ============================================================================
// clang-format on

class Solution {
    public long minMaxSubarraySum(int[] nums, int k) {
        long total = 0, windowMax = 0, windowMin = 0;
        Deque<long[]> maxStack = new ArrayDeque<>();
        Deque<long[]> minStack = new ArrayDeque<>();
        for (int end = 0; end < nums.length; ++end) {
            int start = Math.max(0, end - k + 1);
            // 窗口左端右移：扣减队首 1 次最值贡献，若队首已离开窗口则出队
            if (start > 0) {
                maxStack.peekFirst()[2]--;
                windowMax -= maxStack.peekFirst()[1];
                if (maxStack.peekFirst()[0] < start) {
                    maxStack.pollFirst();
                }
                minStack.peekFirst()[2]--;
                windowMin -= minStack.peekFirst()[1];
                if (minStack.peekFirst()[0] < start) {
                    minStack.pollFirst();
                }
            }
            long num = nums[end];
            long maxShares = 1;
            windowMax += num;
            // 维护单调递减栈，合并旧最大值贡献并更新 windowMax
            while (!maxStack.isEmpty() && maxStack.peekLast()[1] <= num) {
                long prevNum = maxStack.peekLast()[1];
                long prevShares = maxStack.pollLast()[2];
                maxShares += prevShares;
                windowMax += (num - prevNum) * prevShares;
            }
            maxStack.addLast(new long[] {end, num, maxShares});
            long minShares = 1;
            windowMin += num;
            // 维护单调递增栈，合并旧最小值贡献并更新 windowMin
            while (!minStack.isEmpty() && minStack.peekLast()[1] >= num) {
                long prevNum = minStack.peekLast()[1];
                long prevShares = minStack.pollLast()[2];
                minShares += prevShares;
                windowMin += (num - prevNum) * prevShares;
            }
            minStack.addLast(new long[] {end, num, minShares});
            // 累加当前右端点对应的所有合法子数组最值之和
            total += windowMax + windowMin;
        }
        return total;
    }
}
