// clang-format off
// ============================================================================
// 407. 接雨水 II - 方法一：优先队列（小根堆）
//
// 【算法思路】
// 二维矩阵中水会从最外圈边界流出，任意格子的最终蓄水高度由「所有通往边界路径上的最大高度的最小值」（木桶短板）决定。
// 将矩阵四条边界上的格子作为初始围栏加入小根堆并标记已访问；每次弹出当前堆中最低的围栏 (h, i, j) 向四周未访问邻居 (x, y) 扩展。
// 若邻居高度 heightMap[x][y] < h，则该格可积水 h - heightMap[x][y]，并将更新后的围栏高度 max(h, heightMap[x][y]) 入堆作为新边界。
//
// 【图示推演】
// 以 heightMap = [[3,3,3],[3,1,3],[3,3,3]] 为例：
//   边界高度全为 3 入堆，中心 (1,1) 高度为 1 未入堆。
//   弹出最低边界 (h=3) 访问邻居 (1,1)：
//     1 < 3 -> 积水 += 3 - 1 = 2
//     以新围栏高度 max(3, 1) = 3 入堆并标记已访问。
//   所有格子均访问完毕，总接水量 = 2。
//
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，每个单元格最多入堆、出堆各一次。
// 空间复杂度：O(mn)，访问数组 vis 与小根堆最多存储 mn 个元素。
// ============================================================================
// clang-format on

class Solution {
    public int trapRainWater(int[][] heightMap) {
        int m = heightMap.length, n = heightMap[0].length;
        boolean[][] vis = new boolean[m][n];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 初始化外圈边界入小根堆，边界本身无法接水
                if (i == 0 || i == m - 1 || j == 0 || j == n - 1) {
                    pq.offer(new int[] {heightMap[i][j], i, j});
                    vis[i][j] = true;
                }
            }
        }
        int ans = 0;
        int[] dirs = {-1, 0, 1, 0, -1};
        while (!pq.isEmpty()) {
            // 弹出当前最小高度边界节点
            var p = pq.poll();
            for (int k = 0; k < 4; ++k) {
                int x = p[1] + dirs[k], y = p[2] + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n && !vis[x][y]) {
                    // 邻格矮于当前围栏高度 p[0] 时即可蓄水
                    ans += Math.max(0, p[0] - heightMap[x][y]);
                    vis[x][y] = true;
                    // 以灌水后形成的有效围栏高度入堆
                    pq.offer(new int[] {Math.max(p[0], heightMap[x][y]), x, y});
                }
            }
        }
        return ans;
    }
}