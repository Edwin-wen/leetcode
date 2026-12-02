// clang-format off
// ============================================================================
// 2493. 将节点分成尽可能多的组 - 方法一：枚举起点 + BFS 分层检验
// 【算法思路】
// 相邻节点所属组号之差必须恰好为 1，因此每个连通分量必须为二分图（不能存在奇环），且单个连通分量的最大分组数等于以该分量内某个节点为起点进行 BFS 所能达到的最大层数。
// 枚举每个节点 i ∈ [0, n-1] 作为第 1 组起点进行 BFS：记录各节点层号 dist，同时记录该连通分量中的最小节点编号 root 作为代表元。
// 若遇到已访问的邻居 b 且 |dist[b] - dist[a]| != 1，说明存在奇环无法分组，直接返回 -1；否则用本次 BFS 最大深度 mx 更新 d[root]，最终累加所有连通分量的 d[root]。
// 【图示推演】
// 示例: n = 6, edges = [[1,2],[1,4],[1,5],[2,6],[2,3],[4,6]]
// 以 5 (下标 4) 为起点 BFS:
//   第 1 组: {5}
//   第 2 组: {1}
//   第 3 组: {2, 4}
//   第 4 组: {3, 6} -> 最大深度 mx = 4, 连通块最小节点 root = 0 -> d[0] = 4
// 所有边均满足层差为 1，最终返回 4。
// 【复杂度分析】
// 时间复杂度：O(n * (n + m))，其中 n 为节点数，m 为边数，对每个起点执行一次 BFS。
// 空间复杂度：O(n + m)，邻接表、队列与距离数组占用 O(n + m) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int magnificentSets(int n, vector<vector<int>>& edges) {
        vector<int> g[n];
        for (auto& e : edges) {
            int a = e[0] - 1, b = e[1] - 1;
            g[a].push_back(b);
            g[b].push_back(a);
        }
        vector<int> d(n);
        for (int i = 0; i < n; ++i) {
            queue<int> q{{i}};
            vector<int> dist(n);
            dist[i] = 1;
            int mx = 1;
            int root = i;
            while (q.size()) {
                int a = q.front();
                q.pop();
                // 用连通分量中的最小节点编号作为该分量的代表 root
                root = min(root, a);
                for (int b : g[a]) {
                    if (dist[b] == 0) {
                        dist[b] = dist[a] + 1;
                        mx = max(mx, dist[b]);
                        q.push(b);
                    // 相邻节点层号差不为 1，说明存在奇环，无法合法分组
                    } else if (abs(dist[b] - dist[a]) != 1) {
                        return -1;
                    }
                }
            }
            // 更新该连通分量所能达到的最大分组数
            d[root] = max(d[root], mx);
        }
        return accumulate(d.begin(), d.end(), 0);
    }
};