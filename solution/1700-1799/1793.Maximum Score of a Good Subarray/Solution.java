// clang-format off
// ============================================================================
// 1793. 好子数组的最大分数 - 方法一：单调栈
//
// 【题目描述】
// 给你一个整数数组 nums （下标从 0 开始）和一个整数 k 。
//
// 一个子数组 (i, j) 的 分数 定义为 min(nums[i], nums[i+1], ..., nums[j]) * (j - i + 1) 。一个 好 子数组的两个端点下标需要满足 i <= k <= j 。
//
// 请你返回 好 子数组的最大可能 分数 。
//
// 示例 1：
//
// 输入：nums = [1,4,3,7,4,5], k = 3
// 输出：15
// 解释：最优子数组的左右端点下标是 (1, 5) ，分数为 min(4,3,7,4,5) * (5-1+1) = 3 * 5 = 15 。
//
// 示例 2：
//
// 输入：nums = [5,5,4,5,4,1,1,1], k = 0
// 输出：20
// 解释：最优子数组的左右端点下标是 (0, 4) ，分数为 min(5,5,4,5,4) * (4-0+1) = 4 * 5 = 20 。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 2 * 10^4
//
// - 0 <= k < nums.length
//
// 【算法思路】
// 枚举每个元素 nums[i] 作为子数组的最小值，利用单调递增栈分别求出其左侧第一个更小元素位置 left[i] 与右侧第一个更小（或小于等于）元素位置 right[i]。
// 则 nums[i] 作为最小值能向左右延伸的最大开区间为 (left[i], right[i])，对应长度为 right[i] - left[i] - 1。
// 若该区间包含下标 k（即 left[i] + 1 <= k <= right[i] - 1），则用 nums[i] * (right[i] - left[i] - 1) 更新最大分数。
//
// 【图示推演】
// 以 nums = [1, 4, 3, 7, 4, 5], k = 3 为例：
//   单调栈求得 i=2 (值 3)：left[2]=0, right[2]=6 -> 控制区间 [1, 5]
//   检查 1 <= k=3 <= 5 合法 -> 分数 = 3 * (6 - 0 - 1) = 15
//   i=3 (值 7)：控制区间 [3, 3] -> 分数 7 * 1 = 7；最终最大分数为 15
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素最多入栈出栈各一次。
// 空间复杂度：O(n)，用于存储 left、right 数组及单调栈。
// ============================================================================
// clang-format on

class Solution {
    public int maximumScore(int[] nums, int k) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, -1);
        Arrays.fill(right, n);
        Deque<Integer> stk = new ArrayDeque<>();
        for (int i = 0; i < n; ++i) {
            int v = nums[i];
            // 正向单调栈确定每个元素的左边界 left[i]
            while (!stk.isEmpty() && nums[stk.peek()] >= v) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                left[i] = stk.peek();
            }
            stk.push(i);
        }
        stk.clear();
        for (int i = n - 1; i >= 0; --i) {
            int v = nums[i];
            // 反向单调栈确定每个元素的右边界 right[i]
            while (!stk.isEmpty() && nums[stk.peek()] > v) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                right[i] = stk.peek();
            }
            stk.push(i);
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            // 区间包含 k 时计算分数并更新最大值
            if (left[i] + 1 <= k && k <= right[i] - 1) {
                ans = Math.max(ans, nums[i] * (right[i] - left[i] - 1));
            }
        }
        return ans;
    }
}