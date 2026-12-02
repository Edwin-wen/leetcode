// clang-format off
// ============================================================================
// 994. 腐烂的橘子 - 方法一：BFS
// 【算法思路】
// 腐烂橘子每分钟同时向四周扩散，属于典型的多源广度优先搜索（无权图最短路）问题。
// 先扫描网格统计新鲜橘子总数 cnt，并将所有初始腐烂橘子坐标入队；随后按层进行 BFS，每层代表经过 1 分钟，将相邻新鲜橘子置为 2 并入队、递减 cnt；当 cnt 归零时直接返回当前分钟数，若队列清空仍有新鲜橘子则返回 -1。
// 【图示推演】
// 示例：grid = [[2,1,1],[1,1,0],[0,1,1]]，初始 cnt = 6，队列 = [(0,0)]
//   第 1 分钟：感染 (0,1), (1,0)，剩余 cnt = 4
//   第 2 分钟：感染 (0,2), (1,1)，剩余 cnt = 2
//   第 3 分钟：感染 (2,1)，剩余 cnt = 1
//   第 4 分钟：感染 (2,2)，cnt = 0 -> 返回 4
// 【复杂度分析】
// 时间复杂度：O(mn)，每个单元格至多入队一次。空间复杂度：O(mn)。
// ============================================================================
// clang-format on

class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        Deque<int[]> q = new ArrayDeque<>();
        int cnt = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 预处理统计新鲜橘子总数并将初始腐烂橘子入队
                if (grid[i][j] == 1) {
                    ++cnt;
                } else if (grid[i][j] == 2) {
                    q.offer(new int[] {i, j});
                }
            }
        }
        final int[] dirs = {-1, 0, 1, 0, -1};
        // 按层执行多源 BFS，每轮消耗 1 分钟
        for (int ans = 1; !q.isEmpty() && cnt > 0; ++ans) {
            for (int k = q.size(); k > 0; --k) {
                var p = q.poll();
                for (int d = 0; d < 4; ++d) {
                    int x = p[0] + dirs[d], y = p[1] + dirs[d + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 1) {
                        grid[x][y] = 2;
                        q.offer(new int[] {x, y});
                        // 新鲜橘子清零时立即返回当前分钟数
                        if (--cnt == 0) {
                            return ans;
                        }
                    }
                }
            }
        }
        return cnt > 0 ? -1 : 0;
    }
}
