// clang-format off
// ============================================================================
// 1970. 你能穿过矩阵的最后一天 - 方法二：倒序恢复 + 并查集
//
// 【题目描述】
// 给你一个下标从 1 开始的二进制矩阵，其中 0 表示陆地，1 表示水域。同时给你 row 和 col 分别表示矩阵中行和列的数目。
//
// 一开始在第 0 天，整个 矩阵都是 陆地 。但每一天都会有一块新陆地被 水 淹没变成水域。给你一个下标从 1 开始的二维数组 cells ，其中 cells[i] = [r_i, c_i] 表示在第 i 天，第 r_i 行 c_i 列（下标都是从 1 开始）的陆地会变成 水域 （也就是 0 变成 1 ）。
//
// 你想知道从矩阵最 上面 一行走到最 下面 一行，且只经过陆地格子的 最后一天 是哪一天。你可以从最上面一行的 任意 格子出发，到达最下面一行的 任意 格子。你只能沿着 四个 基本方向移动（也就是上下左右）。
//
// 请返回只经过陆地格子能从最 上面 一行走到最 下面 一行的 最后一天 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：row = 2, col = 2, cells = [[1,1],[2,1],[1,2],[2,2]]
// 输出：2
// 解释：上图描述了矩阵从第 0 天开始是如何变化的。
// 可以从最上面一行到最下面一行的最后一天是第 2 天。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：row = 2, col = 2, cells = [[1,1],[1,2],[2,1],[2,2]]
// 输出：1
// 解释：上图描述了矩阵从第 0 天开始是如何变化的。
// 可以从最上面一行到最下面一行的最后一天是第 1 天。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：row = 3, col = 3, cells = [[1,2],[2,1],[3,3],[2,2],[1,1],[1,3],[2,3],[3,2],[3,1]]
// 输出：3
// 解释：上图描述了矩阵从第 0 天开始是如何变化的。
// 可以从最上面一行到最下面一行的最后一天是第 3 天。
//
// 提示：
//
// - 2 <= row, col <= 2 * 10^4
//
// - 4 <= row * col <= 2 * 10^4
//
// - cells.length == row * col
//
// - 1 <= r_i <= row
//
// - 1 <= c_i <= col
//
// - cells 中的所有格子坐标都是 唯一 的。
//
// 【算法思路】
// 1. 相比二分重复建图，可逆向思考：初始假设所有格子均为水域 1，从最后一天倒序遍历 cells，逐日将格子恢复为陆地 0。
// 2. 建立包含 mn + 2 个节点的并查集，增设虚拟源点 s = mn 连接顶行陆地、虚拟汇点 t = mn + 1 连接底行陆地。
// 3. 每恢复一个陆地格子，将其与上下左右已恢复的陆地合并；一旦 s 与 t 首次连通，当前下标 i 即为最后可通行的天数。
//
// 【图示推演】
// 示例：row = 2, col = 2, cells = [[1,1],[2,1],[1,2],[2,2]]
//   i=3 恢复 (1,1) 连 t；i=2 恢复 (0,1) 连 s 且与 (1,1) 合并
//   此时 find(s) == find(t) 首次成立 -> 返回 i = 2
//
// 【复杂度分析】
// 时间复杂度：O(mn * α(mn))，其中 α 为反阿克曼函数，每个格子仅恢复与合并常数次。
// 空间复杂度：O(mn)，用于存储并查集与网格状态。
// ============================================================================
// clang-format on

class UnionFind {
    private final int[] p;
    private final int[] size;

    public UnionFind(int n) {
        p = new int[n];
        size = new int[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
            size[i] = 1;
        }
    }

    public int find(int x) {
        if (p[x] != x) {
            // 路径压缩查找根节点
            p[x] = find(p[x]);
        }
        return p[x];
    }

    public boolean union(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa == pb) {
            return false;
        }
        if (size[pa] > size[pb]) {
            p[pb] = pa;
            size[pa] += size[pb];
        } else {
            p[pa] = pb;
            size[pb] += size[pa];
        }
        return true;
    }
}

class Solution {
    public int latestDayToCross(int row, int col, int[][] cells) {
        int mn = cells.length;
        UnionFind uf = new UnionFind(mn + 2);
        int s = mn, t = mn + 1;
        int[][] g = new int[row][col];
        for (var e : g) {
            Arrays.fill(e, 1);
        }
        final int[] dirs = {-1, 0, 1, 0, -1};
        for (int i = mn - 1;; --i) {
            int x = cells[i][0] - 1, y = cells[i][1] - 1;
            // 倒序将第 i 天的水域恢复为陆地
            g[x][y] = 0;
            for (int j = 0; j < 4; ++j) {
                int nx = x + dirs[j], ny = y + dirs[j + 1];
                if (nx >= 0 && nx < row && ny >= 0 && ny < col && g[nx][ny] == 0) {
                    // 与四周已恢复的陆地格子合并连通块
                    uf.union(x * col + y, nx * col + ny);
                }
            }
            if (x == 0) {
                uf.union(s, x * col + y);
            }
            if (x == row - 1) {
                uf.union(t, x * col + y);
            }
            // 虚拟顶底节点首次连通，返回最后可通行天数 i
            if (uf.find(s) == uf.find(t)) {
                return i;
            }
        }
    }
}
