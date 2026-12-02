// clang-format off
// ============================================================================
// 323. 无向图中连通分量的数目 - 方法一：DFS
//
// 【算法思路】
// 求无向图中的连通分量个数，等价于统计图遍历过程中需要重新启动搜索的次数。
// 先根据 edges 构建无向邻接表 g，再枚举每个节点 i：若节点尚未访问，则以 i 为起点执行 DFS 将其所属连通块全部标记为已访问，并返回 1；否则返回 0。对所有节点求和即得连通分量总数。
//
// 【图示推演】
// 以 n = 5, edges = [[0,1], [1,2], [3,4]] 为例：
//   邻接表: 0-[1], 1-[0,2], 2-[1], 3-[4], 4-[3]
//   i=0 (未访问) -> DFS 访问 {0, 1, 2} -> 计数 +1 (ans=1)
//   i=1, 2 (已访问) -> 跳过 (+0)
//   i=3 (未访问) -> DFS 访问 {3, 4}    -> 计数 +1 (ans=2)
//   i=4 (已访问) -> 跳过 (+0) -> 最终返回 2
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为节点数，m 为边数，每个节点和每条边均访问常数次。
// 空间复杂度：O(n + m)，邻接表占用 O(n + m)，访问标记数组与递归栈占用 O(n)。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer>[] g;
    private boolean[] vis;

    public int countComponents(int n, int[][] edges) {
        g = new List[n];
        vis = new boolean[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        // 根据无向边构建双向邻接表
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        int ans = 0;
        // 枚举每个节点，累加新发现的连通分量数
        for (int i = 0; i < n; ++i) {
            ans += dfs(i);
        }
        return ans;
    }

    private int dfs(int i) {
        // 当前节点已访问过则返回 0
        if (vis[i]) {
            return 0;
        }
        // 标记访问状态并深搜整个连通块
        vis[i] = true;
        for (int j : g[i]) {
            dfs(j);
        }
        return 1;
    }
}
