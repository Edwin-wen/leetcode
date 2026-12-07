// clang-format off
// ============================================================================
// 3565. 顺序网格路径覆盖 - 方法一：状态压缩 + DFS
// 【题目描述】
// 给定一个 m x n 大小的 2 维数组 grid，和一个整数 k。grid 中有 k 个单元格包含从 1 到 k 的值，每个值恰好出现一次，其余单元格的值为 0。
//
// 你可以从任何单元格开始，并且从一个单元格移动到相邻的单元格（上，下，左，右）。你必须找到一条 grid 中的路径，满足：
//
// - 访问 grid 中的每个单元格 恰好一次。
//
// - 按顺序 访问值为 1 到 k 的单元格。
//
// 返回一个大小为 (m * n) 的二维数组 result，其中 result[i] = [x_i, y_i] 表示路径中访问的第 i 个单元格。如果存在多条这样的路径，你可以返回 任何 一条。
//
// 如果不存在这样的路径，返回一个 空 数组。
//
// 示例 1：
//
// 输入：grid = [[0,0,0],[0,1,2]], k = 2
//
// 输出：[[0,0],[1,0],[1,1],[1,2],[0,2],[0,1]]
//
// 解释：
//
// [图示见题面]
//
// 示例 2：
//
// 输入：grid = [[1,0,4],[3,0,2]], k = 4
//
// 输出：[]
//
// 解释：
//
// 没有满足条件的路径。
//
// 提示：
//
// - 1 <= m == grid.length <= 5
//
// - 1 <= n == grid[i].length <= 5
//
// - 1 <= k <= m * n
//
// - 0 <= grid[i][j] <= k
//
// - grid 包含 1 到 k 的所有整数 恰好 一次。
//
// 【算法思路】
// 网格规模至多 5 x 5 = 25 格，可用 64 位整数位掩码 st 压缩记录每个格子的访问状态（第 i*n + j 位为 1 表示已访问）。
// 路径必须覆盖全部 m * n 个格子且按 1 -> 2 -> ... -> k 顺序访问非零格子，因此合法起点只能是值为 0 或 1 的格子。
// 定义 dfs(i, j, v) 表示当前走到 (i, j)、下一个期望遇到的非零数字为 v：先加入路径并置位 st，若 grid[i][j] == v 则令 v 加 1；向四邻域扩展未访问且值为 0 或 v 的格子；若路径长度达到 m * n 返回 true，否则回溯弹出路径并清除访问位。
// 【图示推演】
// 以 grid = [[0, 0, 0], [0, 1, 2]], k = 2 为例：
// 1. 起点 (0, 0) (值 0, v=1) -> (1, 0) (值 0, v=1) -> (1, 1) (值 1 == v -> v=2)
// 2. 继续扩展 (1, 2) (值 2 == v -> v=3) -> (0, 2) (值 0) -> (0, 1) (值 0)
// 3. 路径长度达到 2 * 3 = 6，直接返回完整路径
// 【复杂度分析】
// 时间复杂度：最坏情况指数级，剪枝后在 m, n <= 5 规模下极快收敛。
// 空间复杂度：O(m * n)，用于存储当前路径与递归调用栈。
// ============================================================================
// clang-format on

class Solution {
    private int m, n;
    private long st = 0;
    private List<List<Integer>> path = new ArrayList<>();
    private final int[] dirs = {-1, 0, 1, 0, -1};

    private int f(int i, int j) {
        return i * n + j;
    }

    private boolean dfs(int i, int j, int v, int[][] grid) {
        path.add(Arrays.asList(i, j));
        if (path.size() == m * n) {
            return true;
        }
        // 位掩码 st 记录已访问格子，命中期望值 v 时推进到 v+1
        st |= 1L << f(i, j);
        if (grid[i][j] == v) {
            v += 1;
        }
        for (int t = 0; t < 4; t++) {
            int a = dirs[t], b = dirs[t + 1];
            int x = i + a, y = j + b;
            // 剪枝：下一步只能走未访问且值为 0 或 v 的格子
            if (0 <= x && x < m && 0 <= y && y < n && (st & (1L << f(x, y))) == 0
                && (grid[x][y] == 0 || grid[x][y] == v)) {
                if (dfs(x, y, v, grid)) {
                    return true;
                }
            }
        }
        // 搜索失败时回溯恢复 path 与 st
        path.remove(path.size() - 1);
        st ^= 1L << f(i, j);
        return false;
    }

    public List<List<Integer>> findPath(int[][] grid, int k) {
        m = grid.length;
        n = grid[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // 枚举值为 0 或 1 的合法起点
                if (grid[i][j] == 0 || grid[i][j] == 1) {
                    if (dfs(i, j, 1, grid)) {
                        return path;
                    }
                    path.clear();
                    st = 0;
                }
            }
        }
        return List.of();
    }
}
