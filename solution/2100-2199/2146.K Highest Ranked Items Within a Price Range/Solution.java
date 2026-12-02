// clang-format off
// ============================================================================
// 2146. 价格范围内最高排名的 K 样物品 - 方法一：BFS + 排序
// 【算法思路】
// 从起点 start 出发执行广度优先搜索（BFS），按层扩展即可得到起点到每个可达格子的最短步数 step；访问后将 grid[nx][ny] 置为 0 以避免重复入队。
// 在遍历过程中，将所有价格落在 [low, high] 内的物品按四元组 (距离, 价格, 行, 列) 收集到列表 pq 中；搜索结束后对 pq 升序排序并截取前 k 个坐标返回。
// 【图示推演】
// 以 grid = [[1,2,0,1],[1,3,0,1],[0,2,5,1]], pricing = [2,5], start = [0,0], k = 3 为例：
//   BFS 收集候选 (距离, 价格, 行, 列): (1,2,0,1), (2,3,1,1), (3,2,2,1), (4,5,2,2)
//   按四元组升序排序并取前 3 个坐标: [[0,1], [1,1], [2,1]]
// 【复杂度分析】
// 时间复杂度：O(m * n * log(m * n))，空间复杂度：O(m * n)，其中 m 和 n 分别为网格的行数和列数。
// ============================================================================
// clang-format on

class Solution {
    public List<List<Integer>> highestRankedKItems(
        int[][] grid, int[] pricing, int[] start, int k) {
        int m = grid.length;
        int n = grid[0].length;
        int row = start[0], col = start[1];
        int low = pricing[0], high = pricing[1];
        Deque<int[]> q = new ArrayDeque<>();
        q.offer(new int[] {row, col});
        List<int[]> pq = new ArrayList<>();
        if (low <= grid[row][col] && grid[row][col] <= high) {
            pq.add(new int[] {0, grid[row][col], row, col});
        }
        grid[row][col] = 0;
        final int[] dirs = {-1, 0, 1, 0, -1};
        // 按层 BFS 扩展，step 即为起点到当前层的最短距离
        for (int step = 1; !q.isEmpty(); ++step) {
            for (int size = q.size(); size > 0; --size) {
                int[] curr = q.poll();
                int x = curr[0], y = curr[1];
                for (int j = 0; j < 4; j++) {
                    int nx = x + dirs[j];
                    int ny = y + dirs[j + 1];
                    if (0 <= nx && nx < m && 0 <= ny && ny < n && grid[nx][ny] > 0) {
                        if (low <= grid[nx][ny] && grid[nx][ny] <= high) {
                            // 收集价格在 [low, high] 范围内的物品四元组 (距离, 价格, 行, 列)
                            pq.add(new int[] {step, grid[nx][ny], nx, ny});
                        }
                        grid[nx][ny] = 0;
                        q.offer(new int[] {nx, ny});
                    }
                }
            }
        }

        // 按距离、价格、行、列优先级升序排序并截取前 k 项
        pq.sort((a, b) -> {
            if (a[0] != b[0]) return Integer.compare(a[0], b[0]);
            if (a[1] != b[1]) return Integer.compare(a[1], b[1]);
            if (a[2] != b[2]) return Integer.compare(a[2], b[2]);
            return Integer.compare(a[3], b[3]);
        });

        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < Math.min(k, pq.size()); i++) {
            ans.add(List.of(pq.get(i)[2], pq.get(i)[3]));
        }
        return ans;
    }
}
