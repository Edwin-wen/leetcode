// clang-format off
// ============================================================================
// 1020. 飞地的数量 - 方法三：显式栈
//
// 【算法思路】
// 当网格中存在贴近边界蜿蜒数千格的陆地长链时，递归 DFS 存在栈溢出风险；而淹没操作只关心能否走到并标 0，不依赖递归返回值。
// 因此使用显式栈（迭代 DFS）代替系统调用栈：从边界陆地出发，先将该格置 0 后压入栈中。
// 循环弹出栈顶坐标，检查四个方向上仍为 1 的邻居，立即置 0 并入栈；全部边界淹没完毕后统计剩余 1 的总数。
//
// 【图示推演】
// 以边界陆地 (0,1) 连通 (0,2) -> (1,2) 为例：
// 起点 (0,1) 置 0 入栈: stk = [(0,1)]
// 弹出 (0,1)，发现 (0,2)==1 -> 置 0 入栈: stk = [(0,2)]
// 弹出 (0,2)，发现 (1,2)==1 -> 置 0 入栈: stk = [(1,2)]
// 弹出 (1,2)，无新陆地，栈空结束；最后累加矩阵剩余的 1。
//
// 【复杂度分析】
// 时间复杂度：O(m * n)，每个单元格最多入栈和弹出各一次。
// 空间复杂度：O(m * n)，显式栈最多保存 O(m * n) 个坐标。
// ============================================================================
// clang-format on

class Solution {
    public int numEnclaves(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[] dirs = {-1, 0, 1, 0, -1};
        Deque<int[]> stk = new ArrayDeque<>();
        // 先扫描上下边界陆地执行显式栈淹没
        for (int j = 0; j < n; j++) {
            for (int i : List.of(0, m - 1)) {
                if (grid[i][j] == 1) {
                    flood(grid, stk, dirs, i, j);
                }
            }
        }
        // 再扫描左右边界陆地执行显式栈淹没
        for (int i = 0; i < m; i++) {
            for (int j : List.of(0, n - 1)) {
                if (grid[i][j] == 1) {
                    flood(grid, stk, dirs, i, j);
                }
            }
        }
        int ans = 0;
        // 统计未被淹没的陆地单元格数
        for (var row : grid) {
            for (int x : row) {
                ans += x;
            }
        }
        return ans;
    }

    private void flood(int[][] grid, Deque<int[]> stk, int[] dirs, int i, int j) {
        int m = grid.length, n = grid[0].length;
        // 入栈前先将格点置 0，随后循环弹栈扩展四邻域
        grid[i][j] = 0;
        stk.push(new int[] {i, j});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            i = cur[0];
            j = cur[1];
            for (int k = 0; k < 4; k++) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 1) {
                    grid[x][y] = 0;
                    stk.push(new int[] {x, y});
                }
            }
        }
    }
}
