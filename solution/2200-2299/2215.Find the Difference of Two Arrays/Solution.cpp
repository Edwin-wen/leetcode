// clang-format off
// ============================================================================
// 2215. 找出两数组的不同 - 方法一：哈希集合
// 【算法思路】
// 题目要求分别找出仅在 nums1 中出现和仅在 nums2 中出现的去重整数列表。先将 nums1 和 nums2 分别转换为哈希集合 s1、s2 完成去重。
// 然后分别计算集合差集 s1 - s2 与 s2 - s1：遍历 s1 将不在 s2 中的元素加入 answer[0]，遍历 s2 将不在 s1 中的元素加入 answer[1]。
// 【图示推演】
// 以 nums1 = [1, 2, 3, 3], nums2 = [1, 1, 2, 2] 为例：
// 转集合去重：s1 = {1, 2, 3}, s2 = {1, 2}
// s1 - s2 = {3} -> answer[0] = [3]
// s2 - s1 = {}  -> answer[1] = []
// 返回 [[3], []]
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n、m 分别为两数组长度，建集与求差集均为线性。
// 空间复杂度：O(n + m)，用于存储两个哈希集合。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> findDifference(vector<int>& nums1, vector<int>& nums2) {
        // 将两个数组分别转为 unordered_set 去重
        unordered_set<int> s1(nums1.begin(), nums1.end());
        unordered_set<int> s2(nums2.begin(), nums2.end());
        vector<vector<int>> ans(2);
        for (int v : s1) {
            // 筛选仅在 s1 中出现的元素加入 ans[0]
            if (!s2.contains(v)) {
                ans[0].push_back(v);
            }
        }
        for (int v : s2) {
            // 筛选仅在 s2 中出现的元素加入 ans[1]
            if (!s1.contains(v)) {
                ans[1].push_back(v);
            }
        }
        return ans;
    }
};