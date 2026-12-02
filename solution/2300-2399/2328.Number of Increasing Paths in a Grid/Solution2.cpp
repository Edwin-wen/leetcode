// clang-format off
// ============================================================================
// 2328. 网格图中递增路径的数目 - 方法二：排序 + 动态规划
// 【算法思路】
// 为避免在长递增链上触发递归栈溢出，将所有格子按值 grid[i][j] 从大到小排序，按拓扑逆序迭代填表。
// 初始化每个格子的路径数 f[i][j] = 1；按值降序遍历时，所有严格更大的邻居 f[x][y] 均已计算完毕，直接累加 f[i][j] = (f[i][j] + f[x][y]) % mod。
// 最终将所有 f[i][j] 求和并对 10^9 + 7 取模即可。
// 【图示推演】
// grid = [[1, 1], [3, 4]] -> 按值降序: (4,1,1), (3,1,0), (1,0,0), (1,0,1)
// 处理 4: f[1][1] = 1
// 处理 3: f[1][0] = 1 + f[1][1] = 2
// 处理 (0,0)的1: f[0][0] = 1 + f[1][0] = 3; 处理 (0,1)的1: f[0][1] = 1 + f[1][1] = 2
// 总和 = 1 + 2 + 3 + 2 = 8
// 【复杂度分析】
// 时间复杂度：O(m * n * log(m * n))，排序所有 m * n 个格子占主导。
// 空间复杂度：O(m * n)，存储排序列表与二维 DP 表。
// ============================================================================
// clang-format on

class Solution {
public:
    int countPaths(vector<vector<int>>& grid) {
        const int mod = 1e9 + 7;
        int m = grid.size(), n = grid[0].size();
        vector<vector<int>> f(m, vector<int>(n, 1));
        vector<array<int, 3>> cells;
        cells.reserve(m * n);
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                cells.push_back({grid[i][j], i, j});
            }
        }
        // 按格子值从大到小排序，保证更大邻居先完成状态计算
        sort(cells.begin(), cells.end(), [](const array<int, 3>& a, const array<int, 3>& b) {
            return a[0] > b[0];
        });
        int dirs[5] = {-1, 0, 1, 0, -1};
        for (auto& cell : cells) {
            int i = cell[1], j = cell[2];
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n && grid[i][j] < grid[x][y]) {
                    // 直接累加已就绪的严格更大邻居的路径数
                    f[i][j] = (f[i][j] + f[x][y]) % mod;
                }
            }
        }
        long long ans = 0;
        for (auto& row : f) {
            for (int v : row) {
                ans += v;
            }
        }
        // 汇总全表路径数并对 10^9+7 取模
        return ans % mod;
    }
};
