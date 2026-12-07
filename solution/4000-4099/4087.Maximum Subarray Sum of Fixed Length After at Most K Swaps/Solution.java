// clang-format off
// ============================================================================
// 4087. 最多交换 K 次的最大固定长度子数组的最大和 - 方法一：枚举窗口并贪心交换
// 【题目描述】
// 给你一个整数数组 nums 和两个整数 length 和 k。
//
// 你可以对 nums 执行 至多 k 次交换操作。
//
// 在一次交换操作中，你可以选择两个 不同 的下标 i 和 j，交换 nums[i] 和 nums[j]。
//
// 返回执行交换操作后，长度 恰好 为 length 的子数组的 最大可能元素和。
//
// 示例 1：
//
// 输入： nums = [1,-1,0,2], length = 2, k = 1
//
// 输出： 3
//
// 解释：
//
// - 交换下标 1 和 3 处的元素，得到 [1, 2, 0, -1]。
//
// - 子数组 [1, 2] 的长度为 2，元素和为 3。
//
// - 由于 1 和 2 是数组中最大的两个元素，因此不存在长度为 2 且元素和更大的子数组。
//
// 示例 2：
//
// 输入： nums = [4,3,2,4], length = 3, k = 2
//
// 输出： 11
//
// 解释：
//
// - 交换下标 2 和 3 处的元素，得到 [4, 3, 4, 2]。
//
// - 子数组 [4, 3, 4] 的长度为 3，元素和为 11。
//
// - 这是数组中最大的三个元素之和，因此不可能得到更大的答案。只需要一次交换操作。
//
// 示例 3：
//
// 输入： nums = [-1,-2], length = 2, k = 0
//
// 输出： -3
//
// 解释：
//
// 不允许执行交换操作。唯一一个长度为 2 的子数组是 [-1, -2]，其元素和为 -3。
//
// 提示：
//
// - 1 <= nums.length <= 300
//
// - -10^9 <= nums[i] <= 10^9
//
// - 1 <= length <= nums.length
//
// - 0 <= k <= nums.length
//
// 【算法思路】
// 枚举所有长度为 length 的固定窗口：窗内互换或窗外互换均不改变窗口和，只有窗内与窗外元素对换才有效，最多交换 min(k, length, n - length) 次。
// 将窗内元素升序排列、窗外元素降序排列，依次将窗外最大值与窗内最小值配对交换；由于单次收益单调不增，收益 <= 0 时提前停止，取所有窗口的最大和。
// 【图示推演】
// 以 nums = [1, -1, 0, 2], length = 2, k = 1 为例：
// 窗口 [1, -1]: 窗内升序 [-1, 1], 窗外降序 [2, 0]
// 第 1 次交换: gain = 2 - (-1) = 3 > 0 -> total = 0 + 3 = 3
// 其余窗口最大和均不超过 3 -> 最终答案 ans = 3
// 【复杂度分析】
// 时间复杂度：O(n^2 log n)，共 O(n) 个窗口，每个窗口排序耗时 O(n log n)。
// 空间复杂度：O(n)，用于存放当前窗内和窗外的元素拷贝。
// ============================================================================
// clang-format on

class Solution {
    public long maxSum(int[] nums, int length, int k) {
        int n = nums.length;
        // 有效跨窗交换次数受限于 k、窗内和窗外元素个数
        int maxSwaps = Math.min(k, Math.min(length, n - length));
        long ans = Long.MIN_VALUE;
        for (int i = 0; i <= n - length; ++i) {
            int[] internal = Arrays.copyOfRange(nums, i, i + length);
            int[] external = new int[n - length];
            System.arraycopy(nums, 0, external, 0, i);
            System.arraycopy(nums, i + length, external, i, n - length - i);
            // 对窗内和窗外数组分别排序
            Arrays.sort(internal);
            Arrays.sort(external);
            long total = 0;
            for (int v : internal) {
                total += v;
            }
            for (int j = 0; j < maxSwaps; ++j) {
                // 从窗外最大值与窗内最小值开始配对，收益非正时提前结束
                long gain = (long) external[external.length - 1 - j] - internal[j];
                if (gain <= 0) {
                    break;
                }
                total += gain;
            }
            ans = Math.max(ans, total);
        }
        return ans;
    }
}
