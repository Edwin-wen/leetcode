// clang-format off
// ============================================================================
// 1818. 绝对差值和 - 方法一：排序 + 二分查找
//
// 【题目描述】
// 给你两个正整数数组 nums1 和 nums2 ，数组的长度都是 n 。
//
// 数组 nums1 和 nums2 的 绝对差值和 定义为所有 |nums1[i] - nums2[i]|（0 ）的 总和（下标从 0 开始）。
//
// 你可以选用 nums1 中的 任意一个 元素来替换 nums1 中的 至多 一个元素，以 最小化 绝对差值和。
//
// 在替换数组 nums1 中最多一个元素 之后 ，返回最小绝对差值和。因为答案可能很大，所以需要对 10^9 + 7 取余 后返回。
//
// |x| 定义为：
//
// - 如果 x >= 0 ，值为 x ，或者
//
// - 如果 x ，值为 -x
//
// 示例 1：
//
// 输入：nums1 = [1,7,5], nums2 = [2,3,5]
// 输出：3
// 解释：有两种可能的最优方案：
// - 将第二个元素替换为第一个元素：[1,7,5] => [1,1,5] ，或者
// - 将第二个元素替换为第三个元素：[1,7,5] => [1,5,5]
// 两种方案的绝对差值和都是 |1-2| + (|1-3| 或者 |5-3|) + |5-5| = 3
//
// 示例 2：
//
// 输入：nums1 = [2,4,6,8,10], nums2 = [2,4,6,8,10]
// 输出：0
// 解释：nums1 和 nums2 相等，所以不用替换元素。绝对差值和为 0
//
// 示例 3：
//
// 输入：nums1 = [1,10,4,4,2,7], nums2 = [9,3,5,1,7,4]
// 输出：20
// 解释：将第一个元素替换为第二个元素：[1,10,4,4,2,7] => [10,10,4,4,2,7]
// 绝对差值和为 |10-9| + |10-3| + |4-5| + |4-1| + |2-7| + |7-4| = 20
//
// 提示：
//
// - n == nums1.length
//
// - n == nums2.length
//
// - 1
//
// - 1
//
// 【算法思路】
// 先计算不替换时的绝对差值和 s（对 10^9 + 7 取模），并复制一份 nums1 排序得到有序数组 nums。
// 枚举每个位置 i，原差值为 d1 = |nums1[i] - nums2[i]|；在有序数组 nums 中二分查找大于等于 nums2[i] 的首个位置 j，
// 则 nums[j] 与 nums[j - 1] 中必有最接近 nums2[i] 的元素，记最小新差值为 d2，替换收益为 d1 - d2。
// 记录所有位置中的最大收益 mx，最终答案为 (s - mx + mod) % mod。
//
// 【图示推演】
// 示例: nums1 = [1, 7, 5], nums2 = [2, 3, 5]
//   排序 nums = [1, 5, 7], 原差值和 s = |1-2| + |7-3| + |5-5| = 5
//   i=1 (nums2[1]=3): 二分得相邻候选 1 和 5, d2 = 2, 收益 d1-d2 = 4-2 = 2
//   最大收益 mx = 2 -> 返回 5 - 2 = 3。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与 n 次二分查找均为 O(n log n)。
// 空间复杂度：O(n)，存储排序后的副本数组 nums。
// ============================================================================
// clang-format on

class Solution {
    public int minAbsoluteSumDiff(int[] nums1, int[] nums2) {
        final int mod = (int) 1e9 + 7;
        int[] nums = nums1.clone();
        Arrays.sort(nums);
        int s = 0, n = nums.length;
        for (int i = 0; i < n; ++i) {
            // 计算不替换时的原始绝对差值和
            s = (s + Math.abs(nums1[i] - nums2[i])) % mod;
        }
        int mx = 0;
        for (int i = 0; i < n; ++i) {
            int d1 = Math.abs(nums1[i] - nums2[i]);
            int d2 = 1 << 30;
            // 在有序副本中二分查找最接近 nums2[i] 的候选元素位置
            int j = search(nums, nums2[i]);
            if (j < n) {
                d2 = Math.min(d2, Math.abs(nums[j] - nums2[i]));
            }
            if (j > 0) {
                d2 = Math.min(d2, Math.abs(nums[j - 1] - nums2[i]));
            }
            // 更新单次替换能减少的最大差值收益 mx
            mx = Math.max(mx, d1 - d2);
        }
        return (s - mx + mod) % mod;
    }

    private int search(int[] nums, int x) {
        int left = 0, right = nums.length;
        while (left < right) {
            int mid = (left + right) >>> 1;
            if (nums[mid] >= x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}