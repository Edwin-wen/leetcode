// clang-format off
// ============================================================================
// 1263. 推箱子 - 方法一：双端队列 + 0-1 BFS
//
// 【算法思路】
// 将 (玩家位置, 箱子位置) 压缩为一维坐标对 (f(si, sj), f(bi, bj)) 作为图中的状态节点，目标是用最少的「推动次数」使箱子到达 'T'。
// 玩家在空地上自由移动不消耗推箱次数（边权为 0），当玩家走入箱子当前格并将箱子沿同方向推进一格时消耗 1 次推动（边权为 1）。
// 采用 0-1 BFS（双端队列）：边权为 0 的新状态压入队头，边权为 1 的新状态压入队尾，配合二维布尔数组 vis 去重，首次出队且箱子位于 'T' 时的推动次数 d 即为最优解。
//
// 【图示推演】
// 初始状态 (S, B, d=0) 入队
// 玩家普通移动 (sx, sy) != (bi, bj): 代价 0 -> (S', B, d) 从队头入队
// 玩家推动箱子 (sx, sy) == (bi, bj) 且 (bx, by) 可达: 代价 1 -> (B, B', d+1) 从队尾入队
// 首次弹出 grid[bi][bj] == 'T' 即返回最少推箱次数 d
//
// 【复杂度分析】
// 时间复杂度：O(m^2 * n^2)，状态总数为 (m * n)^2，每个状态最多入队出队一次。
// 空间复杂度：O(m^2 * n^2)，用于存储访问标记数组 vis 与双端队列。
// ============================================================================
// clang-format on

class Solution {
    private int m;
    private int n;
    private char[][] grid;

    public int minPushBox(char[][] grid) {
        m = grid.length;
        n = grid[0].length;
        this.grid = grid;
        int si = 0, sj = 0, bi = 0, bj = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 'S') {
                    si = i;
                    sj = j;
                } else if (grid[i][j] == 'B') {
                    bi = i;
                    bj = j;
                }
            }
        }
        int[] dirs = {-1, 0, 1, 0, -1};
        Deque<int[]> q = new ArrayDeque<>();
        boolean[][] vis = new boolean[m * n][m * n];
        q.offer(new int[] {f(si, sj), f(bi, bj), 0});
        vis[f(si, sj)][f(bi, bj)] = true;
        while (!q.isEmpty()) {
            var p = q.poll();
            int d = p[2];
            bi = p[1] / n;
            bj = p[1] % n;
            // 箱子到达目标位置 'T'，0-1 BFS 保证此时 d 为最小推次
            if (grid[bi][bj] == 'T') {
                return d;
            }
            si = p[0] / n;
            sj = p[0] % n;
            for (int k = 0; k < 4; ++k) {
                int sx = si + dirs[k], sy = sj + dirs[k + 1];
                if (!check(sx, sy)) {
                    continue;
                }
                if (sx == bi && sy == bj) {
                    int bx = bi + dirs[k], by = bj + dirs[k + 1];
                    if (!check(bx, by) || vis[f(sx, sy)][f(bx, by)]) {
                        continue;
                    }
                    vis[f(sx, sy)][f(bx, by)] = true;
                    // 推动箱子（边权 1），状态加入队尾
                    q.offer(new int[] {f(sx, sy), f(bx, by), d + 1});
                } else if (!vis[f(sx, sy)][f(bi, bj)]) {
                    vis[f(sx, sy)][f(bi, bj)] = true;
                    // 玩家单独移动（边权 0），状态加入队头
                    q.offerFirst(new int[] {f(sx, sy), f(bi, bj), d});
                }
            }
        }
        return -1;
    }

    private int f(int i, int j) {
        return i * n + j;
    }

    private boolean check(int i, int j) {
        return i >= 0 && i < m && j >= 0 && j < n && grid[i][j] != '#';
    }
}