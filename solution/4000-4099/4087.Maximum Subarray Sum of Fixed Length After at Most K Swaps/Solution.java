// clang-format off
// ============================================================================
// 4087. 最多交换 K 次的最大固定长度子数组的最大和 - 方法一：枚举窗口并贪心交换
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
