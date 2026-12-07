// clang-format off
// ============================================================================
// 39. 组合总和 - 方法一：排序 + 剪枝 + 回溯
//
// 【题目描述】
// 给你一个 无重复元素 的整数数组 candidates 和一个目标整数 target ，找出 candidates 中可以使数字和为目标数 target 的 所有 不同组合 ，并以列表形式返回。你可以按 任意顺序 返回这些组合。
//
// candidates 中的 同一个 数字可以 无限制重复被选取 。如果至少一个数字的被选数量不同，则两种组合是不同的。
//
// 对于给定的输入，保证和为 target 的不同组合数少于 150 个。
//
// 示例 1：
//
// 输入：candidates = [2,3,6,7], target = 7
// 输出：[[2,2,3],[7]]
// 解释：
// 2 和 3 可以形成一组候选，2 + 2 + 3 = 7 。注意 2 可以使用多次。
// 7 也是一个候选， 7 = 7 。
// 仅有这两种组合。
//
// 示例 2：
//
// 输入: candidates = [2,3,5], target = 8
// 输出: [[2,2,2,2],[2,3,3],[3,5]]
//
// 示例 3：
//
// 输入: candidates = [2], target = 1
// 输出: []
//
// 提示：
//
// - 1 <= candidates.length <= 30
//
// - 2 <= candidates[i] <= 40
//
// - candidates 的所有元素 互不相同
//
// - 1 <= target <= 40
//
// 【算法思路】
// 先对 candidates 升序排序，便于后续可行性剪枝；为避免同一组合因选取顺序不同而重复出现，规定每层只能从当前下标 i 及之后的位置选取。
// 定义 dfs(i, s) 表示从下标 i 开始搜索、还需凑出剩余和 s：
// 若 s == 0 则收集当前路径 t；若 s < candidates[i]，因数组已排序后续元素更大，整支直接剪枝返回；否则枚举 j >= i 放入路径并递归 dfs(j, s - candidates[j])（传 j 表示当前元素可重复选取），返回后弹出回溯。
//
// 【图示推演】
// candidates = [2, 3, 6, 7], target = 7
//   dfs(0, 7)
//   ├─ 选 2 -> dfs(0, 5) -> 选 2 -> dfs(0, 3) -> 选 2 -> dfs(0, 1) (1 < 2 剪枝)
//   │                                        └─ 选 3 -> dfs(1, 0) -> 收录 [2, 2, 3]
//   ├─ 选 3 -> dfs(1, 4) -> 选 3 -> dfs(1, 1) (1 < 3 剪枝)
//   └─ 选 7 -> dfs(3, 0) -> 收录 [7]
//
// 【复杂度分析】
// 时间复杂度：O(S * 2^n)（上界常简记为 O(n * 2^n)，其中 n 为数组长度，实际受排序剪枝远小于上界）。
// 空间复杂度：O(target)（递归栈与路径最大深度取决于目标和与最小元素的比值，题目范围下为 O(n) 级别）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> combinationSum(vector<int>& candidates, int target) {
        // 先升序排序，使 s < candidates[i] 剪枝条件成立
        sort(candidates.begin(), candidates.end());
        vector<vector<int>> ans;
        vector<int> t;
        function<void(int, int)> dfs = [&](int i, int s) {
            // 剩余目标和恰好减至 0，保存当前合法组合
            if (s == 0) {
                ans.emplace_back(t);
                return;
            }
            // 剪枝：当前最小可用数已大于剩余和 s，后续元素更大，直接返回
            if (s < candidates[i]) {
                return;
            }
            for (int j = i; j < candidates.size(); ++j) {
                t.push_back(candidates[j]);
                // 传参仍从 j 开始，允许同一元素被无限次重复选取
                dfs(j, s - candidates[j]);
                t.pop_back();
            }
        };
        dfs(0, target);
        return ans;
    }
};