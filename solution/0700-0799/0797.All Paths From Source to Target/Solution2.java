// clang-format off
// ============================================================================
// 797. 所有可能的路径 - 方法二：深度优先搜索（DFS + 回溯）
// 【算法思路】
// 由于输入是有向无环图（DAG），从节点 0 出发进行深度优先搜索，沿着有向边递归探索所有后继节点。
// 使用单个路径数组 path 记录当前走过的节点：进入下一节点前追加，到达终点 n - 1 时拷贝一份 path 加入答案，递归返回后弹出末尾节点完成回溯。
// 相比 BFS 每次入队都复制整条路径，DFS 仅在到达终点时拷贝一次，大幅减少中间内存分配。
// 【图示推演】
// 以 graph = [[1,2], [3], [3], []] 为例：
//   dfs(0): path=[0]
//    ├── 走 1 -> path=[0,1] -> 走 3 -> path=[0,1,3] 到达终点，记录并回溯
//    └── 走 2 -> path=[0,2] -> 走 3 -> path=[0,2,3] 到达终点，记录并回溯
//   最终返回 [[0,1,3], [0,2,3]]。
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)，最坏情况下有 O(2^n) 条路径，每条路径拷贝耗时 O(n)。
// 空间复杂度：O(n)，不计返回值，递归栈与当前路径数组深度最多为 n。
// ============================================================================
// clang-format on

class Solution {
    private List<List<Integer>> ans;
    private int[][] graph;

    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        ans = new ArrayList<>();
        this.graph = graph;
        List<Integer> t = new ArrayList<>();
        t.add(0);
        dfs(t);
        return ans;
    }

    private void dfs(List<Integer> t) {
        int cur = t.get(t.size() - 1);
        if (cur == graph.length - 1) {
            // 到达终点 n-1，拷贝当前路径加入答案列表
            ans.add(new ArrayList<>(t));
            return;
        }
        for (int v : graph[cur]) {
            // 将后继节点 v 加入当前路径并递归
            t.add(v);
            dfs(t);
            // 回溯删除路径末尾元素
            t.remove(t.size() - 1);
        }
    }
}