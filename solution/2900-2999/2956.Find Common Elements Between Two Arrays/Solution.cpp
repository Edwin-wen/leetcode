// clang-format off
// ============================================================================
// 2956. 找到两个数组中的公共元素 - 方法一：哈希表或数组
//
// 【算法思路】
// 需要分别统计 nums1 中有多少个元素的值在 nums2 中出现，以及 nums2 中有多少个元素的值在 nums1 中出现。
// 由于元素值域为 [1, 100]，可用定长布尔/整数数组（或哈希集合）分别标记 nums1 与 nums2 中出现过的值。
// 随后再分别遍历两个数组，O(1) 查询另一侧的标记表并累加计数即可。
//
// 【图示推演】
// 以 nums1 = [2, 3, 2], nums2 = [1, 2] 为例：
//   标记集合：s1 = {2, 3}, s2 = {1, 2}
//   遍历 nums1: 2 in s2 (+1), 3 not in s2, 2 in s2 (+1) -> answer1 = 2
//   遍历 nums2: 1 not in s1, 2 in s1 (+1)               -> answer2 = 1
//   返回 [2, 1]
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，各遍历两个数组两次。
// 空间复杂度：O(C) 或 O(n + m)，C = 101 为值域标记数组大小。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> findIntersectionValues(vector<int>& nums1, vector<int>& nums2) {
        int s1[101]{};
        int s2[101]{};
        for (int& x : nums1) {
            // 用定长数组 s1、s2 分别标记 nums1 和 nums2 中出现过的值
            s1[x] = 1;
        }
        for (int& x : nums2) {
            s2[x] = 1;
        }
        vector<int> ans(2);
        for (int& x : nums1) {
            // 累加 nums1 中在 s2 里出现的元素个数
            ans[0] += s2[x];
        }
        for (int& x : nums2) {
            // 累加 nums2 中在 s1 里出现的元素个数
            ans[1] += s1[x];
        }
        return ans;
    }
};