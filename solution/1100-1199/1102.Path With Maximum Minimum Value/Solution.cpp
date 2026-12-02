// clang-format off
// ============================================================================
// 1102. 得分最高的路径 - 方法一：排序 + 并查集
//
// 【算法思路】
// 路径得分由路径上经过的最小单元格数值决定，要使从左上角 (0, 0) 到右下角 (m - 1, n - 1) 的路径得分最大，本质上等价于在不断降低准入门槛的过程中，寻找能让起点与终点连通的最大门槛值。
// 将所有网格点 (grid[i][j], i, j) 按数值从大到小排序后逐个激活：每激活一个格子，将其与四邻域中已激活的格子用并查集合并；一旦起点 0 与终点 m*n-1 首次连通，当前刚激活格子的值即为最大得分。
//
// 【图示推演】
// grid = [[5, 4, 5], [1, 2, 6], [7, 4, 6]]
// 按值降序激活（部分关键步）：
//   7(2,0) -> 6(1,2) -> 6(2,2) 并入(1,2) -> 5(0,0) -> 5(0,2) 并入(1,2)
//   -> 4(0,1) 并入(0,0) 与 (0,2) -> 此时 (0,0) 经 (0,1)-(0,2)-(1,2) 连通 (2,2)！
// 首次连通时激活的格子值为 4，故最大得分为 4。
//
// 【复杂度分析】
// 时间复杂度 O(mn * log(mn))，空间复杂度 O(mn)，其中 m、n 分别为矩阵行数和列数。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximumMinimumPath(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        vector<tuple<int, int, int>> q;
        vector<int> p(m * n);
        iota(p.begin(), p.end(), 0);
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                q.emplace_back(grid[i][j], i, j);
            }
        }
        function<int(int)> find = [&](int x) {
            return p[x] == x ? x : p[x] = find(p[x]);
        };
        // 按单元格数值从大到小排序，优先打通高分通道
        sort(q.begin(), q.end(), greater<tuple<int, int, int>>());
        int ans = 0;
        int dirs[5] = {-1, 0, 1, 0, -1};
        bool vis[m][n];
        memset(vis, false, sizeof(vis));
        for (auto& [v, i, j] : q) {
            vis[i][j] = true;
            ans = v;
            // 枚举当前格子的上下左右四邻域，若已激活则用并查集合并
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n && vis[x][y]) {
                    p[find(x * n + y)] = find(i * n + j);
                }
            }
            // 起点与终点首次连通时，当前格子的值 v 即为瓶颈最大值
            if (find(0) == find(m * n - 1)) {
                break;
            }
        }
        return ans;
    }
};