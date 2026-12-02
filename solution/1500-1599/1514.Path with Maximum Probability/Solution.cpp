// clang-format off
// ============================================================================
// 1514. 概率最大的路径 - 方法一：堆优化 Dijkstra 算法
// 【算法思路】
// 边权均为 (0, 1] 内的概率，路径越长乘积越小，满足贪心最优子结构，可用最大化版本的 Dijkstra 算法求解。
// 维护 dist[i] 表示从起点到节点 i 的最大成功概率（起点初始化为 1，其余为 0），并用大根堆按当前概率从大到小弹出节点。
// 若弹出节点的概率小于已记录的 dist[a] 则跳过；否则松弛其所有邻接边，将更新后的更优状态入堆。
// 【图示推演】
// 以 n=3, edges=[[0,1],[1,2],[0,2]], succProb=[0.5,0.5,0.2], start=0, end=2 为例：
//   初始: dist=[1, 0, 0], pq=[(1.0, 0)]
//   弹出 (1.0, 0): 松弛 0->1 得 0.5, 0->2 得 0.2; dist=[1, 0.5, 0.2], pq=[(0.5,1), (0.2,2)]
//   弹出 (0.5, 1): 松弛 1->2 得 0.5*0.5=0.25 > 0.2; dist=[1, 0.5, 0.25], pq=[(0.25,2), (0.2,2)]
//   弹出 (0.25, 2) 与过期的 (0.2, 2) 后结束，返回 dist[2]=0.25。
// 【复杂度分析】
// 时间复杂度：O(m log m)，m 为边数，每条边最多触发一次入堆与出堆操作。
// 空间复杂度：O(n + m)，用于存储邻接表、dist 数组及优先队列。
// ============================================================================
// clang-format on

class Solution {
public:
    double maxProbability(int n, vector<vector<int>>& edges, vector<double>& succProb, int start_node, int end_node) {
        using pdi = pair<double, int>;
        // 构建无向加权邻接表
        vector<pdi> g[n];
        for (int i = 0; i < edges.size(); ++i) {
            int a = edges[i][0], b = edges[i][1];
            double p = succProb[i];
            g[a].emplace_back(p, b);
            g[b].emplace_back(p, a);
        }
        vector<double> dist(n);
        dist[start_node] = 1;
        priority_queue<pdi> pq;
        pq.emplace(1, start_node);
        // 大根堆每次优先扩展当前成功概率最大的节点
        while (!pq.empty()) {
            auto [w, a] = pq.top();
            pq.pop();
            // 跳过堆中已被更优路径取代的过期状态
            if (dist[a] > w) {
                continue;
            }
            for (auto [p, b] : g[a]) {
                auto nw = w * p;
                // 若经由 a 到达 b 的概率更大，则更新 dist[b] 并入堆
                if (nw > dist[b]) {
                    dist[b] = nw;
                    pq.emplace(nw, b);
                }
            }
        }
        return dist[end_node];
    }
};
