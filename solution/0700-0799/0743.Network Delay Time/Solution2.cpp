// clang-format off
// ============================================================================
// 743. 网络延迟时间 - 方法二：堆优化 Dijkstra 算法
//
// 【题目描述】
// 有 n 个网络节点，标记为 1 到 n。
//
// 给你一个列表 times，表示信号经过 有向 边的传递时间。 times[i] = (u_i, v_i, w_i)，其中 u_i 是源节点，v_i 是目标节点， w_i 是一个信号从源节点传递到目标节点的时间。
//
// 现在，从某个节点 K 发出一个信号。需要多久才能使所有节点都收到信号？如果不能使所有节点收到信号，返回 -1 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：times = [[2,1,1],[2,3,1],[3,4,1]], n = 4, k = 2
// 输出：2
//
// 示例 2：
//
// 输入：times = [[1,2,1]], n = 2, k = 1
// 输出：1
//
// 示例 3：
//
// 输入：times = [[1,2,1]], n = 2, k = 2
// 输出：-1
//
// 提示：
//
// - 1 <= k <= n <= 100
//
// - 1 <= times.length <= 6000
//
// - times[i].length == 3
//
// - 1 <= u_i, v_i <= n
//
// - u_i != v_i
//
// - 0 <= w_i <= 100
//
// - 所有 (u_i, v_i) 对都 互不相同（即，不含重复边）
//
// 【算法思路】
// 使用邻接表 g 存储有向带权边，并用小根堆（优先队列）维护候选二元组 (距离 d, 节点 u)。
// 每次从堆顶弹出当前距离最小的节点 (d, u)：若 d > dist[u] 说明该记录已被更短路径覆盖过，直接跳过；否则遍历 u 的邻接边 (v, w) 尝试松弛 dist[v] 并将新状态入堆。
// 所有可达节点松弛完毕后，返回 dist 中的最大值；若仍包含无穷大 inf 则返回 -1。
//
// 【图示推演】
// times = [[2,1,1],[2,3,1],[3,4,1]], n = 4, k = 2 (0-based 起点为 1)
// pq = [(0, 1)], dist = [inf, 0, inf, inf]
// 弹出 (0, 1) -> 松弛节点 0(d=1)、节点 2(d=1) 入堆: pq = [(1, 0), (1, 2)]
// 弹出 (1, 0) -> 无出边; 弹出 (1, 2) -> 松弛节点 3(d=2) 入堆: pq = [(2, 3)]
// 弹出 (2, 3) -> 结束 -> max(dist) = 2
//
// 【复杂度分析】
// 时间复杂度 O(m log m + n)，空间复杂度 O(n + m)，其中 n 为节点数，m 为边数。
// ============================================================================
// clang-format on

class Solution {
public:
    int networkDelayTime(vector<vector<int>>& times, int n, int k) {
        const int inf = 1 << 29;
        using pii = pair<int, int>;
        vector<vector<pii>> g(n);
        for (auto& edge : times) {
            g[edge[0] - 1].emplace_back(edge[1] - 1, edge[2]);
        }

        vector<int> dist(n, inf);
        dist[k - 1] = 0;
        priority_queue<pii, vector<pii>, greater<>> pq;
        pq.emplace(0, k - 1);

        while (!pq.empty()) {
            auto [d, u] = pq.top();
            pq.pop();
            // 跳过堆中已过时的较长距离记录，避免重复扩展
            if (d > dist[u]) {
                continue;
            }
            for (auto& [v, w] : g[u]) {
                // 若经由 u 到达 v 更近，更新 dist[v] 并推入小根堆
                if (dist[v] > dist[u] + w) {
                    dist[v] = dist[u] + w;
                    pq.emplace(dist[v], v);
                }
            }
        }

        // 所有节点中最晚收到信号的时间即最短路最大值
        int ans = ranges::max(dist);
        return ans == inf ? -1 : ans;
    }
};
