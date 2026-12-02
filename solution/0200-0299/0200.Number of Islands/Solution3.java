// clang-format off
// ============================================================================
// 200. 岛屿数量 - 方法三：并查集
//
// 【算法思路】
// 将二维坐标 (i, j) 线性编号为一维下标 i * n + j，建立长度为 m * n 的并查集（含路径压缩）。
// 逐格扫描：对于每个值为 '1' 的陆地格子，只需检查其「下方」与「右方」两个相邻格子，若同样为 '1' 则将两者所属集合合并（已足以覆盖网格所有无向相邻边，避免重复检查四邻）。
// 合并结束后，统计满足 grid[i][j] == '1' 且作为自身集合根节点的格子总数，即为独立岛屿数。
//
// 【图示推演】
// 2x3 网格：[[1,1,0], [0,1,1]] -> 节点编号 0..5
// 扫 0(1)->右邻 1(1): union(0,1); 扫 1(1)->下邻 4(1): union(1,4); 扫 4(1)->右邻 5(1): union(4,5)
// 所有 '1' 归属同一连通分量，仅 1 个根节点 -> 返回 1
//
// 【复杂度分析】
// - 时间复杂度：O(mn * alpha(mn))，近线性时间，其中 alpha 为反阿克曼函数。
// - 空间复杂度：O(mn)，父指针数组 p 占用线性空间。
// ============================================================================
// clang-format on

class Solution {
    private int[] p;

    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        p = new int[m * n];
        for (int i = 0; i < p.length; ++i) {
            p[i] = i;
        }
        int[] dirs = {1, 0, 1};
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == '1') {
                    for (int k = 0; k < 2; ++k) {
                        int x = i + dirs[k];
                        int y = j + dirs[k + 1];
                        if (x < m && y < n && grid[x][y] == '1') {
                            // 只需向右、向下合并相邻陆地即可建立全图连通关系
                            p[find(x * n + y)] = find(i * n + j);
                        }
                    }
                }
            }
        }
        int ans = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 统计每座岛屿唯一的根节点数量
                if (grid[i][j] == '1' && i * n + j == find(i * n + j)) {
                    ++ans;
                }
            }
        }
        return ans;
    }

    private int find(int x) {
        if (p[x] != x) {
            // 查询根节点时顺带路径压缩
            p[x] = find(p[x]);
        }
        return p[x];
    }
}