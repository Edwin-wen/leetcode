// clang-format off
// ============================================================================
// 2492. 两个城市间路径的最小分数 - 方法一：DFS
// 【算法思路】
// 题目允许路径重复经过同一条边，且保证城市 1 与城市 n 连通，因此任何位于节点 1 所在连通块中的边都可以被 1 到 n 的某条路径经过。
// 问题等价于求节点 1 所在连通块中所有边的最小边权。
// 构建无向图邻接表后，从节点 1 出发进行 DFS，访问每条关联边时用边权 w 更新全局最小值 ans。
// 【图示推演】
// 示例: n = 4, roads = [[1,2,9],[2,3,6],[2,4,5],[1,4,7]]
// 从 1 开始 DFS:
//   1 -> 边(1,2,9) ans=9 -> 递归 2
//   2 -> 边(2,3,6) ans=6 -> 递归 3; 边(2,4,5) ans=5 -> 递归 4
//   4 -> 边(4,1,7) ans=5
// 最终连通块最小边权为 5。
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为城市数，m 为道路数，建图与 DFS 各访问每个节点和每条边常数次。
// 空间复杂度：O(n + m)，邻接表、访问数组与递归栈占用 O(n + m) 空间。
// ============================================================================
// clang-format on

class Solution {
    private int ans;
    private boolean[] vis;
    private List<int[]>[] g;

    public int minScore(int n, int[][] roads) {
        g = new ArrayList[n + 1];
        Arrays.setAll(g, k -> new ArrayList<>());

        for (int[] e : roads) {
            int a = e[0], b = e[1], w = e[2];
            g[a].add(new int[] {b, w});
            g[b].add(new int[] {a, w});
        }

        ans = Integer.MAX_VALUE;
        vis = new boolean[n + 1];

        // 从节点 1 出发 DFS 遍历整个连通块
        dfs(1);
        return ans;
    }

    private void dfs(int a) {
        vis[a] = true;
        for (int[] nb : g[a]) {
            int b = nb[0], w = nb[1];
            // 使用当前边权更新最小分数 ans
            ans = Math.min(ans, w);
            // 继续搜索未访问的邻接城市
            if (!vis[b]) {
                dfs(b);
            }
        }
    }
}
