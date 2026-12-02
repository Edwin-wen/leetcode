// clang-format off
// ============================================================================
// 499. 迷宫 III - 方法一：广度优先搜索（最短距离 + 最小字典序路径）
//
// 【算法思路】
// 与迷宫问题不同，本题球滚动途中若经过洞口 (rh, ch) 会立即掉入停止，且需要同时最小化滚动步数并在步数相同时最小化方向串字典序。
// 使用 BFS（松弛更新）维护到达各停靠格的最短步数 dist[x][y] 与最优方向串 path[x][y]；当发现更短步数或同距离更小字典序路径时更新状态，且未落入洞口才继续入队扩展。
//
// 【图示推演】
// 从 (i, j) 尝试方向 d：(x, y) 持续沿 (a, b) 滚动直到撞墙或遇洞 (x==rh && y==ch)
// 若新步数 step < dist[x][y] 或 (step == dist[x][y] && path[i][j]+d < path[x][y])：
//   更新 dist[x][y] = step, path[x][y] = path[i][j] + d
//   仅当 (x, y) != hole 时才入队；结束时若洞口未更新则返回 「impossible」
//
// 【复杂度分析】
// 时间复杂度 O(mn * max(m, n))（最坏松弛次数受状态最短路约束），空间复杂度 O(mn)。
// ============================================================================
// clang-format on

class Solution {
public:
    string findShortestWay(vector<vector<int>>& maze, vector<int>& ball, vector<int>& hole) {
        int m = maze.size();
        int n = maze[0].size();
        int r = ball[0], c = ball[1];
        int rh = hole[0], ch = hole[1];
        queue<pair<int, int>> q;
        q.push({r, c});
        vector<vector<int>> dist(m, vector<int>(n, INT_MAX));
        dist[r][c] = 0;
        vector<vector<string>> path(m, vector<string>(n, ""));
        vector<vector<int>> dirs = {{-1, 0, 'u'}, {1, 0, 'd'}, {0, -1, 'l'}, {0, 1, 'r'}};
        while (!q.empty()) {
            auto p = q.front();
            q.pop();
            int i = p.first, j = p.second;
            for (auto& dir : dirs) {
                int a = dir[0], b = dir[1];
                char d = (char) dir[2];
                int x = i, y = j;
                int step = dist[i][j];
                // 沿当前方向滚动直到撞墙或恰好经过洞口 (rh, ch)
                while (x + a >= 0 && x + a < m && y + b >= 0 && y + b < n && maze[x + a][y + b] == 0 && (x != rh || y != ch)) {
                    x += a;
                    y += b;
                    ++step;
                }
                // 步数更少或步数相同但方向串字典序更小时松弛更新目标点
                if (dist[x][y] > step || (dist[x][y] == step && (path[i][j] + d < path[x][y]))) {
                    dist[x][y] = step;
                    path[x][y] = path[i][j] + d;
                    // 若停靠点不是洞口，将其入队继续向其他方向滚动
                    if (x != rh || y != ch) q.push({x, y});
                }
            }
        }
        return path[rh][ch] == "" ? "impossible" : path[rh][ch];
    }
};