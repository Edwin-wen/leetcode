// clang-format off
// ============================================================================
// 1099. 小于 K 的两数之和 - 方法一：排序 + 二分查找
//
// 【算法思路】
// 要求找出满足 nums[i] + nums[j] < k（i != j）的最大两数之和。先将数组升序排序，顺序不影响两数之和的取值。
// 枚举左端元素 nums[i]，在右侧区间 [i + 1, n) 中二分查找第一个 >= k - nums[i] 的位置，其前一个下标 j 对应的 nums[j] 即为与 nums[i] 配对的最大合法元素，若 j > i 则更新答案。
//
// 【图示推演】
// nums = [34,23,1,24,75,33,54,8], k = 60
// 排序后：[1, 8, 23, 24, 33, 34, 54, 75]
//   i=2 (23): 查找 < 37 的最大元素 -> 34 (23+34=57)
//   i=3 (24): 查找 < 36 的最大元素 -> 34 (24+34=58)
//   i=4 (33): 查找 < 27 的最大元素 -> 无位于右侧的合法元素
// 最大合法和为 58
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(log n)（排序栈空间），其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public int twoSumLessThanK(int[] nums, int k) {
        // 升序排序后枚举左端元素
        Arrays.sort(nums);
        int ans = -1;
        int n = nums.length;
        for (int i = 0; i < n; ++i) {
            // 在 [i + 1, n) 上二分查找第一个 >= k - nums[i] 的位置，其前一位即目标 j
            int j = search(nums, k - nums[i], i + 1, n) - 1;
            if (i < j) {
                ans = Math.max(ans, nums[i] + nums[j]);
            }
        }
        return ans;
    }

    private int search(int[] nums, int x, int l, int r) {
        // 标准下界二分查找模板，返回区间内首个 >= x 的下标
        while (l < r) {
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