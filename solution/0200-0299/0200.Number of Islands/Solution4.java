// clang-format off
// ============================================================================
// 200. 岛屿数量 - 方法四：显式栈 DFS（防爆栈）
//
// 【算法思路】
// 当网格规模较大且出现长蛇形岛屿时，系统递归栈可能达到 O(mn) 深度从而触发栈溢出。
// 改用堆上分配的显式栈模拟深度优先遍历：遇到 '1' 时先置 '0' 并压栈，循环弹出栈顶并向四邻扩展，将值为 '1' 的邻居立即置 '0' 后压入栈中，避免重复入栈。
//
// 【图示推演】
// 遇到 (i, j)='1' -> grid[i][j]='0'，stk=[(i, j)]，ans++
// 弹出 (a, b) -> 扫描四邻 (x, y)='1' -> 立即 grid[x][y]='0' 并压栈
// 栈空时整座岛屿淹没完毕，继续外层扫描
//
// 【复杂度分析】
// - 时间复杂度：O(mn)，每个单元格最多入栈和出栈各一次。
// - 空间复杂度：O(mn)，显式栈在最坏情况下存储同量级格子。
// ============================================================================
// clang-format on

class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int ans = 0;
        int[] dirs = {-1, 0, 1, 0, -1};
        Deque<int[]> stk = new ArrayDeque<>();
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == '1') {
                    // 先抹 '0' 再入栈，避免重复访问
                    grid[i][j] = '0';
                    stk.push(new int[] {i, j});
                    while (!stk.isEmpty()) {
                        int[] cur = stk.pop();
                        int a = cur[0], b = cur[1];
                        for (int k = 0; k < 4; ++k) {
                            int x = a + dirs[k];
                            int y = b + dirs[k + 1];
                            if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == '1') {
                                // 邻居入栈前同样立即置 '0'
                                grid[x][y] = '0';
                                stk.push(new int[] {x, y});
                            }
                        }
                    }
                    // 完成一座岛屿的迭代沉没，计数加一
                    ++ans;
                }
            }
        }
        return ans;
    }
}
