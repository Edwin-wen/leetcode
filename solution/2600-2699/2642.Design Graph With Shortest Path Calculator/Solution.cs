// ============================================================================
// 2642. 设计可以求最短路径的图类 - 方法一：邻接矩阵 + 朴素 Dijkstra 算法
// 【题目描述】
// 给你一个有 n 个节点的 有向带权 图，节点编号为 0 到 n - 1 。图中的初始边用数组 edges 表示，其中 edges[i] = [from_i, to_i, edgeCost_i] 表示从 from_i 到 to_i 有一条代价为 edgeCost_i 的边。
//
// 请你实现一个 Graph 类：
//
// - Graph(int n, int[][] edges) 初始化图有 n 个节点，并输入初始边。
//
// - addEdge(int[] edge) 向边集中添加一条边，其中 edge = [from, to, edgeCost] 。数据保证添加这条边之前对应的两个节点之间没有有向边。
//
// - int shortestPath(int node1, int node2) 返回从节点 node1 到 node2 的路径 最小 代价。如果路径不存在，返回 -1 。一条路径的代价是路径中所有边代价之和。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：
// ["Graph", "shortestPath", "shortestPath", "addEdge", "shortestPath"]
// [[4, [[0, 2, 5], [0, 1, 2], [1, 2, 1], [3, 0, 3]]], [3, 2], [0, 3], [[1, 3, 4]], [0, 3]]
// 输出：
// [null, 6, -1, null, 6]
//
// 解释：
// Graph g = new Graph(4, [[0, 2, 5], [0, 1, 2], [1, 2, 1], [3, 0, 3]]);
// g.shortestPath(3, 2); // 返回 6 。从 3 到 2 的最短路径如第一幅图所示：3 -> 0 -> 1 -> 2 ，总代价为 3 + 2 + 1 = 6 。
// g.shortestPath(0, 3); // 返回 -1 。没有从 0 到 3 的路径。
// g.addEdge([1, 3, 4]); // 添加一条节点 1 到节点 3 的边，得到第二幅图。
// g.shortestPath(0, 3); // 返回 6 。从 0 到 3 的最短路径为 0 -> 1 -> 3 ，总代价为 2 + 4 = 6 。
//
// 提示：
//
// - 1 <= n <= 100
//
// - 0 <= edges.length <= n * (n - 1)
//
// - edges[i].length == edge.length == 3
//
// - 0 <= from_i, to_i, from, to, node1, node2 <= n - 1
//
// - 1 <= edgeCost_i, edgeCost <= 10^6
//
// - 图中任何时候都不会有重边和自环。
//
// - 调用 addEdge 至多 100 次。
//
// - 调用 shortestPath 至多 100 次。
//
// 【算法思路】
// 由于节点数 n <= 100，使用 n × n 的邻接矩阵 g 存储有向边权（无边记为无穷大 inf），addEdge 只需 O(1) 更新 g[f][t] = c。
// 每次调用 shortestPath(node1, node2) 时运行朴素 Dijkstra：初始化 dist[node1] = 0，循环 n 轮，每轮选取未访问节点中 dist 最小的节点 t 标记已访问，并用 t 的出边松弛所有节点的 dist；若最终 dist[node2] >= inf 则不可达返回 -1。
// 【图示推演】
// 以 n=4, 边 (0→2:5),(0→1:2),(1→2:1),(3→0:3)，查询 shortestPath(3, 2) 为例：
//   初始: dist = [∞, ∞, ∞, 0]
//   选 t=3 (dist=0) → 松弛 3→0: dist = [3, ∞, ∞, 0]
//   选 t=0 (dist=3) → 松弛 0→1,0→2: dist = [3, 5, 8, 0]
//   选 t=1 (dist=5) → 松弛 1→2: dist[2] = min(8, 5+1) = 6 → 返回 6
// 【复杂度分析】
// 时间复杂度：初始化 O(n^2)，addEdge O(1)，单次 shortestPath O(n^2)；总计 O(n^2 * q)，q 为查询次数。
// 空间复杂度：O(n^2)，用于存储邻接矩阵 g。
// ============================================================================

public class Graph {
    private int n;
    private int[,] g;
    private readonly int inf = 1 << 29;

    public Graph(int n, int[][] edges) {
        this.n = n;
        g = new int[n, n];
        for (int i = 0; i < n; i++) {
            // 初始化邻接矩阵所有边权为无穷大
            for (int j = 0; j < n; j++) {
                g[i, j] = inf;
            }
        }
        foreach (var e in edges) {
            int f = e[0], t = e[1], c = e[2];
            g[f, t] = c;
        }
    }

    public void AddEdge(int[] edge) {
        int f = edge[0], t = edge[1], c = edge[2];
        g[f, t] = c;
    }

    public int ShortestPath(int node1, int node2) {
        int[] dist = new int[n];
        bool[] vis = new bool[n];
        Array.Fill(dist, inf);
        dist[node1] = 0;
        for (int i = 0; i < n; ++i) {
            int t = -1;
            for (int j = 0; j < n; ++j) {
                // 挑选尚未确定最短路的节点中 dist 最小者 t
                if (!vis[j] && (t == -1 || dist[t] > dist[j])) {
                    t = j;
                }
            }
            vis[t] = true;
            for (int j = 0; j < n; ++j) {
                // 通过节点 t 的出边松弛所有节点的最短距离
                dist[j] = Math.Min(dist[j], dist[t] + g[t, j]);
            }
        }
        return dist[node2] >= inf ? -1 : dist[node2];
    }
}

/**
 * Your Graph object will be instantiated and called as such:
 * Graph obj = new Graph(n, edges);
 * obj.AddEdge(edge);
 * int param_2 = obj.ShortestPath(node1,node2);
 */