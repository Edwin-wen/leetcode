// clang-format off
// ============================================================================
// 1102. 得分最高的路径 - 方法二：排序 + 按大小合并的并查集
//
// 【题目描述】
// 给定一个 m x n 的整数矩阵 grid，返回从 (0,0) 开始到 (m - 1, n - 1) 在四个基本方向上移动的路径的最大 分数 。
//
// 一条路径的 分数 是该路径上的最小值。
//
// - 例如，路径 8 → 4 → 5 → 9 的得分为 4 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：grid = [[5,4,5],[1,2,6],[7,4,6]]
// 输出：4
// 解释：得分最高的路径用黄色突出显示。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：grid = [[2,2,1,2,2,2],[1,2,2,2,1,2]]
// 输出：2
//
// 示例 3：
//
// [图示见题面]
//
// 输入：grid = [[3,4,6,3,4],[0,2,1,1,7],[8,8,3,2,7],[3,2,4,9,8],[4,1,2,0,0],[4,6,5,4,3]]
// 输出：3
//
// 提示：
//
// - m == grid.length
//
// - n == grid[i].length
//
// - 1 <= m, n <= 100
//
// - 0 <= grid[i][j] <= 10^9
//
// 【算法思路】
// 与方法一思路一致，将所有单元格按数值降序依次加入并查集，并与四方向上已加入的单元格合并，直到起点与终点属于同一集合。
// 本方法采用封装好的 UnionFind 类（带路径压缩与按大小合并），优化了合并过程中的树高，结构更清晰。
//
// 【图示推演】
// grid = [[5, 4, 5], [1, 2, 6], [7, 4, 6]], UnionFind(3*3)
//   激活 7, 6, 6, 5, 5 -> 起点 0 与终点 8 尚未连通
//   激活 4(0,1) -> uf.union 连通 0-(0,1)-(0,2)-(1,2)-8
//   检测到 uf.find(0) == uf.find(8)，停止循环返回 ans = 4。
//
// 【复杂度分析】
// 时间复杂度 O(mn * log(mn))，空间复杂度 O(mn)，其中 m、n 分别为矩阵行数和列数。
// ============================================================================
// clang-format on

class UnionFind {
    private int[] p;
    private int[] size;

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
            p[x] = find(p[x]);
        }
        return p[x];
    }

    // 按规模大小合并两连通集合
    public void union(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa != pb) {
            if (size[pa] > size[pb]) {
                p[pb] = pa;
                size[pa] += size[pb];
            } else {
                p[pa] = pb;
                size[pb] += size[pa];
            }
        }
    }
}

class Solution {
    public int maximumMinimumPath(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        UnionFind uf = new UnionFind(m * n);
        List<int[]> q = new ArrayList<>();
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                q.add(new int[] {grid[i][j], i, j});
            }
        }
        // 按单元格得分降序排列，依次尝试放开门槛
        q.sort((a, b) -> b[0] - a[0]);
        boolean[][] vis = new boolean[m][n];
        int[] dirs = {-1, 0, 1, 0, -1};
        int ans = 0;
        // 循环直至起点 0 与终点 m*n-1 首次在同一连通分量内
        for (int i = 0; uf.find(0) != uf.find(m * n - 1); ++i) {
            int[] t = q.get(i);
            vis[t[1]][t[2]] = true;
            ans = t[0];
            for (int k = 0; k < 4; ++k) {
                int x = t[1] + dirs[k], y = t[2] + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n && vis[x][y]) {
                    uf.union(x * n + y, t[1] * n + t[2]);
                }
            }
        }
        return ans;
    }
}