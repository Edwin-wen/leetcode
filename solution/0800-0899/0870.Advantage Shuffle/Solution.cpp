// clang-format off
// ============================================================================
// 870. 优势洗牌 - 方法一：贪心 + 排序（田忌赛马）
//
// 【题目描述】
// 给定两个长度相等的数组 nums1 和 nums2，nums1 相对于 nums2 的优势可以用满足 nums1[i] > nums2[i] 的索引 i 的数目来描述。
//
// 返回 nums1 的 任意 排列，使其相对于 nums2 的优势最大化。
//
// 示例 1：
//
// 输入：nums1 = [2,7,11,15], nums2 = [1,10,4,11]
// 输出：[2,11,7,15]
//
// 示例 2：
//
// 输入：nums1 = [12,24,8,32], nums2 = [13,25,32,11]
// 输出：[24,32,8,12]
//
// 提示：
//
// - 1 <= nums1.length <= 10^5
//
// - nums2.length == nums1.length
//
// - 0 <= nums1[i], nums2[i] <= 10^9
//
// 【算法思路】
// 经典「田忌赛马」贪心策略：将 nums1 升序排序，同时将 nums2 的元素连同其原始下标一起按值升序排序。
// 使用双指针 i（指向 nums2 当前剩余最小值）和 j（指向 nums2 当前剩余最大值），从小到大遍历 nums1 的每个元素 v：
// 若 v > nums2[i]，说明 v 能赢下当前最弱对手，直接将其安排到 i 对应的原下标位置并令 i++；否则 v 连最弱对手都赢不了，索性用它去消耗当前最强对手（安排到 j 对应的原下标位置并令 j--）。
//
// 【图示推演】
// 示例：nums1 = [2, 7, 11, 15], nums2 = [1, 10, 4, 11]
// 排序后 nums1 = [2, 7, 11, 15]
// 排序后 nums2(值,原下标) = [(1,0), (4,2), (10,1), (11,3)], i=0, j=3
// v=2  > 1  -> ans[0]=2,  i=1
// v=7  > 4  -> ans[2]=7,  i=2
// v=11 > 10 -> ans[1]=11, i=3
// v=15 > 11 -> ans[3]=15, i=4
// 最终返回 ans = [2, 11, 7, 15]
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，主要开销来自对 nums1 和 nums2 下标数组的排序。
// - 空间复杂度：O(n)，需要存储 nums2 的值与原下标映射数组。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> advantageCount(vector<int>& nums1, vector<int>& nums2) {
        int n = nums1.size();
        vector<pair<int, int>> t;
        for (int i = 0; i < n; ++i) t.push_back({nums2[i], i});
        // 将 nums2 按值升序排序，同时保留原始下标
        sort(t.begin(), t.end());
        sort(nums1.begin(), nums1.end());
        int i = 0, j = n - 1;
        vector<int> ans(n);
        for (int v : nums1) {
            // 若当前最小牌 v 无法击败 nums2 当前最小牌
            if (v <= t[i].first)
                // 用 v 消耗 nums2 当前最大牌（田忌赛马）
                ans[t[j--].second] = v;
            else
                // 否则用 v 击败 nums2 当前最小牌，最大化优势
                ans[t[i++].second] = v;
        }
        return ans;
    }
};