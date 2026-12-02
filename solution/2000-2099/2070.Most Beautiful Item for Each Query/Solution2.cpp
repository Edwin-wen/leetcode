// clang-format off
// ============================================================================
// 2070. 每一个查询的最大美丽值 - 方法二：排序 + 二分查找
// 【算法思路】
// 先将物品按价格升序排序，然后从左到右预处理前缀最大美丽值，使第 i 个位置保存所有价格 <= items[i][0] 的最大美丽值。
// 对于每个查询 q，在有序的价格序列中二分查找第一个价格严格大于 q 的位置 j，
// 则 j - 1 即为最后一个价格 <= q 的物品下标；若 j - 1 < 0 说明无满足条件的物品，答案为 0，否则取预处理的前缀最大值。
// 【图示推演】
// 排序后 items:   [1,2]  [2,4]  [3,2]  [3,5]  [5,6]
// 前缀最大美丽值:   2      4      4      5      6
// 查询 q=3: 首个价格 > 3 的下标为 4 -> 取下标 3 的前缀最大值 5
// 查询 q=0: 首个价格 > 0 的下标为 0 -> 下标 -1 < 0 -> 答案为 0
// 【复杂度分析】
// 时间复杂度：O((n + m) log n)，排序耗时 O(n log n)，每次二分查询耗时 O(log n)。
// 空间复杂度：O(n)（若原地复用 items 则为 O(log n)）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> maximumBeauty(vector<vector<int>>& items, vector<int>& queries) {
        // 将物品按价格升序排序
        sort(items.begin(), items.end());
        int n = items.size();
        int m = queries.size();
        vector<int> prices(n, items[0][0]);
        for (int i = 1; i < n; ++i) {
            prices[i] = items[i][0];
            // 原地维护前缀最大美丽值，并提取价格数组供二分使用
            items[i][1] = max(items[i - 1][1], items[i][1]);
        }
        vector<int> ans;
        for (int q : queries) {
            // 使用 upper_bound 找到最后一个价格 <= q 的物品下标 j
            int j = upper_bound(prices.begin(), prices.end(), q) - prices.begin() - 1;
            ans.push_back(j < 0 ? 0 : items[j][1]);
        }
        return ans;
    }
};