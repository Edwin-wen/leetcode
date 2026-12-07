// clang-format off
// ============================================================================
// 505. 迷宫 II - 方法一：BFS 最短路松弛
//
// 【题目描述】
// 迷宫中有一个球，它有空地 (表示为 0) 和墙 (表示为 1)。球可以向上、向下、向左或向右滚过空地，但直到撞上墙之前它都不会停止滚动。当球停止时，它才可以选择下一个滚动方向。
//
// 给定 m × n 的迷宫(maze)，球的起始位置 (start = [start_row, start_col]) 和目的地 (destination = [destination_row, destination_col])，返回球在目的地 (destination) 停止的最短距离。如果球不能在目的地 (destination) 停止，返回 -1。
//
// 距离是指球从起始位置 ( 不包括 ) 到终点 ( 包括 ) 所经过的空地数。
//
// 你可以假设迷宫的边界都是墙 ( 见例子 )。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: maze = [[0,0,1,0,0],[0,0,0,0,0],[0,0,0,1,0],[1,1,0,1,1],[0,0,0,0,0]], start = [0,4], destination = [4,4]
// 输出: 12
// 解析: 一条最短路径 : left -> down -> left -> down -> right -> down -> right。
// 总距离为 1 + 1 + 3 + 1 + 2 + 2 + 2 = 12。
//
// 示例 2:
//
// [图示见题面]
//
// 输入: maze = [[0,0,1,0,0],[0,0,0,0,0],[0,0,0,1,0],[1,1,0,1,1],[0,0,0,0,0]], start = [0,4], destination = [3,2]
// 输出: -1
// 解析: 球不可能在目的地停下来。注意，你可以经过目的地，但不能在那里停下来。
//
// 示例 3:
//
// 输入: maze = [[0,0,0,0,0],[1,1,0,0,1],[0,0,0,0,0],[0,1,0,0,1],[0,1,0,0,0]], start = [4,3], destination = [0,1]
// 输出: -1
//
// 注意:
//
// - m == maze.length
//
// - n == maze[i].length
//
// - 1 <= m, n <= 100
//
// - maze[i][j] 是 0 或 1.
//
// - start.length == 2
//
// - destination.length == 2
//
// - 0 <= start_row, destination_row < m
//
// - 0 <= start_col, destination_col < n
//
// - 球和目的地都存在于一个空地中，它们最初不会处于相同的位置。
//
// -
//
// 迷宫至少包含两个空地。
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