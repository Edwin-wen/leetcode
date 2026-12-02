// clang-format off
// ============================================================================
// 2389. 和有限的最长子序列 - 方法二：排序 + 离线查询 + 双指针
// 【算法思路】
// 将 nums 升序排序，同时将查询下标数组 idx 按 queries[i] 升序排列，实现离线查询。
// 维护已选元素和 s 与个数 j，按查询上限从小到大遍历 idx，单调向右累加 nums[j] 直到 s + nums[j] > queries[i]，记录 ans[i] = j。
// 【图示推演】
// 以 nums = [4, 5, 2, 1], queries = [10, 3, 21] 为例：
//   nums 排序得 [1, 2, 4, 5]，idx 按 queries 排序得 [1(q=3), 0(q=10), 2(q=21)]
//   处理 q=3 : j 推进到 2 (s=3)  -> ans[1] = 2
//   处理 q=10: j 推进到 3 (s=7)  -> ans[0] = 3
//   处理 q=21: j 推进到 4 (s=12) -> ans[2] = 4
// 【复杂度分析】
// 时间复杂度：O(n log n + m log m)，排序 nums 与查询下标，双指针扫描为 O(n + m)。
// 空间复杂度：O(m)，用于存储查询下标数组 idx。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> answerQueries(vector<int>& nums, vector<int>& queries) {
        sort(nums.begin(), nums.end());
        int m = queries.size();
        vector<int> idx(m);
        iota(idx.begin(), idx.end(), 0);
        // 将查询下标按查询值升序排列，便于离线双指针处理
        sort(idx.begin(), idx.end(), [&](int i, int j) {
            return queries[i] < queries[j];
        });
        vector<int> ans(m);
        int s = 0, j = 0;
        for (int i : idx) {
            // 单调右移指针 j，累加不超过当前查询上限的最小元素
            while (j < nums.size() && s + nums[j] <= queries[i]) {
                s += nums[j++];
            }
            // 将当前已选元素个数写入原查询对应的答案位置
            ans[i] = j;
        }
        return ans;
    }
};