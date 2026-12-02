// clang-format off
// ============================================================================
// 40. 组合总和 II - 方法二：排序 + 剪枝 + 回溯（写法二）
//
// 【算法思路】
// 同样先对 candidates 升序排序，然后按「选或不选」的二叉树方式递归。
// 在 dfs(i, s) 中：s == 0 时收集合法路径；i >= n 或 s < candidates[i] 时剪枝返回。
// 设 x = candidates[i]：1) 若选 x，则加入路径并递归 dfs(i + 1, s - x)；2) 若不选 x，为避免后续再选到相同值造成重复组合，用循环跳过所有等于 x 的连续元素再递归 dfs(next_i, s)。
//
// 【图示推演】
// candidates = [1, 1, 2, 5], target = 8
//   dfs(0, 8), x = 1:
//     ├─ 选 x=1   -> dfs(1, 7) (允许下一层再决定是否选第二个 1)
//     └─ 不选 x=1 -> 跳过全部 1 到下标 2 -> dfs(2, 8) (避免后续再选第二个 1 重复)
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)，排序 O(n log n)，剪枝后搜索规模远小于指数上界。
// 空间复杂度：O(n)，递归调用栈与临时路径占用空间均不超过 n。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> combinationSum2(vector<int>& candidates, int target) {
        // 排序使相同数值连续排列并支持大小剪枝
        sort(candidates.begin(), candidates.end());
        vector<vector<int>> ans;
        vector<int> t;
        function<void(int, int)> dfs = [&](int i, int s) {
            if (s == 0) {
                ans.emplace_back(t);
                return;
            }
            // 下标越界或剩余和小于当前数时直接剪枝
            if (i >= candidates.size() || s < candidates[i]) {
                return;
            }
            int x = candidates[i];
            t.emplace_back(x);
            // 分支一：选取当前元素 x，下一层从 i + 1 开始继续判断
            dfs(i + 1, s - x);
            t.pop_back();
            // 分支二：既然放弃 x，则跳过所有等于 x 的元素避免重复组合
            while (i < candidates.size() && candidates[i] == x) {
                ++i;
            }
            dfs(i, s);
        };
        dfs(0, target);
        return ans;
    }
};