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
public:
    int uniquePathsIII(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        int cnt = 0;
        for (auto& row : grid) {
            // 统计所有必须经过的空方格（值为 0）数量 cnt
            for (auto& x : row) {
                cnt += x == 0;
            }
        }
        int dirs[5] = {-1, 0, 1, 0, -1};
        bool vis[m][n];
        memset(vis, false, sizeof vis);
        function<int(int, int, int)> dfs = [&](int i, int j, int k) -> int {
            // 抵达终点时，校验已走步数是否恰好为 cnt + 1（覆盖全部空方格）
            if (grid[i][j] == 2) {
                return k == cnt + 1 ? 1 : 0;
            }
            int ans = 0;
            for (int h = 0; h < 4; ++h) {
                int x = i + dirs[h], y = j + dirs[h + 1];
                if (x >= 0 && x < m && y >= 0 && y < n && !vis[x][y] && grid[x][y] != -1) {
                    // 标记当前格已访问，递归探索后回溯取消标记
                    vis[x][y] = true;
                    ans += dfs(x, y, k + 1);
                    vis[x][y] = false;
                }
            }
            return ans;
        };
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 1) {
                    // 找到起点 1 后标记已访问并从步数 0 开始回溯搜索
                    vis[i][j] = true;
                    return dfs(i, j, 0);
                }
            }
        }
        return 0;
    }
};