// clang-format off
// ============================================================================
// 3807. 修复边以遍历图的最小成本 - 方法一：二分查找 + BFS
// 【算法思路】
// 预算 money 越大，可修复的边越多，从 0 到 n - 1 的最短边数越容易不超过 k，可行性具备单调性。
// 最小可行成本必然等于某条边的修复权值，因此先将 edges 按边权升序排序，再对边下标进行二分查找。
// 对每个二分中点 mid，用前 mid + 1 条边建图并执行按层 BFS，判断 0 到 n - 1 的最少边数是否不超过 k。
// 【图示推演】
// 示例：n = 3, edges = [[0,1,10],[1,2,10],[0,2,100]], k = 1
// 按权值排序：edges[0]=(0,1,10), edges[1]=(1,2,10), edges[2]=(0,2,100)
// 二分过程 [l=0, r=2]：
//   mid=1 (cost=10): 仅含边 0-1-2，0->2 最短路 2 > k=1 -> 不可行，l = 2
//   结束 l=r=2，验证 check(2) (cost=100): 含边 0-2，0->2 最短路 1 <= 1 -> 可行
// 返回 edges[2][2] = 100
// 【复杂度分析】
// 时间复杂度：O((m + n) log m)，空间复杂度：O(m + n)，其中 n 为节点数，m 为边数。
// ============================================================================
// clang-format on

class Solution {
public:
    int minCost(int n, vector<vector<int>>& edges, int k) {
        // 将所有边按修复成本升序排序，为后续二分边界做准备
        sort(edges.begin(), edges.end(),
            [](const vector<int>& a, const vector<int>& b) {
                return a[2] < b[2];
            });

        auto check = [&](int idx) -> bool {
            vector<vector<int>> g(n);
            // 仅保留下标 0..idx 的边构建当前预算下的无向邻接表
            for (int i = 0; i <= idx; ++i) {
                int u = edges[i][0], v = edges[i][1];
                g[u].push_back(v);
                g[v].push_back(u);
            }

            vector<int> q;
            q.push_back(0);
            vector<char> vis(n, 0);
            vis[0] = 1;

            int dist = 0;
            while (!q.empty()) {
                vector<int> nq;
                for (int u : q) {
                    if (u == n - 1) {
                        // 首次到达终点 n - 1 时的层数 dist 即为最少边数，判断是否不超过 k
                        return dist <= k;
                    }
                    for (int v : g[u]) {
                        if (!vis[v]) {
                            vis[v] = 1;
                            nq.push_back(v);
                        }
                    }
                }
                q.swap(nq);
                ++dist;
            }
            return false;
        };

        int m = edges.size();
        int l = 0, r = m - 1;
        while (l < r) {
            // 二分查找满足连通且步数不超过 k 的最小边下标
            int mid = (l + r) >> 1;
            if (check(mid)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        // 最终再校验左端点 l 是否可行，不可行则返回 -1
        return check(l) ? edges[l][2] : -1;
    }
};
