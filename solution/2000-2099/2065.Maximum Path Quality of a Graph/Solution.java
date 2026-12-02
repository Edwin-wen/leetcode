// clang-format off
// ============================================================================
// 2065. 最大化一张图中的路径价值 - 方法一：DFS
// 【算法思路】
// 题目中 maxTime <= 100 且每条边耗时 >= 10，因此合法路径最多经过 10 条边；又每个节点度数至多为 4，直接 DFS 枚举所有不超过 maxTime 的路径总状态数很小。
// 维护当前节点 u、已耗时 cost、累计价值 value 及访问标记 vis：每次回到节点 0 时更新最大价值 ans；遍历邻居 (v, t) 且 cost + t <= maxTime 时，若 v 已访问则不重复加价值直接递归，否则标记 vis[v] 并累加 values[v] 递归，回溯时还原 vis[v]。
// 【图示推演】
// 示例：values = [0, 32, 10, 43], edges = [[0,1,10],[1,2,15],[0,3,10]], maxTime = 49
//   起点 0：vis={0}, value=0 -> 更新 ans=0
//   0 -> 1(cost=10, val=32) -> 0(cost=20, val=32, ans=32)
//     -> 3(cost=30, val=75) -> 0(cost=40, val=75, ans=75)
// 最终最大路径价值为 75。
// 【复杂度分析】
// 时间复杂度：O(n + m + 4^(maxTime / minTime))，其中 maxTime / minTime <= 10。
// 空间复杂度：O(n + m)，用于存储邻接表、访问数组及递归栈。
// ============================================================================
// clang-format on

class Solution {
    private List<int[]>[] g;
    private boolean[] vis;
    private int[] values;
    private int maxTime;
    private int ans;

    public int maximalPathQuality(int[] values, int[][] edges, int maxTime) {
        int n = values.length;
        g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int u = e[0], v = e[1], t = e[2];
            g[u].add(new int[] {v, t});
            g[v].add(new int[] {u, t});
        }
        vis = new boolean[n];
        vis[0] = true;
        this.values = values;
        this.maxTime = maxTime;
        dfs(0, 0, values[0]);
        return ans;
    }

    private void dfs(int u, int cost, int value) {
        // 路径回到起点 0 时更新全局最大价值
        if (u == 0) {
            ans = Math.max(ans, value);
        }
        for (var e : g[u]) {
            int v = e[0], t = e[1];
            // 仅扩展总耗时不超过 maxTime 的相邻边
            if (cost + t <= maxTime) {
                if (vis[v]) {
                    dfs(v, cost + t, value);
                } else {
                    // 首次访问节点 v 时累加 values[v]，回溯时清除 vis[v]
                    vis[v] = true;
                    dfs(v, cost + t, value + values[v]);
                    vis[v] = false;
                }
            }
        }
    }
}