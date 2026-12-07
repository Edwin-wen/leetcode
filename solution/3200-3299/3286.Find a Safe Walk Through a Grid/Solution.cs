// ============================================================================
// 3286. 穿越网格图的安全路径 - 方法一：BFS 最短路
// 【算法思路】
// 经过值为 1 的格子消耗 1 点健康值，经过值为 0 的格子不消耗。要以正健康值到达终点，等价于起点 (0, 0) 到终点 (m - 1, n - 1) 的最小健康值消耗严格小于 health。
// 定义 dist[i][j] 表示到达 (i, j) 的最小消耗，初始 dist[0][0] = grid[0][0]，使用队列 BFS（SPFA 松弛）：每当从 (x, y) 走到相邻格 (nx, ny) 能得到更小的消耗时，更新 dist[nx][ny] 并入队，最终判断 dist[m - 1][n - 1] < health。
// 【图示推演】
// 示例: grid = [[1,1,1],[1,0,1],[1,1,1]], health = 5
// 起点 (0,0) 消耗 1 -> 经 (0,1)(耗2) -> (1,1)(耗2) -> (1,2)(耗3) -> (2,2)(耗4)
// 最小消耗 dist[2][2] = 4 < health(5) -> 返回 true
// 【复杂度分析】
// 时间复杂度 O(mn)，空间复杂度 O(mn)，其中 m、n 为网格行数和列数。
// ============================================================================

public class Solution {
    public bool FindSafeWalk(IList<IList<int>> grid, int health) {
        int m = grid.Count;
        int n = grid[0].Count;
        int inf = int.MaxValue / 2;

        // dist[i, j] 记录到达 (i, j) 的最小健康值消耗
        int[,] dist = new int[m, n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dist[i, j] = inf;
            }
        }

        dist[0, 0] = grid[0][0];

        var q = new Queue<(int x, int y)>();
        q.Enqueue((0, 0));

        int[] dirs = new int[] { -1, 0, 1, 0, -1 };

        while (q.Count > 0) {
            var (x, y) = q.Dequeue();

            for (int i = 0; i < 4; i++) {
                int nx = x + dirs[i];
                int ny = y + dirs[i + 1];

                if (nx >= 0 && nx < m && ny >= 0 && ny < n) {
                    int newCost = dist[x, y] + grid[nx][ny];
                    // 发现更小消耗路径时更新 dist 并重新入队松弛
                    if (newCost < dist[nx, ny]) {
                        dist[nx, ny] = newCost;
                        q.Enqueue((nx, ny));
                    }
                }
            }
        }

        // 判断终点最小消耗是否严格小于初始健康值
        return dist[m - 1, n - 1] < health;
    }
}