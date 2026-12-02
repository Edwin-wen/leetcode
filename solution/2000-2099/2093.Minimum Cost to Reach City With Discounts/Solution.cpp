// clang-format off
// ============================================================================
// 2093. 前往目标城市的最小费用 - 方法一：分层图 Dijkstra 最短路
//
// 【算法思路】
// 1. 这是一个带次数限制的单源最短路问题。将状态扩充为二元组 (城市 i, 已使用折扣次数 k)，建立分层图，使用 dist[i][k] 记录到达城市 i 且恰好用掉 k 次折扣的最小费用。
// 2. 由于所有边权非负，使用小根堆（优先队列）按累计费用 cost 从小到大弹出状态 (cost, i, k)：若 k > discounts 或 dist[i][k] <= cost 则跳过；首次弹出终点 i == n - 1 时的 cost 即为全局最小费用。
// 3. 松弛邻边 (j, v) 时产生两种转移：不使用折扣 (cost + v, j, k)，以及使用一次折扣 (cost + v / 2, j, k + 1)。
//
// 【图示推演】
// n = 5, discounts = 1, 边: (0,1,4), (1,4,11), ...
//   初始堆: [(0, 城市0, 用0次)]
//   弹出 (0, 0, 0) -> 推入 (4, 1, 0) [原价] 与 (2, 1, 1) [折半]
//   弹出 (2, 1, 1) -> 推入 (13, 4, 1) [已用满折扣]
//   弹出 (4, 1, 0) -> 推入 (15, 4, 0) 与 (9, 4, 1) [对边11折半为5]
//   后续首次弹出终点 4 为 (9, 4, 1) -> 返回 9
//
// 【复杂度分析】
// 时间复杂度：O((m * d) log(n * d))，其中 n 为城市数、m 为公路数、d = discounts + 1 为状态层数。
// 空间复杂度：O(n * d + m)，用于存储邻接表、二维距离数组 dist 与优先队列。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumCost(int n, vector<vector<int>>& highways, int discounts) {
        vector<vector<pair<int, int>>> g(n);
        for (auto& e : highways) {
            int a = e[0], b = e[1], c = e[2];
            g[a].push_back({b, c});
            g[b].push_back({a, c});
        }
        // 小根堆按累计费用排序，存储三元组 (当前费用, 城市编号, 已用折扣次数)
        priority_queue<tuple<int, int, int>, vector<tuple<int, int, int>>, greater<tuple<int, int, int>>> q;
        q.push({0, 0, 0});
        vector<vector<int>> dist(n, vector<int>(discounts + 1, INT_MAX));
        while (!q.empty()) {
            auto [cost, i, k] = q.top();
            q.pop();
            // 剪枝：折扣超限或已有更优状态到达 (i, k) 时跳过
            if (k > discounts || dist[i][k] <= cost) continue;
            // 边权非负，首次弹出终点 n - 1 即为最小费用
            if (i == n - 1) return cost;
            dist[i][k] = cost;
            for (auto [j, v] : g[i]) {
                // 分别尝试不打折与打折两种松弛转移
                q.push({cost + v, j, k});
                q.push({cost + v / 2, j, k + 1});
            }
        }
        return -1;
    }
};