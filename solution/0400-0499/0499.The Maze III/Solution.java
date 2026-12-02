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
    public String findShortestWay(int[][] maze, int[] ball, int[] hole) {
        int m = maze.length;
        int n = maze[0].length;
        int r = ball[0], c = ball[1];
        int rh = hole[0], ch = hole[1];
        Deque<int[]> q = new LinkedList<>();
        q.offer(new int[] {r, c});
        int[][] dist = new int[m][n];
        for (int i = 0; i < m; ++i) {
            Arrays.fill(dist[i], Integer.MAX_VALUE);
        }
        dist[r][c] = 0;
        String[][] path = new String[m][n];
        path[r][c] = "";
        int[][] dirs = {{-1, 0, 'u'}, {1, 0, 'd'}, {0, -1, 'l'}, {0, 1, 'r'}};
        while (!q.isEmpty()) {
            int[] p = q.poll();
            int i = p[0], j = p[1];
            for (int[] dir : dirs) {
                int a = dir[0], b = dir[1];
                String d = String.valueOf((char) (dir[2]));
                int x = i, y = j;
                int step = dist[i][j];
                while (x + a >= 0 && x + a < m && y + b >= 0 && y + b < n && maze[x + a][y + b] == 0
                    // 滚动过程中只要抵达洞口坐标 (rh, ch) 立即停止
                    && (x != rh || y != ch)) {
                    x += a;
                    y += b;
                    ++step;
                }
                // 比较步数及字符串字典序，满足更优条件时执行松弛
                if (dist[x][y] > step
                    || (dist[x][y] == step && (path[i][j] + d).compareTo(path[x][y]) < 0)) {
                    dist[x][y] = step;
                    path[x][y] = path[i][j] + d;
                    // 仅对非洞口的停靠点继续入队搜索
                    if (x != rh || y != ch) {
                        q.offer(new int[] {x, y});
                    }
                }
            }
        }
        return path[rh][ch] == null ? "impossible" : path[rh][ch];
    }
}