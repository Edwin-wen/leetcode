// clang-format off
// ============================================================================
// 2832. 每个元素为最大值的最大范围 - 方法一：单调栈
//
// 【题目描述】
// 现给定一个由 不同 整数构成的 0 索引数组 nums 。
//
// 我们用以下方式定义与 nums 长度相同的 0 索引数组 ans ：
//
// - ans[i] 是子数组 nums[l..r] 的 最大 长度，该子数组中的最大元素等于 nums[i] 。
//
// 返回数组 ans 。
//
// 注意，子数组 是数组的连续部分。
//
// 示例 1：
//
// 输入：nums = [1,5,4,3,6]
// 输出：[1,4,2,1,5]
// 解释：对于 nums[0]，最长的子数组，其中最大值为 1，是 nums[0..0]，所以 ans[0] = 1。
// 对于 nums[1]，最长的子数组，是 nums[0..3]，其中最大值为 5，所以 ans[1] = 4。
// 对于 nums[2]，最长的子数组，是 nums[2..3]，其中最大值为 4，所以 ans[2] = 2。
// 对于 nums[3]，最长的子数组，是 nums[3..3]，其中最大值为 3，所以 ans[3] = 1。
// 对于 nums[4]，最长的子数组，是 nums[0..4]，其中最大值为 6，所以 ans[4] = 5。
//
// 示例 2：
//
// 输入：nums = [1,2,3,4,5]
// 输出：[1,2,3,4,5]
// 解释：对于 nums[i]，最长的子数组，是 nums[0..i]，其中最大值与 nums[i] 相等，所以 ans[i] = i + 1。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^5
//
// - 所有 nums 中的元素都是不重复的。
//
// 【算法思路】
// 元素 nums[i] 作为子数组最大值的最长范围，取决于其左右两侧第一个严格大于它的元素位置。
// 用单调递减栈从左到右扫描，求出每个元素左侧第一个更大元素的下标 left[i]（不存在则为 -1）；
// 再从右到左扫描，求出右侧第一个更大元素的下标 right[i]（不存在则为 n）。
// 最终 nums[i] 对应的最大范围长度为 right[i] - left[i] - 1。
//
// 【图示推演】
// 以 nums = [1, 5, 4, 3, 6] 为例：
//   left  = [-1, -1, 1, 2, -1]（左侧首个更大元素下标）
//   right = [ 1,  4, 4, 4,  5]（右侧首个更大元素下标）
//   ans[i] = right[i] - left[i] - 1 => [1, 4, 2, 1, 5]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素最多入栈、出栈各两次。
// 空间复杂度：O(n)，用于存储 left、right 数组及单调栈。
// ============================================================================
// clang-format on

class Solution {
    public int[] maximumLengthOfRanges(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, -1);
        Arrays.fill(right, n);
        Deque<Integer> stk = new ArrayDeque<>();
        for (int i = 0; i < n; ++i) {
            // 维护单调递减栈，弹出不大于 nums[i] 的元素
            while (!stk.isEmpty() && nums[stk.peek()] <= nums[i]) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                // 栈顶即为左侧第一个严格大于 nums[i] 的下标
                left[i] = stk.peek();
            }
            stk.push(i);
        }
        stk.clear();
        for (int i = n - 1; i >= 0; --i) {
            // 反向扫描求右侧第一个严格大于 nums[i] 的下标
            while (!stk.isEmpty() && nums[stk.peek()] <= nums[i]) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                right[i] = stk.peek();
            }
            stk.push(i);
        }
        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            // 计算开区间 (left[i], right[i]) 的长度
            ans[i] = right[i] - left[i] - 1;
        }
        return ans;
    }
}