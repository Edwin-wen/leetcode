// clang-format off
// ============================================================================
// 2771. 构造最长非递减子数组 - 方法一：动态规划
// 【算法思路】
// 1. 用 f、g 分别表示以当前下标 nums1[i]、nums2[i] 结尾的最长非递减子数组长度，初始均为 1。
// 2. 转移到位置 i 时，当前两状态 ff、gg 初始为 1，分别检查能否接在前一位的 nums1[i-1] 或 nums2[i-1] 之后（>= 时可继承 + 1）。
// 3. 滚动更新 f = ff, g = gg，并维护全局最大值 ans。
// 【图示推演】
// 例: nums1 = [1, 3, 2, 1], nums2 = [2, 2, 3, 4]
// i=0: f=1(1), g=1(2), ans=1
// i=1: f=2(1->3 或 2->3), g=2(1->2 或 2->2), ans=2
// i=2: f=2(2->2), g=3(2->3 或 3->3), ans=3
// i=3: f=1, g=4(3->4), ans=4
// 【复杂度分析】
// 时间复杂度：O(n)；空间复杂度：O(1)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public int maxNonDecreasingLength(int[] nums1, int[] nums2) {
        int n = nums1.length;
        // f、g 分别记录以 nums1[i-1]、nums2[i-1] 结尾的最长非递减长度
        int f = 1, g = 1;
        int ans = 1;
        for (int i = 1; i < n; ++i) {
            int ff = 1, gg = 1;
            // 尝试将 nums1[i] 接在上一位 nums1[i-1] 或 nums2[i-1] 之后
            if (nums1[i] >= nums1[i - 1]) {
                ff = Math.max(ff, f + 1);
            }
            if (nums1[i] >= nums2[i - 1]) {
                ff = Math.max(ff, g + 1);
            }
            // 尝试将 nums2[i] 接在上一位 nums1[i-1] 或 nums2[i-1] 之后
            if (nums2[i] >= nums1[i - 1]) {
                gg = Math.max(gg, f + 1);
            }
            if (nums2[i] >= nums2[i - 1]) {
                gg = Math.max(gg, g + 1);
            }
            f = ff;
            g = gg;
            ans = Math.max(ans, Math.max(f, g));
        }
        return ans;
    }
}