// clang-format off
// ============================================================================
// 2642. 设计可以求最短路径的图类 - 方法一：邻接矩阵 + 朴素 Dijkstra 算法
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
// clang-format on

class Graph {
public:
    Graph(int n, vector<vector<int>>& edges) {
        this->n = n;
        // 初始化 n×n 邻接矩阵，无边处填无穷大 inf
        g = vector<vector<int>>(n, vector<int>(n, inf));
        for (auto& e : edges) {
            int f = e[0], t = e[1], c = e[2];
            g[f][t] = c;
        }
    }

    void addEdge(vector<int> edge) {
        int f = edge[0], t = edge[1], c = edge[2];
        g[f][t] = c;
    }

    int shortestPath(int node1, int node2) {
        vector<bool> vis(n);
        vector<int> dist(n, inf);
        dist[node1] = 0;
        for (int i = 0; i < n; ++i) {
            int t = -1;
            for (int j = 0; j < n; ++j) {
                // 从未访问节点中选出当前最短距离最小的节点 t
                if (!vis[j] && (t == -1 || dist[t] > dist[j])) {
                    t = j;
                }
            }
            vis[t] = true;
            for (int j = 0; j < n; ++j) {
                // 以节点 t 为中转松弛到所有其他节点的最短距离
                dist[j] = min(dist[j], dist[t] + g[t][j]);
            }
        }
        return dist[node2] >= inf ? -1 : dist[node2];
    }

private:
    vector<vector<int>> g;
    int n;
    const int inf = 1 << 29;
};

/**
 * Your Graph object will be instantiated and called as such:
 * Graph* obj = new Graph(n, edges);
 * obj->addEdge(edge);
 * int param_2 = obj->shortestPath(node1,node2);
 */