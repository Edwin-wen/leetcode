// clang-format off
// ============================================================================
// 200. 岛屿数量 - 方法二：广度优先搜索（BFS 沉岛）
//
// 【算法思路】
// 扫描网格遇到 '1' 时岛屿计数加 1，并使用队列按层向外扩展淹没整座岛屿。
// 关键细节：必须在新邻居入队的同时（而非出队时）立即将其标记为 '0'，否则同一陆地格子可能被多个已出队邻居重复加入队列导致内存和耗时膨胀。
//
// 【图示推演】
// 起点 (0,0) 置 '0' 并入队 q=[(0,0)]
// 出队 (0,0) -> 发现邻居 (0,1)='1'、(1,0)='1' -> 立即置 '0' 并入队
// 继续出队直到队列清空，整座连通岛屿全部转为 '0'
//
// 【复杂度分析】
// - 时间复杂度：O(mn)，每个格子至多入队出队一次。
// - 空间复杂度：O(min(m, n)) 到 O(mn)，队列在扩展波前中最多保存的节点数。
// ============================================================================
// clang-format on

class Solution {
    private char[][] grid;
    private int m;
    private int n;

    public int numIslands(char[][] grid) {
        m = grid.length;
        n = grid[0].length;
        this.grid = grid;
        int ans = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == '1') {
                    // 发现新岛屿起点，启动 BFS 淹没并计数
                    bfs(i, j);
                    ++ans;
                }
            }
        }
        return ans;
    }

    private void bfs(int i, int j) {
        // 出发格立即标 '0' 避免重复访问
        grid[i][j] = '0';
        Deque<int[]> q = new ArrayDeque<>();
        q.offer(new int[] {i, j});
        int[] dirs = {-1, 0, 1, 0, -1};
        while (!q.isEmpty()) {
            int[] p = q.poll();
            for (int k = 0; k < 4; ++k) {
                int x = p[0] + dirs[k];
                int y = p[1] + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == '1') {
                    q.offer(new int[] {x, y});
                    // 新邻居入队时同步置 '0'，防止队列中出现重复坐标
                    grid[x][y] = '0';
                }
            }
        }
    }
}