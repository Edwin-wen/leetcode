// clang-format off
// ============================================================================
// 3565. 顺序网格路径覆盖 - 方法一：状态压缩 + DFS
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
    int m, n;
    unsigned long long st = 0;
    vector<vector<int>> path;
    int dirs[5] = {-1, 0, 1, 0, -1};

    int f(int i, int j) {
        return i * n + j;
    }

    bool dfs(int i, int j, int v, vector<vector<int>>& grid) {
        path.push_back({i, j});
        if (path.size() == static_cast<size_t>(m * n)) {
            return true;
        }
        // 用位掩码 st 标记当前格子已访问，若命中期望值 v 则递增 v
        st |= 1ULL << f(i, j);
        if (grid[i][j] == v) {
            v += 1;
        }
        for (int t = 0; t < 4; ++t) {
            int a = dirs[t], b = dirs[t + 1];
            int x = i + a, y = j + b;
            // 仅向未访问且值为 0 或当前期望值 v 的相邻格子扩展
            if (0 <= x && x < m && 0 <= y && y < n && (st & (1ULL << f(x, y))) == 0
                && (grid[x][y] == 0 || grid[x][y] == v)) {
                if (dfs(x, y, v, grid)) {
                    return true;
                }
            }
        }
        // 回溯：从路径移除当前格子并异或清除访问位
        path.pop_back();
        st ^= 1ULL << f(i, j);
        return false;
    }

public:
    vector<vector<int>> findPath(vector<vector<int>>& grid, int k) {
        m = grid.size();
        n = grid[0].size();
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 枚举所有值为 0 或 1 的合法起点启动 DFS
                if (grid[i][j] == 0 || grid[i][j] == 1) {
                    if (dfs(i, j, 1, grid)) {
                        return path;
                    }
                    path.clear();
                    st = 0;
                }
            }
        }
        return {};
    }
};
