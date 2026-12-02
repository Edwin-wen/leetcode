// clang-format off
// ============================================================================
// 317. 离建筑物最近的距离 - 方法一：对每座建筑物分别执行 BFS
//
// 【算法思路】
// 网格中 0 为空地、1 为建筑物、2 为障碍物，要求找到一块能到达全部建筑物且总曼哈顿路径距离之和最小的空地。
// 由于建筑物不可穿越，枚举每个空地去搜所有建筑可能重复大量路径；改为枚举每一座建筑物 (i, j)（总数记为 total），从它出发执行一次 BFS：
// - 每次只能走入尚未在本次 BFS 中访问过的空地 (grid[x][y] == 0)；
// - 将该空地的可达建筑计数 cnt[x][y] 加 1，并将当前步数 d 累加到 dist[x][y] 中。
// 所有建筑物 BFS 完成后，遍历全部空地，仅在 cnt[i][j] == total（能到达全部建筑）的位置中取 dist[i][j] 的最小值；若无符合条件空地则返回 -1。
//
// 【图示推演】
// 示例：grid = [[1,0,2,0,1], [0,0,0,0,0], [0,0,1,0,0]]，total = 3
// 从 (0,0) BFS -> 空地 (1,2) 距离=3, cnt=1
// 从 (0,4) BFS -> 空地 (1,2) 距离+=3 (=6), cnt=2
// 从 (2,2) BFS -> 空地 (1,2) 距离+=1 (=7), cnt=3 == total
// 检查全部 cnt==3 的空地，最小距离和为 7（位于 (1,2)）
//
// 【复杂度分析】
// - 时间复杂度：O(m^2 * n^2)，最多有 O(mn) 座建筑物，每次 BFS 最多遍历 O(mn) 个格子。
// - 空间复杂度：O(mn)，距离和矩阵 dist、可达计数矩阵 cnt、队列及访问标记均占 O(mn)。
// ============================================================================
// clang-format on

class Solution {
    public int shortestDistance(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Deque<int[]> q = new LinkedList<>();
        int total = 0;
        int[][] cnt = new int[m][n];
        int[][] dist = new int[m][n];
        int[] dirs = {-1, 0, 1, 0, -1};
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 1) {
                    // 累加建筑物总数，并对每座建筑重置 vis 进行一次 BFS
                    ++total;
                    q.offer(new int[] {i, j});
                    int d = 0;
                    boolean[][] vis = new boolean[m][n];
                    while (!q.isEmpty()) {
                        ++d;
                        for (int k = q.size(); k > 0; --k) {
                            int[] p = q.poll();
                            for (int l = 0; l < 4; ++l) {
                                int x = p[0] + dirs[l];
                                int y = p[1] + dirs[l + 1];
                                // 走过界内未访问空地，将距离 d 累加进 dist[x][y] 并递增 cnt[x][y]
                                if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 0
                                    && !vis[x][y]) {
                                    ++cnt[x][y];
                                    dist[x][y] += d;
                                    q.offer(new int[] {x, y});
                                    vis[x][y] = true;
                                }
                            }
                        }
                    }
                }
            }
        }
        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 仅考虑被所有建筑都访问到的空地（cnt[i][j] == total）
                if (grid[i][j] == 0 && cnt[i][j] == total) {
                    ans = Math.min(ans, dist[i][j]);
                }
            }
        }
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}