// clang-format off
// ============================================================================
// 78. 子集 - 方法一：DFS(回溯)
//
// 【算法思路】
// 数组元素互不相同，每个元素只有「选入子集」与「不选入子集」两种状态，共构成 2^n 个子集。
// 递归函数 dfs(i) 决定下标 i 处元素的去留：先直接调用 dfs(i + 1) 表示不选；
// 再将 nums[i] 压入临时子集 t 后调用 dfs(i + 1) 表示选择，返回后弹出 nums[i] 恢复现场。到达 i == n 时保存 t 的拷贝。
//
// 【图示推演】
// 以 nums = [1, 2] 为例，递归决策树（左「不选」，右「选」）：
//            dfs(0), t=[]
//          ╱              ╲
//     dfs(1),[]         dfs(1),[1]
//      ╱      ╲          ╱       ╲
//    []       [2]       [1]      [1,2]  （i == 2 叶子处收集全部子集）
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)，共 2^n 个子集，每个拷贝耗时 O(n)；空间复杂度：O(n)，为递归栈与临时子集空间。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> subsets(vector<int>& nums) {
        vector<vector<int>> ans;
        vector<int> t;
        function<void(int)> dfs = [&](int i) -> void {
            // 所有元素均已完成选/不选决策，收集当前子集副本
            if (i == nums.size()) {
                ans.push_back(t);
                return;
            }
            // 分支一：不选 nums[i]，直接进入下一位置
            dfs(i + 1);
            // 分支二：选中 nums[i] 后深入搜索，返回时弹出回溯
            t.push_back(nums[i]);
            dfs(i + 1);
            t.pop_back();
        };
        dfs(0);
        return ans;
    }
};