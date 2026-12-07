// clang-format off
// ============================================================================
// 499. 迷宫 III - 方法一：广度优先搜索（最短距离 + 最小字典序路径）
//
// 【题目描述】
// 由空地和墙组成的迷宫中有一个球。球可以向上（u）下（d）左（l）右（r）四个方向滚动，但在遇到墙壁前不会停止滚动。当球停下时，可以选择下一个方向（必须与上一个选择的方向不同）。迷宫中还有一个洞，当球运动经过洞时，就会掉进洞里。
//
// 给定球的起始位置，目的地和迷宫，找出让球以最短距离掉进洞里的路径。 距离的定义是球从起始位置（不包括）到目的地（包括）经过的空地个数。通过'u', 'd', 'l' 和 'r'输出球的移动方向。 由于可能有多条最短路径， 请输出字典序最小的路径。如果球无法进入洞，输出"impossible"。
//
// 迷宫由一个0和1的二维数组表示。 1表示墙壁，0表示空地。你可以假定迷宫的边缘都是墙壁。起始位置和目的地的坐标通过行号和列号给出。
//
// 示例1:
//
// 输入 1: 迷宫由以下二维数组表示
//
// 0 0 0 0 0
// 1 1 0 0 1
// 0 0 0 0 0
// 0 1 0 0 1
// 0 1 0 0 0
//
// 输入 2: 球的初始位置 (rowBall, colBall) = (4, 3)
// 输入 3: 洞的位置 (rowHole, colHole) = (0, 1)
//
// 输出: "lul"
//
// 解析: 有两条让球进洞的最短路径。
// 第一条路径是 左 -> 上 -> 左, 记为 "lul".
// 第二条路径是 上 -> 左, 记为 'ul'.
// 两条路径都具有最短距离6, 但'l' < 'u'，故第一条路径字典序更小。因此输出"lul"。
// [图示见题面]
//
// 示例 2:
//
// 输入 1: 迷宫由以下二维数组表示
//
// 0 0 0 0 0
// 1 1 0 0 1
// 0 0 0 0 0
// 0 1 0 0 1
// 0 1 0 0 0
//
// 输入 2: 球的初始位置 (rowBall, colBall) = (4, 3)
// 输入 3: 洞的位置 (rowHole, colHole) = (3, 0)
//
// 输出: "impossible"
//
// 示例: 球无法到达洞。
// [图示见题面]
//
// 示例 3：
//
// 输入：maze = [[0,0,0,0,0,0,0],[0,0,1,0,0,1,0],[0,0,0,0,1,0,0],[0,0,0,0,0,0,1]], ball = [0,4], hole = [3,5]
// 输出："dldr"
//
// 提示：
//
// - m == maze.length
//
// - n == maze[i].length
//
// - 1 <= m, n <= 100
//
// - maze[i][j] is 0 or 1.
//
// - ball.length == 2
//
// - hole.length == 2
//
// - 0 <= ball_row, hole_row <= m
//
// - 0 <= ball_col, hole_col <= n
//
// - 球和洞都存在于一个空地中，它们最初不会处于同一位置。
//
// - 迷宫中至少有 2 个空地。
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