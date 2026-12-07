// clang-format off
// ============================================================================
// 2334. 元素值大于变化阈值的子数组 - 方法二：单调栈
// 【题目描述】
// 给你一个整数数组 nums 和一个整数 threshold 。
//
// 找到长度为 k 的 nums 子数组，满足数组中 每个 元素都 大于 threshold / k 。
//
// 请你返回满足要求的 任意 子数组的 大小 。如果没有这样的子数组，返回 -1 。
//
// 子数组 是数组中一段连续非空的元素序列。
//
// 示例 1：
//
// 输入：nums = [1,3,4,3,1], threshold = 6
// 输出：3
// 解释：子数组 [3,4,3] 大小为 3 ，每个元素都大于 6 / 3 = 2 。
// 注意这是唯一合法的子数组。
//
// 示例 2：
//
// 输入：nums = [6,5,6,5,8], threshold = 7
// 输出：1
// 解释：子数组 [8] 大小为 1 ，且 8 > 7 / 1 = 7 。所以返回 1 。
// 注意子数组 [6,5] 大小为 2 ，每个元素都大于 7 / 2 = 3.5 。
// 类似的，子数组 [6,5,6] ，[6,5,6,5] ，[6,5,6,5,8] 都是符合条件的子数组。
// 所以返回 2, 3, 4 和 5 都可以。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i], threshold <= 10^9
//
// 【算法思路】
// 使用单调递增栈分别预处理每个位置 i 左侧第一个严格小于 nums[i] 的下标 left[i]（默认 -1）和右侧第一个严格小于 nums[i] 的下标 right[i]（默认 n）。
// 则以 nums[i] 为最小值的最长连续子数组长度为 k = right[i] - left[i] - 1。
// 遍历每个位置 i，若 nums[i] > threshold / k，则直接返回 k；若均不满足则返回 -1。
// 【图示推演】
// nums = [1, 3, 4, 3, 1], threshold = 6
// left  = [-1, 0, 1, 0, -1]
// right = [ 5, 4, 3, 4,  5]
// i=1(v=3): k = 4 - 0 - 1 = 3, 3 > 6 / 3 = 2 => 返回 3
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素入栈出栈各一次。
// 空间复杂度：O(n)，left、right 数组与单调栈各占 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    public int validSubarraySize(int[] nums, int threshold) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, -1);
        Arrays.fill(right, n);
        Deque<Integer> stk = new ArrayDeque<>();
        for (int i = 0; i < n; ++i) {
            int v = nums[i];
            // 单调栈求左侧第一个严格小于 nums[i] 的下标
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
            // 倒序单调栈求右侧第一个严格小于 nums[i] 的下标
            while (!stk.isEmpty() && nums[stk.peek()] >= v) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                right[i] = stk.peek();
            }
            stk.push(i);
        }
        for (int i = 0; i < n; ++i) {
            int v = nums[i];
            int k = right[i] - left[i] - 1;
            // 计算区间长度 k 并检验是否满足大于 threshold / k
            if (v > threshold / k) {
                return k;
            }
        }
        return -1;
    }
}