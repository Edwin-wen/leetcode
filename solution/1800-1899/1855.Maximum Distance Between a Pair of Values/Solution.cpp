// clang-format off
// ============================================================================
// 1855. 下标对中的最大距离 - 方法一：二分查找
//
// 【算法思路】
// 1. 数组 nums2 是非递增的，对于固定的 nums1[i]，满足 nums2[j] >= nums1[i] 的下标 j 构成一段前缀，可通过二分查找找到最远的合法位置 j。
// 2. 在非递增数组 nums2[i..n-1] 上直接二分最后一个 >= nums1[i] 的位置（或将 nums2 反转后用 lower_bound/bisect_left 转换下标），用 j - i 更新最大距离 ans。
//
// 【图示推演】
// 以 nums1 = [55,30,5,4,2], nums2 = [100,20,10,10,5] 为例：
//   i=0 (55): nums2 中最后 >=55 的位置 j=0 -> 距离 0
//   i=1 (30): nums2[1..4] 无 >=30 -> 距离 0
//   i=2 (5):  nums2 中最后 >=5 的位置 j=4 -> 距离 4-2 = 2
//   最终最大距离为 2
//
// 【复杂度分析】
// - 时间复杂度：O(m log n)，遍历 nums1 并在 nums2 中二分查找，其中 m、n 为两数组长度。
// - 空间复杂度：O(1)（原地二分或反转）。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxDistance(vector<int>& nums1, vector<int>& nums2) {
        int ans = 0;
        // 反转 nums2 为非递减数组以便使用 lower_bound
        reverse(nums2.begin(), nums2.end());
        for (int i = 0; i < nums1.size(); ++i) {
            // 二分查找首个 >= nums1[i] 的位置并映射回原数组最远下标 j
            int j = nums2.size() - (lower_bound(nums2.begin(), nums2.end(), nums1[i]) - nums2.begin()) - 1;
            ans = max(ans, j - i);
        }
        return ans;
    }
};