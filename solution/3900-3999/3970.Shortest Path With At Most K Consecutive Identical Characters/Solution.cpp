// clang-format off
// ============================================================================
// 3970. 最多 K 个连续相同字符的最短路径 - 方法一：Dijkstra 算法
//
// 【算法思路】
// 由于节点和边可重复访问且需限制连续相同标签不超过 k 个，将最短路状态扩展为 (u, cur)，表示到达节点 u 且末尾连续相同字符长度为 cur 时的最小边权和 dist[u][cur]。
// 从起点 (0, 1) 出发运行小根堆 Dijkstra：沿边 (u -> v, w) 转移时，若 labels[v] == labels[u] 则 nxt = cur + 1，否则重置为 1；仅当 nxt <= k 且更优时松弛入堆。
// 边权非负，终点 n - 1 首次出堆时的距离即为全局最短合法路径长度。
//
// 【图示推演】
// 示例：n = 3, edges = [[0,1,1],[1,2,1],[0,2,3]], labels = 「aab」, k = 1
// 初始入堆：(d=0, u=0, cur=1)  [标签 'a' 连续 1 次]
// 弹出 (0, 0, 1)：
//   边 0->1 (w=1)：labels[1]==labels[0]=='a', nxt=2 > k=1 -> 剪枝丢弃
//   边 0->2 (w=3)：labels[2]=='b'!='a', nxt=1 <= 1 -> 入堆 (3, 2, 1)
// 弹出 (3, 2, 1)：到达终点 2，返回最短距离 3
//
// 【复杂度分析】
// - 时间复杂度：O(k(n + m) log(nk))，状态数最多为 nk，每条边最多触发 k 次松弛。
// - 空间复杂度：O(nk + m)，邻接表占 O(m)，距离数组与优先队列占 O(nk)。
// ============================================================================
// clang-format on

class Solution {
public:
    int shortestPath(int n, vector<vector<int>>& edges, string labels, int k) {
        vector<vector<pair<int, int>>> g(n);
        for (auto& e : edges) {
            g[e[0]].emplace_back(e[1], e[2]);
        }

        // dist[u][cur] 记录到达节点 u 且末尾连续相同字符数为 cur 的最短距离
        vector<vector<int>> dist(n, vector<int>(k + 1, INT_MAX));
        dist[0][1] = 0;

        priority_queue<tuple<int, int, int>, vector<tuple<int, int, int>>, greater<>> pq;
        pq.emplace(0, 0, 1);

        while (!pq.empty()) {
            auto [d, u, cur] = pq.top();
            pq.pop();
            // 终点首次出堆时即找到最小总边权
            if (u == n - 1) {
                return d;
            }
            if (d > dist[u][cur]) {
                continue;
            }
            for (auto [v, w] : g[u]) {
                // 根据相邻节点标签是否相同更新连续字符计数，超限则跳过
                int nxt = labels[v] != labels[u] ? 1 : cur + 1;
                int nd = d + w;
                if (nxt <= k && nd < dist[v][nxt]) {
                    dist[v][nxt] = nd;
                    pq.emplace(nd, v, nxt);
                }
            }
        }
        return -1;
    }
};