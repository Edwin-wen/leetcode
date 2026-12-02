// clang-format off
// ============================================================================
// 2503. 矩阵查询可获得的最大分数 - 方法一：离线排序 + 小根堆 BFS
// 【算法思路】
// 各查询相互独立，且查询阈值越大，从左上角出发能访问到的连通区域单调扩张，因此可将查询连同原下标离线按阈值升序排序。
// 使用小根堆维护当前已触及边界上的单元格 (grid[i][j], i, j)，初始将 (grid[0][0], 0, 0) 入堆并标记 vis[0][0] = true。
// 按阈值从小到大处理每个查询 v：只要堆顶单元格值严格小于 v，就不断出堆、将可达格数 cnt 加一，并将四邻未访问格子入堆；堆顶 >= v 时，当前 cnt 即为该查询的答案，按原下标写回。
// 【图示推演】
// 示例: grid = [[1,2,3],[2,5,7],[3,5,1]], queries = [5,6,2]
// 离线排序查询: (v=2, idx=2), (v=5, idx=0), (v=6, idx=1)
// v=2: 弹出 (1,0,0), cnt=1 -> 堆顶=2 >= 2 -> ans[2] = 1
// v=5: 弹出 2,2,3,3, cnt=5 -> 堆顶=5 >= 5 -> ans[0] = 5
// v=6: 弹出 5,5,1,   cnt=8 -> 堆顶=7 >= 6 -> ans[1] = 8
// 最终返回 [5, 8, 1]。
// 【复杂度分析】
// 时间复杂度：O(k log k + mn log(mn))，其中 k 为查询数，m、n 为网格行列数，每个格子最多入堆、出堆一次。
// 空间复杂度：O(mn + k)，访问数组、小根堆与离线查询数组共占用 O(mn + k) 空间。
// ============================================================================
// clang-format on

class Solution {
    public int[] maxPoints(int[][] grid, int[] queries) {
        int k = queries.length;
        int[][] qs = new int[k][2];
        for (int i = 0; i < k; ++i) {
            qs[i] = new int[] {queries[i], i};
        }
        // 按查询值升序离线排序，保留原下标
        Arrays.sort(qs, (a, b) -> a[0] - b[0]);
        int[] ans = new int[k];
        int m = grid.length, n = grid[0].length;
        boolean[][] vis = new boolean[m][n];
        vis[0][0] = true;
        PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        q.offer(new int[] {grid[0][0], 0, 0});
        int[] dirs = new int[] {-1, 0, 1, 0, -1};
        int cnt = 0;
        for (var e : qs) {
            int v = e[0];
            k = e[1];
            // 弹出小根堆中所有值严格小于 v 的格子并累加得分
            while (!q.isEmpty() && q.peek()[0] < v) {
                var p = q.poll();
                ++cnt;
                for (int h = 0; h < 4; ++h) {
                    int x = p[1] + dirs[h], y = p[2] + dirs[h + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n && !vis[x][y]) {
                        // 扩展四邻未访问格子入堆
                        vis[x][y] = true;
                        q.offer(new int[] {grid[x][y], x, y});
                    }
                }
            }
            ans[k] = cnt;
        }
        return ans;
    }
}