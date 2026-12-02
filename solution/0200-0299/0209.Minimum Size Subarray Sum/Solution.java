// clang-format off
// ============================================================================
// 209. 长度最小的子数组 - 方法一：前缀和 + 二分查找
//
// 【算法思路】
// 构建前缀和数组 s，其中 s[i] 表示 nums 前 i 个元素的和（s[0] = 0）。
// 由于 nums 所有元素均为正整数，前缀和数组 s 严格单调递增，具有二分性质。
// 枚举左端点 i（对应前缀和 s[i]），在 s 中二分查找第一个满足 s[j] >= s[i] + target 的下标 j，用 j - i 更新最短子数组长度。
//
// 【图示推演】
// 例：target = 7, nums = [2, 3, 1, 2, 4, 3]
//   前缀和 s = [0, 2, 5, 6, 8, 12, 15]
//   i=0 (s[0]=0): 找 >= 7 -> s[4]=8, 长度 4-0 = 4
//   i=2 (s[2]=5): 找 >= 12 -> s[5]=12, 长度 5-2 = 3
//   i=4 (s[4]=8): 找 >= 15 -> s[6]=15, 长度 6-4 = 2  (最小)
//   遍历完毕，返回最短长度 2
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，枚举 n 个起点，每次二分查找耗时 O(log n)。
// 空间复杂度：O(n)，需要长度为 n + 1 的前缀和数组。
// ============================================================================
// clang-format on

class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        long[] s = new long[n + 1];
        // 构造前缀和数组 s，因元素均正故 s 单调递增
        for (int i = 0; i < n; ++i) {
            s[i + 1] = s[i] + nums[i];
        }
        int ans = n + 1;
        for (int i = 0; i <= n; ++i) {
            // 对每个左端前缀和 s[i]，二分查找最小右端下标 j
            int j = search(s, s[i] + target);
            if (j <= n) {
                ans = Math.min(ans, j - i);
            }
        }
        return ans <= n ? ans : 0;
    }

    private int search(long[] nums, long x) {
        int l = 0, r = nums.length;
        while (l < r) {
            // 标准下界二分模板：寻找第一个大于等于 x 的位置
            int mid = (l + r) >> 1;
            if (nums[mid] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}