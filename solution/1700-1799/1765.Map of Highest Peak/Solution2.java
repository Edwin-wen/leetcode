// clang-format off
// ============================================================================
// 1765. 地图中的最高点 - 方法二：按层多源 BFS
//
// 【算法思路】
// 与方法一核心等价，将所有水域格子作为初始源点（高度 0）入队，陆地格子初始化为 -1。
// 在 BFS 外层循环中按当前队列长度分层弹出节点，将未访问的四邻域陆地高度设为当前高度 + 1 并加入下一层。
//
// 【图示推演】
// 以 isWater = [[0, 1], [0, 0]] 为例：
//   第 0 层：[(0,1)] -> 高度 0
//   第 1 层：[(0,0), (1,1)] -> 高度 1
//   第 2 层：[(1,0)] -> 高度 2
//   最终得到高度矩阵 [[1, 0], [2, 1]]
//
// 【复杂度分析】
// 时间复杂度：O(m * n)，每个网格单元仅被访问一次。
// 空间复杂度：O(m * n)，用于存储 BFS 队列与结果矩阵。
// ============================================================================
// clang-format on

class Solution {
    public int[][] highestPeak(int[][] isWater) {
        int m = isWater.length, n = isWater[0].length;
        int[][] ans = new int[m][n];
        Deque<int[]> q = new ArrayDeque<>();
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 初始化水域高度为 0 并入队，陆地为 -1
                ans[i][j] = isWater[i][j] - 1;
                if (ans[i][j] == 0) {
                    q.offer(new int[] {i, j});
                }
            }
        }
        int[] dirs = {-1, 0, 1, 0, -1};
        while (!q.isEmpty()) {
            // 按当前层大小分层弹出节点进行扩展
            for (int t = q.size(); t > 0; --t) {
                var p = q.poll();
                int i = p[0], j = p[1];
                for (int k = 0; k < 4; ++k) {
                    int x = i + dirs[k], y = j + dirs[k + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n && ans[x][y] == -1) {
                        // 更新未访问邻格高度并入队
                        ans[x][y] = ans[i][j] + 1;
                        q.offer(new int[] {x, y});
                    }
                }
            }
        }
        return ans;
    }
}