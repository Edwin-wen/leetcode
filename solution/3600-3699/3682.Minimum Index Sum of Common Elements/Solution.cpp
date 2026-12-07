// clang-format off
// ============================================================================
// 3682. 公共元素的最小索引和 - 方法一：哈希表
//
// 【算法思路】
// 1. 要使公共元素的索引和 i + j 最小，对于 nums2 中的每个值，只需记录它第一次出现的最小下标 j。
// 2. 使用哈希表 d 存储 nums2 中每个元素首次出现的下标；再遍历 nums1，若元素存在于 d 中，则用 i + d[nums1[i]] 更新最小索引和 ans。
// 3. 遍历结束后，若 ans 未被更新则返回 -1，否则返回 ans。
//
// 【图示推演】
// 示例: nums1 = [3, 2, 1], nums2 = [1, 3, 1]
//   扫描 nums2 记录首次下标: d = {1: 0, 3: 1}
//   扫描 nums1:
//     i=0, val=3 -> 在 d 中, i + d[3] = 0 + 1 = 1 -> ans = 1
//     i=1, val=2 -> 不在 d 中
//     i=2, val=1 -> 在 d 中, i + d[1] = 2 + 0 = 2 -> ans = min(1, 2) = 1
//   返回 1
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组长度，分别遍历两个数组一次。
// 空间复杂度：O(n)，哈希表最多存储 n 个元素。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumSum(vector<int>& nums1, vector<int>& nums2) {
        int n = nums1.size();
        const int inf = INT_MAX;
        // 哈希表记录 nums2 中每个元素首次出现的下标
        unordered_map<int, int> d;
        for (int i = 0; i < n; i++) {
            // 仅在元素首次出现时记录，保证 nums2 一侧下标最小
            if (!d.contains(nums2[i])) {
                d[nums2[i]] = i;
            }
        }
        int ans = inf;
        for (int i = 0; i < n; i++) {
            // 若 nums1[i] 是公共元素，更新最小索引和
            if (d.contains(nums1[i])) {
                ans = min(ans, i + d[nums1[i]]);
            }
        }
        // 若无公共元素则返回 -1
        return ans == inf ? -1 : ans;
    }
};
