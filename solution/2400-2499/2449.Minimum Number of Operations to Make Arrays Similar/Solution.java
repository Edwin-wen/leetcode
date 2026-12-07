// clang-format off
// ============================================================================
// 2449. 使数组相似的最少操作次数 - 方法一：奇偶分类 + 排序
//
// 【题目描述】
// 给你两个正整数数组 nums 和 target ，两个数组长度相等。
//
// 在一次操作中，你可以选择两个 不同 的下标 i 和 j ，其中 0 <= i, j < nums.length ，并且：
//
// - 令 nums[i] = nums[i] + 2 且
//
// - 令 nums[j] = nums[j] - 2 。
//
// 如果两个数组中每个元素出现的频率相等，我们称两个数组是 相似 的。
//
// 请你返回将 nums 变得与 target 相似的最少操作次数。测试数据保证 nums 一定能变得与 target 相似。
//
// 示例 1：
//
// 输入：nums = [8,12,6], target = [2,14,10]
// 输出：2
// 解释：可以用两步操作将 nums 变得与 target 相似：
// - 选择 i = 0 和 j = 2 ，nums = [10,12,4] 。
// - 选择 i = 1 和 j = 2 ，nums = [10,14,2] 。
// 2 次操作是最少需要的操作次数。
//
// 示例 2：
//
// 输入：nums = [1,2,5], target = [4,1,3]
// 输出：1
// 解释：一步操作可以使 nums 变得与 target 相似：
// - 选择 i = 1 和 j = 2 ，nums = [1,4,3] 。
//
// 示例 3：
//
// 输入：nums = [1,1,1,1,1], target = [1,1,1,1,1]
// 输出：0
// 解释：数组 nums 已经与 target 相似。
//
// 提示：
//
// - n == nums.length == target.length
//
// - 1 <= n <= 10^5
//
// - 1 <= nums[i], target[i] <= 10^6
//
// - nums 一定可以变得与 target 相似。
//
// 【算法思路】
// 每次操作对一个元素 +2、另一个元素 -2，不会改变任何元素的奇偶性，因此 nums 中的奇数只能变成 target 中的奇数，偶数只能变成 target 中的偶数。
// 将 nums 和 target 分别按奇偶分成两组并各自升序排序，贪心地将同奇偶组内第 i 小的元素一一配对，可使总差值绝对值之和最小。
// 由于每次操作使一个数 +2 且另一个数 -2，总共减少差值绝对值之和 4，故最终操作次数为 sum(|a_i - b_i|) / 4。
//
// 【图示推演】
// 示例：nums = [8, 12, 6], target = [2, 14, 10] (全为偶数)
// 排序配对: nums = [6, 8, 12], target = [2, 10, 14]
// 绝对差之和: |6-2| + |8-10| + |12-14| = 4 + 2 + 2 = 8
// 最少操作次数 = 8 / 4 = 2
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，主要消耗在排序，其中 n 为数组长度。
// - 空间复杂度：O(n)（原地按奇偶关键字排序的实现为 O(log n) 栈空间）。
// ============================================================================
// clang-format on

class Solution {
    public long makeSimilar(int[] nums, int[] target) {
        // 排序后按奇偶分组，确保同奇偶组内升序一一对应
        Arrays.sort(nums);
        Arrays.sort(target);
        List<Integer> a1 = new ArrayList<>();
        List<Integer> a2 = new ArrayList<>();
        List<Integer> b1 = new ArrayList<>();
        List<Integer> b2 = new ArrayList<>();
        for (int v : nums) {
            // 分离偶数与奇数元素
            if (v % 2 == 0) {
                a1.add(v);
            } else {
                a2.add(v);
            }
        }
        for (int v : target) {
            if (v % 2 == 0) {
                b1.add(v);
            } else {
                b2.add(v);
            }
        }
        long ans = 0;
        for (int i = 0; i < a1.size(); ++i) {
            ans += Math.abs(a1.get(i) - b1.get(i));
        }
        for (int i = 0; i < a2.size(); ++i) {
            ans += Math.abs(a2.get(i) - b2.get(i));
        }
        // 每次操作改变两个元素各 2，总绝对差除以 4 得答案
        return ans / 4;
    }
}