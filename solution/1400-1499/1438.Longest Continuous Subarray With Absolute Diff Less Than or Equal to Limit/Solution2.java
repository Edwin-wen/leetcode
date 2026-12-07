// clang-format off
// ============================================================================
// 1438. 绝对差不超过限制的最长连续子数组 - 方法二：二分查找 + 单调队列
// 【题目描述】
// 给你一个整数数组 nums 和一个整数 limit。
//
// 请你返回 最长非空子数组 的长度，要求该 子数组 中 任意两个元素 之间的差的 绝对值 都 小于或等于 limit。
//
// 示例 1：
//
// 输入： nums = [8,2,4,7], limit = 4
//
// 输出： 2
//
// 解释：
//
// 检查所有子数组，计算每个子数组中任意两个元素之间的最大绝对差：
//
// [8] 的最大绝对差为 |8-8| = 0 <= 4。
//
// [8,2] 的最大绝对差为 |8-2| = 6 > 4。
//
// [8,2,4] 的最大绝对差为 |8-2| = 6 > 4。
//
// [8,2,4,7] 的最大绝对差为 |8-2| = 6 > 4。
//
// [2] 的最大绝对差为 |2-2| = 0 <= 4。
//
// [2,4] 的最大绝对差为 |4-2| = 2 <= 4。
//
// [2,4,7] 的最大绝对差为 |7-2| = 5 > 4。注意，元素对 (2, 7) 并不相邻，但仍然需要进行比较。
//
// [4] 的最大绝对差为 |4-4| = 0 <= 4。
//
// [4,7] 的最大绝对差为 |7-4| = 3 <= 4。
//
// [7] 的最大绝对差为 |7-7| = 0 <= 4。
//
// 因此，最长子数组的长度为 2。
//
// 示例 2：
//
// 输入： nums = [10,1,2,4,7,2], limit = 5
//
// 输出： 4
//
// 解释：
//
// 子数组 [2,4,7,2] 满足条件，因为其中任意两个元素之间的绝对差都不超过 5，最大绝对差为 |7-2| = 5。
//
// 该子数组无法向左扩展，因为 [1,2,4,7,2] 包含元素对 (1, 7)，其绝对差为 |7-1| = 6 > 5。因此，最长子数组的长度为 4。
//
// 示例 3：
//
// 输入： nums = [4,2,2,2,4,4,2,2], limit = 0
//
// 输出： 3
//
// 解释：
//
// 由于 limit = 0，子数组中任意两个元素都必须相等，因此只有由相同元素连续组成的子数组才满足条件。
//
// 满足条件的最长子数组为 [2,2,2]，长度为 3。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^9
//
// - 0 <= limit <= 10^9
//
// 【算法思路】
// 合法子数组长度具有单调性：若存在长度为 k 的合法子数组，则必存在更短的合法子数组，因此可二分答案长度 k。
// 判定函数 check(k) 使用两个单调双端队列分别维护定长 k 滑动窗口的最大值与最小值下标，检查是否存在某窗口满足 max - min <= limit。
// 【图示推演】
// nums = [10, 1, 2, 4, 7, 2], limit = 5, 二分区间 [1, 6]
// mid = 4: 检查长 4 窗口 -> [2, 4, 7, 2] 极差 7 - 2 = 5 <= 5 -> check(4) = true, l = 4
// mid = 5: 检查长 5 窗口 -> [10,1,2,4,7](9), [1,2,4,7,2](6) 均 > 5 -> check(5) = false, r = 4
// 最终返回 l = 4
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    private int[] nums;
    private int limit;

    public int longestSubarray(int[] nums, int limit) {
        this.nums = nums;
        this.limit = limit;
        int l = 1, r = nums.length;
        while (l < r) {
            // 上取整二分枚举合法子数组长度 mid
            int mid = (l + r + 1) >> 1;
            if (check(mid)) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }

    private boolean check(int k) {
        Deque<Integer> minQ = new ArrayDeque<>();
        Deque<Integer> maxQ = new ArrayDeque<>();
        for (int i = 0; i < nums.length; ++i) {
            // 弹出超出长度为 k 窗口范围的队首元素
            if (!minQ.isEmpty() && i - minQ.peekFirst() + 1 > k) {
                minQ.pollFirst();
            }
            if (!maxQ.isEmpty() && i - maxQ.peekFirst() + 1 > k) {
                maxQ.pollFirst();
            }
            // 维护单调递增队列 minQ 与单调递减队列 maxQ
            while (!minQ.isEmpty() && nums[minQ.peekLast()] >= nums[i]) {
                minQ.pollLast();
            }
            while (!maxQ.isEmpty() && nums[maxQ.peekLast()] <= nums[i]) {
                maxQ.pollLast();
            }
            minQ.offer(i);
            maxQ.offer(i);
            // 窗口达到长度 k 且极差不超过 limit 时返回 true
            if (i >= k - 1 && nums[maxQ.peekFirst()] - nums[minQ.peekFirst()] <= limit) {
                return true;
            }
        }
        return false;
    }
}