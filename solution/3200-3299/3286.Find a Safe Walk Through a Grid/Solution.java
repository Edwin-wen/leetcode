// clang-format off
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
// clang-format on

class Solution {
    public boolean findSafeWalk(List<List<Integer>> grid, int health) {
        int m = grid.size();
        int n = grid.get(0).size();
        // dist[i][j] 记录到达 (i, j) 的最小健康值消耗
        int[][] dist = new int[m][n];
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        dist[0][0] = grid.get(0).get(0);
        Deque<int[]> q = new ArrayDeque<>();
        q.offer(new int[] {0, 0});
        final int[] dirs = {-1, 0, 1, 0, -1};
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int x = curr[0], y = curr[1];
            for (int i = 0; i < 4; i++) {
                int nx = x + dirs[i];
                int ny = y + dirs[i + 1];
                // 若经由 (x, y) 到达邻格消耗更小，则松弛并入队
                if (nx >= 0 && nx < m && ny >= 0 && ny < n
                    && dist[nx][ny] > dist[x][y] + grid.get(nx).get(ny)) {
                    dist[nx][ny] = dist[x][y] + grid.get(nx).get(ny);
                    q.offer(new int[] {nx, ny});
                }
            }
        }
        // 判断终点最小消耗是否严格小于 health
        return dist[m - 1][n - 1] < health;
    }
}
