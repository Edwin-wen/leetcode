// clang-format off
// ============================================================================
// 3385. 破解锁的最少时间 II - 方法一：二分图最小权匹配 (最小费用最大流)
// 【算法思路】
// 打开第 j+1 把锁（0-indexed 的第 j 次）时，能量增长因子恒为 j+1，因此若将第 i 把锁安排在第 j+1 次打开，其耗时固定为 ceil(strength[i] / (j + 1))。
// 将问题建模为二分图最小权完美匹配：左部 n 个点表示锁，右部 n 个点表示开锁次序 1..n；源点 s 向每把锁连容量 1 费用 0 的边，每个次序向汇点 t 连容量 1 费用 0 的边，锁 i 向次序 j 连容量 1 费用 ceil(strength[i] / (j + 1)) 的边。使用带势能优化（Primal-Dual Dijkstra）的最小费用最大流求流量为 n 时的最小费用即可。
// 【图示推演】
// 示例 1: strength = [3, 4, 1], n = 3
// 费用矩阵 cost[i][j] = ceil(strength[i] / (j+1)):
// 锁0(3): [3, 2, 1]  |  锁1(4): [4, 2, 2]  |  锁2(1): [1, 1, 1]
// 最优匹配: 锁2->次序1(1), 锁1->次序2(2), 锁0->次序3(1)
// 总最小费用 = 1 + 2 + 1 = 4
// 【复杂度分析】
// 时间复杂度：O(n^3 log n)，共增广 n 次，每次 Dijkstra 复杂度 O(n^2 log n)。空间复杂度：O(n^2)。
// ============================================================================
// clang-format on

class MCFGraph {
public:
    MCFGraph(int n)
        : n(n)
        , g(n) {}

    void addEdge(int src, int dst, int cap, int cost) {
        int i = g[src].size();
        int j = g[dst].size();
        g[src].push_back({dst, cap, cost, j});
        g[dst].push_back({src, 0, -cost, i});
    }

    pair<int, int> flow(int s, int t, int flowLimit) {
        return slope(s, t, flowLimit).back();
    }

private:
    struct _Edge {
        int dst, cap, cost, rev;
    };

    int n;
    vector<vector<_Edge>> g;

    vector<pair<int, int>> slope(int s, int t, int flowLimit) {
        vector<int> dual(n);
        vector<int> pv(n), pe(n);
        // 使用 Johnson 势能 dual 配合 Dijkstra 寻找残量网络中的最短增广路
        auto refineDual = [&]() -> bool {
            vector<int> dist(n, INT_MAX);
            vector<char> vis(n);
            priority_queue<pair<int, int>, vector<pair<int, int>>, greater<>> pq;
            dist[s] = 0;
            pq.emplace(0, s);
            while (!pq.empty()) {
                auto [distV, v] = pq.top();
                pq.pop();
                if (vis[v]) {
                    continue;
                }
                vis[v] = 1;
                if (v == t) {
                    break;
                }
                int dualV = dual[v];
                for (int i = 0; i < (int) g[v].size(); ++i) {
                    auto& e = g[v][i];
                    int w = e.dst;
                    if (vis[w] || e.cap == 0) {
                        continue;
                    }
                    int newDist = distV + e.cost - dual[w] + dualV;
                    if (newDist < dist[w]) {
                        dist[w] = newDist;
                        pv[w] = v;
                        pe[w] = i;
                        pq.emplace(newDist, w);
                    }
                }
            }
            if (!vis[t]) {
                return false;
            }
            int distT = dist[t];
            // 根据本次最短路距离更新势能，保持所有残量边约化费用非负
            for (int v = 0; v < n; ++v) {
                if (vis[v]) {
                    dual[v] -= distT - dist[v];
                }
            }
            return true;
        };

        int flow = 0, cost = 0;
        int prevCostPerFlow = INT_MIN;
        vector<pair<int, int>> result = {{0, 0}};
        while (flow < flowLimit) {
            if (!refineDual()) {
                break;
            }
            int f = flowLimit - flow;
            for (int v = t; v != s; v = pv[v]) {
                f = min(f, g[pv[v]][pe[v]].cap);
            }
            for (int v = t; v != s; v = pv[v]) {
                auto& e = g[pv[v]][pe[v]];
                e.cap -= f;
                g[v][e.rev].cap += f;
            }
            int c = -dual[s];
            flow += f;
            cost += f * c;
            if (c == prevCostPerFlow) {
                result.pop_back();
            }
            result.emplace_back(flow, cost);
            prevCostPerFlow = c;
        }
        return result;
    }
};

class Solution {
public:
    int findMinimumTime(vector<int>& strength) {
        int n = strength.size();
        int s = n * 2;
        int t = s + 1;
        MCFGraph g(t + 1);
        for (int i = 0; i < n; ++i) {
            g.addEdge(s, i, 1, 0);
            g.addEdge(i + n, t, 1, 0);
            for (int j = 0; j < n; ++j) {
                // 锁 i 安排在第 j+1 次打开的费用为 ceil(strength[i] / (j + 1))
                g.addEdge(i, j + n, 1, (strength[i] - 1) / (j + 1) + 1);
            }
        }
        return g.flow(s, t, n).second;
    }
};
