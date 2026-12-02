// clang-format off
// ============================================================================
// 2570. 合并两个二维数组 - 求和法 - 方法一：计数 + 枚举
//
// 【算法思路】
// 题目中 id 的取值范围较小（1 <= id <= 1000），可以使用定长计数数组 cnt（或哈希表）
// 分别遍历 nums1 和 nums2，将相同 id 对应的 val 累加到 cnt[id] 中。
// 随后按 id 从小到大遍历 cnt（或对哈希表键排序），将所有累加值大于 0 的 [id, cnt[id]] 依次加入结果数组。
//
// 【图示推演】
// 以 nums1 = [[1,2],[2,3],[4,5]], nums2 = [[1,4],[3,2],[4,1]] 为例：
//   累加后非零项：cnt[1]=2+4=6, cnt[2]=3, cnt[3]=2, cnt[4]=5+1=6
//   按 id 升序收集非零项 -> [[1,6], [2,3], [3,2], [4,6]]。
//
// 【复杂度分析】
// 时间复杂度：O(n + m + M)，其中 n、m 为两数组长度，M = 1000 为 id 上界（哈希表排序为 O((n+m) log(n+m))）。
// 空间复杂度：O(M)（哈希表实现为 O(n + m)）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> mergeArrays(vector<vector<int>>& nums1, vector<vector<int>>& nums2) {
        // 利用 id <= 1000 的范围开辟定长计数数组
        int cnt[1001]{};
        for (auto& x : nums1) {
            // 将 nums1 与 nums2 中相同 id 的值累加到对应槽位
            cnt[x[0]] += x[1];
        }
        for (auto& x : nums2) {
            cnt[x[0]] += x[1];
        }
        vector<vector<int>> ans;
        for (int i = 0; i < 1001; ++i) {
            // 按 id 从小到大收集所有和大于 0 的二元组
            if (cnt[i]) {
                ans.push_back({i, cnt[i]});
            }
        }
        return ans;
    }
};