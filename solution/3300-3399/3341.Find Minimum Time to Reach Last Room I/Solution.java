// clang-format off
// ============================================================================
// 3341. 到达最后一个房间的最少时间 I - 方法一：Dijkstra 最短路
// 【算法思路】
// 从 (0, 0) 出发，移动到相邻房间 (x, y) 时必须等到 moveTime[x][y] 时刻之后，再花费 1 秒到达，因此到达时刻为 max(dist[i][j], moveTime[x][y]) + 1。
// 由于到达时间单调非负递增，可用小根堆优化的 Dijkstra 算法求单源最短到达时间。
// 每次弹出当前到达时间最小的房间 (d, i, j)，若为终点 (n-1, m-1) 直接返回 d；若 d > dist[i][j] 说明为过时状态直接跳过；否则向四个方向松弛更新。
// 【图示推演】
// 示例：moveTime = [[0,4],[4,4]]
// 起点 (0,0) 入堆：d=0
// 扩展 (0,0) -> (1,0): max(0,4)+1=5；(0,1): max(0,4)+1=5
// 弹出 (1,0), d=5 -> 扩展 (1,1): max(5,4)+1=6
// 弹出终点 (1,1), d=6 -> 返回 6
// 【复杂度分析】
// 时间复杂度：O(nm log(nm))，每个格子最多松弛 4 次，堆操作耗时 O(log(nm))。
// 空间复杂度：O(nm)，存储最短时间数组 dist 与优先队列 pq。
// ============================================================================
// clang-format on

class Solution {
    public int minTimeToReach(int[][] moveTime) {
        int n = moveTime.length;
        int m = moveTime[0].length;
        int[][] dist = new int[n][m];
        for (var row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        dist[0][0] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[] {0, 0, 0});
        int[] dirs = {-1, 0, 1, 0, -1};
        while (true) {
            int[] p = pq.poll();
            int d = p[0], i = p[1], j = p[2];

            // 小根堆首次弹出终点，即为最短到达时间
            if (i == n - 1 && j == m - 1) {
                return d;
            }
            // 跳过已过时的堆中旧状态
            if (d > dist[i][j]) {
                continue;
            }

            for (int k = 0; k < 4; k++) {
                int x = i + dirs[k];
                int y = j + dirs[k + 1];
                if (x >= 0 && x < n && y >= 0 && y < m) {
                    // 需等到 moveTime[x][y] 开启后再花 1 秒移动
                    int t = Math.max(moveTime[x][y], dist[i][j]) + 1;
                    if (dist[x][y] > t) {
                        // 找到更早到达 (x, y) 的路径，松弛更新并入堆
                        dist[x][y] = t;
                        pq.offer(new int[] {t, x, y});
                    }
                }
            }
        }
    }
}
