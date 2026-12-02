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
    private List<List<Integer>> ans = new ArrayList<>();
    private List<Integer> t = new ArrayList<>();
    private int[] nums;

    public List<List<Integer>> subsets(int[] nums) {
        this.nums = nums;
        dfs(0);
        return ans;
    }

    private void dfs(int i) {
        // 到达数组末尾，生成当前路径副本写入答案
        if (i == nums.length) {
            ans.add(new ArrayList<>(t));
            return;
        }
        // 不选择 nums[i] 的分支
        dfs(i + 1);
        // 选择 nums[i] 的分支，并在递归结束后移除以回溯
        t.add(nums[i]);
        dfs(i + 1);
        t.remove(t.size() - 1);
    }
}