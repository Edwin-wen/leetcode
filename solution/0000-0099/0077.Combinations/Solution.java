// clang-format off
// ============================================================================
// 77. 组合 - 方法一：回溯（选或不选）
//
// 【算法思路】
// 从数字 1 到 n 逐个决策「选」或「不选」，用路径数组 t 记录当前已选数字，ans 收集长度为 k 的合法组合。
// 递归函数 dfs(i) 处理数字 i：若 t 的长度已达 k，说明选满，拷入 ans 后立即剪枝返回；
// 若 i > n 则无数字可选直接返回；否则先选 i 递归 dfs(i + 1)，回溯弹出 i 后再走不选 i 的分支 dfs(i + 1)。
//
// 【图示推演】
// 以 n = 3, k = 2 为例，决策树（左分支「选」，右分支「不选」）：
//             dfs(1), t=[]
//          ╱                ╲
//      t=[1], dfs(2)      t=[], dfs(2)
//       ╱        ╲          ╱        ╲
//   [1,2](满)  t=[1],dfs(3) [2],dfs(3)  [],dfs(3)
//              ╱     ╲       ╱    ╲
//          [1,3](满) 越界  [2,3](满) 越界  => 结果 [[1,2],[1,3],[2,3]]
//
// 【复杂度分析】
// 时间复杂度：O(k * C(n, k))，共生成 C(n, k) 个组合，每个组合拷贝耗时 O(k)；空间复杂度：O(k)，递归深度与路径长度不超过 n/k。
// ============================================================================
// clang-format on

class Solution {
    private List<List<Integer>> ans = new ArrayList<>();
    private List<Integer> t = new ArrayList<>();
    private int n;
    private int k;

    public List<List<Integer>> combine(int n, int k) {
        this.n = n;
        this.k = k;
        dfs(1);
        return ans;
    }

    private void dfs(int i) {
        // 选够 k 个数后拷贝新列表存入 ans 并剪枝返回
        if (t.size() == k) {
            ans.add(new ArrayList<>(t));
            return;
        }
        // 数字超过 n 后终止递归
        if (i > n) {
            return;
        }
        // 依次尝试选 i 与不选 i 两种状态，中间恢复现场
        t.add(i);
        dfs(i + 1);
        t.remove(t.size() - 1);
        dfs(i + 1);
    }
}