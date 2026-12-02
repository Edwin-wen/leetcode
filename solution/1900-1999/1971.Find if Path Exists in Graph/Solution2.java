// clang-format off
// ============================================================================
// 1971. 寻找图中是否存在路径 - 方法二：广度优先搜索（BFS）
//
// 【算法思路】
// 1. 根据 edges 构建无向图邻接表 g，将起点 source 加入队列并标记为已访问。
// 2. 不断从队首取出顶点 i：若 i == destination 则返回 true；否则将所有未访问的邻接点 j 标记并入队。
// 3. 若队列清空仍未到达终点，说明两点不连通，返回 false。
//
// 【图示推演】
// 示例：n = 3, edges = [[0,1],[1,2],[2,0]], source = 0, destination = 2
//   初始队列：[0], vis={0}
//   弹出 0 -> 邻居 1, 2 入队 -> 队列 [1, 2]
//   弹出 1 -> 弹出 2 == destination -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为顶点数，m 为边数。
// 空间复杂度：O(n + m)，用于存储邻接表、访问标记与队列。
// ============================================================================
// clang-format on

class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int u = e[0], v = e[1];
            // 构建无向图邻接表
            g[u].add(v);
            g[v].add(u);
        }
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(source);
        boolean[] vis = new boolean[n];
        vis[source] = true;
        while (!q.isEmpty()) {
            int i = q.poll();
            // 队首节点为终点，存在有效路径
            if (i == destination) {
                return true;
            }
            for (int j : g[i]) {
                if (!vis[j]) {
                    // 标记未访问邻接点并入队
                    vis[j] = true;
                    q.offer(j);
                }
            }
        }
        return false;
    }
}
