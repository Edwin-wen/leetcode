// clang-format off
// ============================================================================
// 491. 非递减子序列 - 方法一：DFS 回溯去重
//
// 【算法思路】
// 数组不能重排，按原下标从左到右做选或不选的 DFS 枚举，维护当前序列最后一个元素值 last（初值取小于 -100 的哨兵 -1000）。
// 若 nums[u] >= last 可选入当前路径；而「不选当前元素」分支仅在 nums[u] != last 时才执行，从而强制相同元素只能连选或全跳至最后再选，彻底避免重复子序列。
//
// 【图示推演】
// 以 nums = [4, 4, 7] 为例，关键去重分支规则：
// 选第1个 4 -> last=4；到第2个 4 时 nums[1]==last：
//   分支A（选）：得 [4, 4]；分支B（不选）：因 nums[1]==last 被禁止！
//   （因为「先选第1个4、跳过第2个4」与「跳过第1个4、选第2个4」都会产出同样的 [4, 7]）
//
// 【复杂度分析】
// 时间复杂度 O(n * 2^n)，空间复杂度 O(n)（递归栈与临时路径空间，不计返回值）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> findSubsequences(vector<int>& nums) {
        vector<vector<int>> ans;
        vector<int> t;
        dfs(0, -1000, t, nums, ans);
        return ans;
    }

    void dfs(int u, int last, vector<int>& t, vector<int>& nums, vector<vector<int>>& ans) {
        if (u == nums.size()) {
            // 递归到末尾时，仅收录长度至少为 2 的非递减子序列
            if (t.size() > 1) ans.push_back(t);
            return;
        }
        // 满足非递减条件时选择 nums[u] 并更新 last
        if (nums[u] >= last) {
            t.push_back(nums[u]);
            dfs(u + 1, nums[u], t, nums, ans);
            t.pop_back();
        }
        // 仅当 nums[u] != last 时才跳过当前数，防止重复元素产生相同子序列
        if (nums[u] != last) dfs(u + 1, last, t, nums, ans);
    }
};