// clang-format off
// ============================================================================
// 2363. 合并相似的物品 - 方法一：哈希表或数组
//
// 【算法思路】
// 物品价值范围不超过 1000，可用定长计数数组 cnt（或哈希表）分别遍历 items1 和 items2，将相同价值 value 对应的重量 weight 累加到 cnt[value]。
// 最后从小到大枚举所有价值，将重量大于 0 的 [value, cnt[value]] 依次加入结果数组，自然满足按价值升序排列的要求。
//
// 【图示推演】
// 示例：items1 = [[1,1], [4,5], [3,8]], items2 = [[3,1], [1,5]]
// 1. 累加 items1：cnt[1]=1, cnt[3]=8, cnt[4]=5
// 2. 累加 items2：cnt[1]=6, cnt[3]=9, cnt[4]=5
// 3. 按价值升序收集非零项：[[1,6], [3,9], [4,5]]
//
// 【复杂度分析】
// 时间复杂度：O(n + m + C)（数组计数）或 O((n + m) log(n + m))（哈希表排序），其中 C = 1000 为最大价值。
// 空间复杂度：O(C) 或 O(n + m)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> mergeSimilarItems(vector<vector<int>>& items1, vector<vector<int>>& items2) {
        int cnt[1010]{};
        for (auto& x : items1) {
            // 累加 items1 各物品重量到对应价值桶
            cnt[x[0]] += x[1];
        }
        for (auto& x : items2) {
            // 累加 items2 各物品重量到对应价值桶
            cnt[x[0]] += x[1];
        }
        vector<vector<int>> ans;
        for (int i = 0; i < 1010; ++i) {
            // 按价值从小到大输出所有非空桶
            if (cnt[i]) {
                ans.push_back({i, cnt[i]});
            }
        }
        return ans;
    }
};