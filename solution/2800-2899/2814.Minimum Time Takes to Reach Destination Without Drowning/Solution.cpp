// clang-format off
// ============================================================================
// 2814. 避免淹死并到达目的地的最短时间 - 方法一：两次 BFS
//
// 【算法思路】
// 第一次多源 BFS：将所有初始水域 '*' 入队，向空地 '.' 与起点 'S' 扩散，计算出每个格子被洪水淹没的最早时刻 g[i][j]（终点 'D' 不会被淹，保持无穷大）。
// 第二次单源 BFS：从起点 'S' 出发，按层推进时间 t；若某格为终点 'D' 则直接返回当前时刻 t。
// 扩展邻格 (x, y) 时，仅当其为空地或终点、未访问过、且满足 g[x][y] > t + 1（人到达时水尚未淹到）才允许入队。
//
// 【图示推演】
// land = [[D, ., *], [., ., .], [., S, .]]
// 第一次 BFS 得被淹时刻 g:
//   [inf, 1, 0]
//   [  3, 2, 1]
//   [  4, 3, 2]
// 第二次 BFS 从 S(2,1) 出发: (2,1)t=0 -> (2,0)t=1 -> (1,0)t=2 -> D(0,0)t=3
// 沿途均满足 t < g[i][j]，最短时间为 3
//
// 【复杂度分析】
// 时间复杂度 O(mn)，空间复杂度 O(mn)，其中 m, n 分别为网格的行数和列数。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumSeconds(vector<vector<string>>& land) {
        int m = land.size(), n = land[0].size();
        bool vis[m][n];
        int g[m][n];
        memset(vis, false, sizeof(vis));
        memset(g, 0x3f, sizeof(g));
        queue<pair<int, int>> q;
        int si = 0, sj = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                auto c = land[i][j];
                if (c == "*") {
                    q.emplace(i, j);
                } else if (c == "S") {
                    si = i;
                    sj = j;
                }
            }
        }
        int dirs[5] = {-1, 0, 1, 0, -1};
        for (int t = 0; !q.empty(); ++t) {
            for (int k = q.size(); k; --k) {
                auto [i, j] = q.front();
                q.pop();
                // 多源 BFS 记录每个格子被洪水淹没的最早时刻 t
                g[i][j] = t;
                for (int d = 0; d < 4; ++d) {
                    int x = i + dirs[d], y = j + dirs[d + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n && !vis[x][y]) {
                        bool empty = land[x][y] == ".";
                        bool start = land[x][y] == "S";
                        if (empty || start) {
                            vis[x][y] = true;
                            q.emplace(x, y);
                        }
                    }
                }
            }
        }
        q.emplace(si, sj);
        memset(vis, false, sizeof(vis));
        vis[si][sj] = true;
        for (int t = 0; !q.empty(); ++t) {
            for (int k = q.size(); k; --k) {
                auto [i, j] = q.front();
                q.pop();
                // 第二次 BFS 首次到达终点 D 时即为最短安全时间
                if (land[i][j] == "D") {
                    return t;
                }
                for (int d = 0; d < 4; ++d) {
                    int x = i + dirs[d], y = j + dirs[d + 1];
                    // 仅当到达时刻 t + 1 严格早于该格被淹时刻 g[x][y] 时才可通行
                    if (x >= 0 && x < m && y >= 0 && y < n && !vis[x][y] && g[x][y] > t + 1) {
                        bool empty = land[x][y] == ".";
                        bool dest = land[x][y] == "D";
                        if (empty || dest) {
                            vis[x][y] = true;
                            q.emplace(x, y);
                        }
                    }
                }
            }
        }
        return -1;
    }
};