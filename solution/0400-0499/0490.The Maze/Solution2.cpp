// clang-format off
// ============================================================================
// 490. 迷宫 - 方法二：广度优先搜索（BFS）
//
// 【算法思路】
// 与 DFS 相同，仅将「停靠点」视作图中的节点。将起点加入队列并标记已访问，每次出队后向四个方向一直滚动到墙前。
// 若某个方向滚动停下后恰好到达 destination 可立即返回 true；否则若该停靠点尚未访问，则标记并入队继续扩展。
//
// 【图示推演】
// 队列初始：[start]，vis[start] = true
// 出队 (i, j) -> 枚举 4 个方向沿空地滚动至墙前停靠点 (x, y)
// 若 (x, y) == destination -> 提前返回 true
// 否则若 !vis[x][y] -> 标记 vis[x][y]=true 并入队；队列空仍未到则返回 false
//
// 【复杂度分析】
// 时间复杂度 O(mn(m + n))，空间复杂度 O(mn)。
// ============================================================================
// clang-format on

class Solution {
public:
    bool hasPath(vector<vector<int>>& maze, vector<int>& start, vector<int>& destination) {
        int m = maze.size();
        int n = maze[0].size();
        queue<vector<int>> q{{start}};
        vector<vector<bool>> vis(m, vector<bool>(n));
        vis[start[0]][start[1]] = true;
        vector<int> dirs = {-1, 0, 1, 0, -1};
        while (!q.empty()) {
            auto p = q.front();
            q.pop();
            int i = p[0], j = p[1];
            for (int k = 0; k < 4; ++k) {
                int x = i, y = j;
                int a = dirs[k], b = dirs[k + 1];
                // 沿四向之一持续滚动到撞墙前的最后一格空地
                while (x + a >= 0 && x + a < m && y + b >= 0 && y + b < n && maze[x + a][y + b] == 0) {
                    x += a;
                    y += b;
                }
                // 停靠点恰为终点时可提前确认可达并返回
                if (x == destination[0] && y == destination[1]) return 1;
                if (!vis[x][y]) {
                    vis[x][y] = true;
                    // 未访问的新停靠点入队等待后续扩展
                    q.push({x, y});
                }
            }
        }
        return 0;
    }
};