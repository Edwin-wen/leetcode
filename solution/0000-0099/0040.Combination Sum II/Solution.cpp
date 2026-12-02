// clang-format off
// ============================================================================
// 40. 组合总和 II - 方法一：排序 + 剪枝 + 回溯
//
// 【算法思路】
// 本题中每个元素在组合中至多使用一次，且 candidates 可能含重复数字。先对数组升序排序，使相同元素相邻并支持大小剪枝。
// 在 dfs(i, s) 中：若 s == 0 则收集路径；若 i >= n 或 s < candidates[i] 则剪枝返回。
// 遍历 j in [i, n)：若 j > i 且 candidates[j] == candidates[j - 1]，说明同一递归层中该值已搜索过，跳过以去重；选定后递归调用 dfs(j + 1, s - candidates[j])，保证同一元素不被复用。
//
// 【图示推演】
// candidates = [1, 1, 2, 5, 6, 7, 10], target = 8 (排序后)
//   层 i=0:
//     j=0 选 1 -> dfs(1, 7): 可用后一个 1 -> 凑出 [1, 1, 6], [1, 2, 5], [1, 7]
//     j=1 值仍为 1 (j > i 且 nums[1]==nums[0]) -> 同层跳过! 避免再出重复 [1, 2, 5]/[1, 7]
//     j=2 选 2 -> dfs(3, 6) -> 凑出 [2, 6]
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)，每个元素至多选或不选，剪枝后实际搜索量远低于最坏上界。
// 空间复杂度：O(n)，递归栈与路径数组最大深度均为 n。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> combinationSum2(vector<int>& candidates, int target) {
        // 排序使相同数值相邻，同时支持剩余和不足时的剪枝
        sort(candidates.begin(), candidates.end());
        vector<vector<int>> ans;
        vector<int> t;
        function<void(int, int)> dfs = [&](int i, int s) {
            if (s == 0) {
                ans.emplace_back(t);
                return;
            }
            // 下标越界或当前最小值已大于剩余和 s，剪枝返回
            if (i >= candidates.size() || s < candidates[i]) {
                return;
            }
            for (int j = i; j < candidates.size(); ++j) {
                // 同层去重：同一层内相同数值只允许首个下标发起分支
                if (j > i && candidates[j] == candidates[j - 1]) {
                    continue;
                }
                t.emplace_back(candidates[j]);
                // 每个元素只能使用一次，故下一层从 j + 1 开始
                dfs(j + 1, s - candidates[j]);
                t.pop_back();
            }
        };
        dfs(0, target);
        return ans;
    }
};