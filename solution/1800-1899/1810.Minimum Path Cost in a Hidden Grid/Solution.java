// clang-format off
// ============================================================================
// 1810. 隐藏网格下的最小消耗路径 - 方法一：DFS 建图 + 堆优化 Dijkstra
//
// 【算法思路】
// 网格大小不超过 100 x 100，可将起点固定在 200 x 200 画布的中心 (100, 100)，保证探索不会越界。
// 第一步：使用 DFS 结合 master.canMove 和 master.move 遍历所有可达格子，记录每个格子的进入代价 g[x][y] 以及终点坐标，
// 每次递归返回前沿反方向 (k + 2) % 4 移回原位，恢复机器人现场。
// 第二步：若终点可达，则在已知非负权网格图上运行小根堆优化的 Dijkstra 算法，求起点到终点的最小消耗路径。
//
// 【图示推演】
// 起点 (100, 100), g[100][100] = 0
// DFS 探索: 尝试 U/R/D/L -> move 进入记录 g[nx][ny] -> 递归 -> 反向 move 回溯
// 建图完成后运行 Dijkstra:
//   pq 弹出当前最小代价 (w, x, y) -> 到达 target 直接返回 w
//   否则松弛四邻域并入堆。
//
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，DFS 建图 O(mn)，堆优化 Dijkstra 为 O(mn log(mn))。
// 空间复杂度：O(mn)，存储网格代价数组、距离数组及优先队列。
// ============================================================================
// clang-format on

/**
 * // This is the GridMaster's API interface.
 * // You should not implement it, or speculate about its implementation
 * class GridMaster {
 *     boolean canMove(char direction);
 *     int move(char direction);
 *     boolean isTarget();
 * }
 */

class Solution {
    private final int m = 200;
    private final int n = 200;
    private final int inf = Integer.MAX_VALUE / 2;
    private final int[] dirs = {-1, 0, 1, 0, -1};
    private final char[] s = {'U', 'R', 'D', 'L'};
    private int[][] g;
    private int sx = 100, sy = 100;
    private int tx = -1, ty = -1;
    private GridMaster master;

    public int findShortestPath(GridMaster master) {
        this.master = master;
        g = new int[m][n];
        for (var gg : g) {
            Arrays.fill(gg, -1);
        }
        dfs(sx, sy);
        if (tx == -1 && ty == -1) {
            return -1;
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[] {0, sx, sy});
        int[][] dist = new int[m][n];
        for (var gg : dist) {
            Arrays.fill(gg, inf);
        }
        dist[sx][sy] = 0;
        while (!pq.isEmpty()) {
            var p = pq.poll();
            int w = p[0], x = p[1], y = p[2];
            // 小根堆首次弹出终点即为最小消耗路径
            if (x == tx && y == ty) {
                return w;
            }
            if (w > dist[x][y]) {
                continue;
            }
            for (int k = 0; k < 4; ++k) {
                int nx = x + dirs[k], ny = y + dirs[k + 1];
                if (nx >= 0 && nx < m && ny >= 0 && ny < n && g[nx][ny] != -1
                    // 松弛四邻域最短距离并将更优状态入堆
                    && w + g[nx][ny] < dist[nx][ny]) {
                    dist[nx][ny] = w + g[nx][ny];
                    pq.offer(new int[] {dist[nx][ny], nx, ny});
                }
            }
        }
        return -1;
    }

    private void dfs(int x, int y) {
        if (master.isTarget()) {
            tx = x;
            ty = y;
        }
        for (int k = 0; k < 4; ++k) {
            int dx = dirs[k], dy = dirs[k + 1];
            int nx = x + dx, ny = y + dy;
            if (nx >= 0 && nx < m && ny >= 0 && ny < n && g[nx][ny] == -1 && master.canMove(s[k])) {
                // 向方向 k 移动记录消耗，递归后沿反方向回溯恢复位置
                g[nx][ny] = master.move(s[k]);
                dfs(nx, ny);
                master.move(s[(k + 2) % 4]);
            }
        }
    }
}
