// clang-format off
// ============================================================================
// 505. 迷宫 II - 方法一：BFS 最短路松弛
//
// 【算法思路】
// 球只能停在撞墙前的位置，因此图中的边代表一次连续滚动，权重为该次滚动经过的空地步数。
// 维护 dist[i][j] 记录从起点到达停靠点 (i, j) 的最短距离（初值设为无穷大，dist[si][sj] = 0）。BFS 出队后向四个方向一直滚到撞墙，记录滚动步数 k，若 k < dist[x][y] 则松弛更新并将 (x, y) 入队。
//
// 【图示推演】
// 以起点 (0, 4) 出发：
// dist[0][4] = 0，入队 [(0,4)]
// 向左滚 1 步停在 (0,3)：k=1 < dist[0][3](inf) -> 更新 dist[0][3]=1 并入队
// 后续若从另一路径以更短累计距离 k' 再次停在某点，仍会松弛更新 dist 并重新入队
//
// 【复杂度分析】
// 时间复杂度 O(mn * max(m, n))，空间复杂度 O(mn)。
// ============================================================================
// clang-format on

class Solution {
public:
    int shortestDistance(vector<vector<int>>& maze, vector<int>& start, vector<int>& destination) {
        int m = maze.size(), n = maze[0].size();
        int dist[m][n];
        // 初始化所有位置的最短停靠距离为无穷大 0x3f3f3f3f
        memset(dist, 0x3f, sizeof(dist));
        int si = start[0], sj = start[1];
        int di = destination[0], dj = destination[1];
        dist[si][sj] = 0;
        queue<pair<int, int>> q;
        q.emplace(si, sj);
        int dirs[5] = {-1, 0, 1, 0, -1};
        while (!q.empty()) {
            auto [i, j] = q.front();
            q.pop();
            for (int d = 0; d < 4; ++d) {
                int x = i, y = j, k = dist[i][j];
                int a = dirs[d], b = dirs[d + 1];
                // 沿当前方向滚动到底并累计经过的步数 k
                while (x + a >= 0 && x + a < m && y + b >= 0 && y + b < n && maze[x + a][y + b] == 0) {
                    x += a;
                    y += b;
                    ++k;
                }
                // 若找到更短的停靠距离，松弛更新 dist[x][y] 并重新入队
                if (k < dist[x][y]) {
                    dist[x][y] = k;
                    q.emplace(x, y);
                }
            }
        }
        return dist[di][dj] == 0x3f3f3f3f ? -1 : dist[di][dj];
    }
};