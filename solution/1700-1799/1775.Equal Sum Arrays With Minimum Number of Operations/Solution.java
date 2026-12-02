// clang-format off
// ============================================================================
// 1775. 通过最少操作次数使数组的和相等 - 方法一：贪心 + 排序
//
// 【算法思路】
// 不妨设 nums1 的和 s1 小于 nums2 的和 s2，差值 d = s2 - s1（若 s1 > s2 则交换两数组）。
// 为尽快消除差值 d，每次操作应尽可能多地缩小差距：nums1 中的元素 v 最多增至 6（贡献 6 - v），nums2 中的元素 v 最多减至 1（贡献 v - 1）。
// 收集所有元素的最大可贡献变化量并降序排序，依次贪心扣除直到 d <= 0；若全部用尽仍 d > 0 则无解返回 -1。
//
// 【图示推演】
// 以 nums1 = [1,2,3,4,5,6] (s1=21), nums2 = [1,1,2,2,2,2] (s2=10) 为例：
//   交换使 s1 < s2：d = 21 - 10 = 11
//   可缩小差距集合降序：[5, 5, 5, 4, 4, 4, 4, 3, 2, 1, 0, 0]
//   第 1 步 -5 -> d=6；第 2 步 -5 -> d=1；第 3 步 -5 -> d=-4 <= 0
//   最少操作次数为 3
//
// 【复杂度分析】
// 时间复杂度：O((m + n) log(m + n))，排序变化量数组决定主导复杂度。
// 空间复杂度：O(m + n)，用于存储所有元素的最大变化量。
// ============================================================================
// clang-format on

class Solution {
    public int minOperations(int[] nums1, int[] nums2) {
        int s1 = Arrays.stream(nums1).sum();
        int s2 = Arrays.stream(nums2).sum();
        if (s1 == s2) {
            return 0;
        }
        // 保证 s1 < s2，若相反则交换调用
        if (s1 > s2) {
            return minOperations(nums2, nums1);
        }
        int d = s2 - s1;
        int[] arr = new int[nums1.length + nums2.length];
        int k = 0;
        for (int v : nums1) {
            arr[k++] = 6 - v;
        }
        for (int v : nums2) {
            arr[k++] = v - 1;
        }
        // 对所有元素的最大变化量排序后从大到小遍历
        Arrays.sort(arr);
        for (int i = 1, j = arr.length - 1; j >= 0; ++i, --j) {
            // 贪心扣除最大变化量直至 d <= 0
            d -= arr[j];
            if (d <= 0) {
                return i;
            }
        }
        return -1;
    }
}