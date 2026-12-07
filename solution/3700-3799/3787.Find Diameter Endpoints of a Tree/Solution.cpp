// clang-format off
// ============================================================================
// 3787. 查找树的直径端点 - 方法一：BFS
// 【算法思路】
// 利用树的直径性质：从任意节点（如节点 0）出发 BFS 找到最远节点 a，则 a 必为某条直径的一个端点；再从 a 出发 BFS 找到最远节点 b 及距离数组 dist1，则 a 到 b 为一条直径，直径长度 d = dist1[b]。
// 最后从 b 出发做第三次 BFS 得到距离数组 dist2。
// 任意节点 i 是某条直径的端点，当且仅当它到 a 或到 b 的距离等于直径长度 d（即 dist1[i] == d 或 dist2[i] == d）。
// 【图示推演】
// 以 n = 7, edges = [[0,1],[1,2],[2,3],[3,4],[3,5],[1,6]] 为例：
// 第 1 次 BFS(0) -> 最远点 a = 4（或 5）
// 第 2 次 BFS(4) -> 最远点 b = 0（或 6），直径 d = 4，dist1[0]=dist1[6]=4
// 第 3 次 BFS(0) -> dist2[4]=dist2[5]=4
// 满足 dist1[i]==4 或 dist2[i]==4 的节点为 {0, 4, 5, 6} -> 「1000111」
// 【复杂度分析】
// 时间复杂度：O(n)，建图和三次 BFS 均只遍历每个节点和每条边常数次。
// 空间复杂度：O(n)，用于存储邻接表、队列和距离数组。
// ============================================================================
// clang-format on

class Solution {
public:
    string findSpecialNodes(int n, vector<vector<int>>& edges) {
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }

        // BFS 返回从 start 出发的最远节点以及到各点的距离数组
        auto bfs = [&](int start) -> pair<int, vector<int>> {
            vector<int> dist(n, -1);
            dist[start] = 0;
            deque<int> q;
            q.push_back(start);
            int far = start;
            while (!q.empty()) {
                int u = q.front();
                q.pop_front();
                if (dist[u] > dist[far]) {
                    far = u;
                }
                for (int v : g[u]) {
                    if (dist[v] == -1) {
                        dist[v] = dist[u] + 1;
                        q.push_back(v);
                    }
                }
            }
            return {far, dist};
        };

        // 三次 BFS：先找直径两端点 a、b，再分别求出到 a 和 b 的距离
        auto [a, _0] = bfs(0);
        auto [b, dist1] = bfs(a);
        auto [_1, dist2] = bfs(b);
        int d = dist1[b];

        string ans(n, '0');
        for (int i = 0; i < n; i++) {
            // 到直径任一端点距离等于直径长度 d 的节点均为特殊节点
            if (dist1[i] == d || dist2[i] == d) {
                ans[i] = '1';
            }
        }
        return ans;
    }
};
