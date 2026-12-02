// clang-format off
// ============================================================================
// 1559. 二维网格图中探测环 - 方法一：BFS
// 【算法思路】
// 1. 遍历网格中每个未访问的格子作为起点，对其所在的同字符连通块进行广度优先搜索（BFS）。
// 2. 队列中同时记录当前坐标 (x, y) 及其父节点坐标 (px, py)，避免立刻走回上一步的格子形成假环。
// 3. 若当前格子的同字符邻居不是父节点且已被访问过，说明连通块中存在长度 >= 4 的环，直接返回 true。
// 【图示推演】
// 以 2x2 同字符块 a-a ╱ a-a 为例：
//   起点 (0,0) 入队，父 (-1,-1)，vis[0][0]=true
//   扩展出 (0,1) 父 (0,0) 与 (1,0) 父 (0,0)，均标记已访问
//   扩展 (0,1) 得 (1,1) 父 (0,1)，标记已访问
//   扩展 (1,0) 时访问邻居 (1,1)：非父节点且已访问 -> 探测到环，返回 true
// 【复杂度分析】
// 时间复杂度：O(mn)，空间复杂度：O(mn)，其中 m 和 n 分别为网格的行数和列数。
// ============================================================================
// clang-format on

class Solution {
public:
    bool containsCycle(vector<vector<char>>& grid) {
        int m = grid.size(), n = grid[0].size();
        vector<vector<bool>> vis(m, vector<bool>(n));
        const vector<int> dirs = {-1, 0, 1, 0, -1};

        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (!vis[i][j]) {
                    queue<array<int, 4>> q;
                    // 起点入队，携带父节点坐标 (-1, -1)
                    q.push({i, j, -1, -1});
                    vis[i][j] = true;

                    while (!q.empty()) {
                        auto p = q.front();
                        q.pop();
                        int x = p[0], y = p[1], px = p[2], py = p[3];

                        for (int k = 0; k < 4; ++k) {
                            int nx = x + dirs[k], ny = y + dirs[k + 1];
                            if (nx >= 0 && nx < m && ny >= 0 && ny < n) {
                                // 跳过不同字符的邻居以及直接走回父节点的方向
                                if (grid[nx][ny] != grid[x][y] || (nx == px && ny == py)) {
                                    continue;
                                }
                                // 非父节点且已访问，说明在同字符连通块中形成环
                                if (vis[nx][ny]) {
                                    return true;
                                }
                                q.push({nx, ny, x, y});
                                vis[nx][ny] = true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
};
