// clang-format off
// ============================================================================
// 980. 不同路径 III - 方法一：DFS + 回溯
//
// 【算法思路】
// 要求从起点 1 走到终点 2，期间恰好经过所有空方格 0 各一次（不能经过障碍 -1，也不能重复踏入）。
// 先扫描网格定位起点坐标，并统计值为 0 的空方格总数 cnt。
// 从起点出发执行深度优先搜索 dfs(i, j, k)，其中 k 表示此前已走过的步数（起点步数为 0）。到达终点 2 时，当且仅当步数 k == cnt + 1（经过了全部 cnt 个空方格并迈入终点），计为 1 条合法路径。
// 向四个方向扩展未访问的非障碍格子时标记 vis，递归返回后恢复现场（回溯）。
//
// 【图示推演】
// 以 2x3 网格 [[1,0,0],[0,0,2]]（cnt = 4 个 0）为例：
//   起点 (0,0), k=0, vis={(0,0)}
//   合法路径须遍历全部 4 个 0 后在 k=5 到达 (1,2)：
//     路径 1：(0,0)->(0,1)->(0,2)->(1,2) 时 k=3 != 5（剪去不计）
//     路径 2：(0,0)->(1,0)->(1,1)->(0,1)->(0,2)->(1,2) 时 k=5 == cnt+1（计 1 条）
//   回溯穷举所有可行哈密顿路径并汇总计数。
//
// 【复杂度分析】
// 时间复杂度 O(3^(mn))（每步至多 3 个新方向），空间复杂度 O(mn)，其中 m, n 为网格行列数。
// ============================================================================
// clang-format on

class Solution {
    private int m;
    private int n;
    private int cnt;
    private int[][] grid;
    private boolean[][] vis;

    public int uniquePathsIII(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        this.grid = grid;
        int x = 0, y = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 遍历网格统计空方格数目 cnt，同时记录起点位置 (x, y)
                if (grid[i][j] == 0) {
                    ++cnt;
                } else if (grid[i][j] == 1) {
                    x = i;
                    y = j;
                }
            }
        }
        vis = new boolean[m][n];
        // 起点预标记为已访问，从步数 0 开始搜索
        vis[x][y] = true;
        return dfs(x, y, 0);
    }

    private int dfs(int i, int j, int k) {
        // 到达终点 2 仅当步数恰好等于 cnt + 1 时才计数为合法路径
        if (grid[i][j] == 2) {
            return k == cnt + 1 ? 1 : 0;
        }
        int ans = 0;
        int[] dirs = {-1, 0, 1, 0, -1};
        for (int h = 0; h < 4; ++h) {
            int x = i + dirs[h], y = j + dirs[h + 1];
            if (x >= 0 && x < m && y >= 0 && y < n && !vis[x][y] && grid[x][y] != -1) {
                // 向下一步递归并回溯恢复 vis[x][y] 状态
                vis[x][y] = true;
                ans += dfs(x, y, k + 1);
                vis[x][y] = false;
            }
        }
        return ans;
    }
}