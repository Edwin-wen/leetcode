// clang-format off
// ============================================================================
// 3825. 按位与结果非零的最长上升子序列 - 方法一：枚举 + 最长递增子序列
//
// 【算法思路】
// 子序列所有元素的按位与结果非零，等价于存在至少一个二进制位 i，使得子序列中每个数在该位上均为 1。
// 因此枚举最高有效位以内的每一位 i（0 <= i < bit_length(max(nums))），筛选出第 i 位为 1 的所有元素保持原顺序组成数组 arr，并在 arr 上使用「贪心 + 二分查找」求最长严格递增子序列（LIS）的长度，取所有位的最大值即为答案。
//
// 【图示推演】
// 以 nums = [5, 4, 7] (二进制: 101, 100, 111) 为例：
//   i=0 (末位为1): 筛出 [5, 7]    -> LIS 长度 = 2
//   i=1 (次位为1): 筛出 [7]       -> LIS 长度 = 1
//   i=2 (高位为1): 筛出 [5, 4, 7] -> LIS 长度 = 2 ([5,7] 或 [4,7])
//   取各二进制位最大值 -> 答案 = 2。
//
// 【复杂度分析】
// - 时间复杂度：O(n log n * log M)，其中 n 为数组长度，M = max(nums)，最多枚举 O(log M) 个二进制位，每次求 LIS 耗时 O(n log n)。
// - 空间复杂度：O(n)，用于存储筛选后的子数组与 LIS 贪心数组 g。
// ============================================================================
// clang-format on

class Solution {
    public int longestSubsequence(int[] nums) {
        int ans = 0;
        int mx = 0;
        for (int x : nums) {
            mx = Math.max(mx, x);
        }
        int m = 32 - Integer.numberOfLeadingZeros(mx);
        // 枚举所有可能为 1 的二进制位 i
        for (int i = 0; i < m; i++) {
            List<Integer> arr = new ArrayList<>();
            for (int x : nums) {
                // 筛选出第 i 位为 1 的元素组成待求 LIS 的子序列
                if (((x >> i) & 1) == 1) {
                    arr.add(x);
                }
            }
            ans = Math.max(ans, lis(arr));
        }
        return ans;
    }

    private int lis(List<Integer> arr) {
        List<Integer> g = new ArrayList<>();
        for (int x : arr) {
            int l = 0, r = g.size();
            // 手写二分查找 g 中首个 >= x 的下标以维护最小结尾
            while (l < r) {
                int mid = (l + r) >>> 1;
                if (g.get(mid) >= x) {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            }
            if (l == g.size()) {
                g.add(x);
            } else {
                g.set(l, x);
            }
        }
        return g.size();
    }
}
