// clang-format off
// ============================================================================
// 329. 矩阵中的最长递增路径 - 方法一：记忆化搜索
//
// 【算法思路】
// 由于路径上的元素值必须严格递增，路径天然构成有向无环图（DAG），不存在环路，满足无后效性。
// 定义 dfs(i, j) 表示从单元格 (i, j) 出发的最长严格递增路径长度，并用数组 f[i][j] 缓存已计算结果。
// 对 (i, j) 枚举上下左右四个相邻格 (x, y)，若越界外且 matrix[x][y] > matrix[i][j]，则递归求 dfs(x, y) 取最大值，最后加上自身长度 1 存入 f[i][j]。对所有起点取最大即得答案。
//
// 【图示推演】
// 以 matrix = [[9,9,4],[6,6,8],[2,1,1]] 为例，记忆化计算结果 f：
//   matrix: [9, 9, 4]     f: [1, 1, 2]  (4->9 长度为 2)
//           [6, 6, 8]        [2, 2, 1]  (6->9 长度为 2)
//           [2, 1, 1]        [3, 4, 2]  (1->2->6->9 长度为 4)
//   全局最大 f[i][j] = 4
//
// 【复杂度分析】
// 时间复杂度：O(m * n)，每个单元格最多计算一次并枚举 4 个方向。
// 空间复杂度：O(m * n)，用于存储记忆化缓存表和递归调用栈。
// ============================================================================
// clang-format on

class Solution {
public:
    int longestIncreasingPath(vector<vector<int>>& matrix) {
        int m = matrix.size(), n = matrix[0].size();
        int f[m][n];
        memset(f, 0, sizeof(f));
        int ans = 0;
        int dirs[5] = {-1, 0, 1, 0, -1};

        function<int(int, int)> dfs = [&](int i, int j) -> int {
            // 已计算过则直接返回记忆化结果
            if (f[i][j]) {
                return f[i][j];
            }
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                // 仅当相邻格在矩阵内且数值严格大于当前格时递归搜索
                if (x >= 0 && x < m && y >= 0 && y < n && matrix[x][y] > matrix[i][j]) {
                    f[i][j] = max(f[i][j], dfs(x, y));
                }
            }
            // 加上当前单元格自身的长度 1 并写入缓存
            return ++f[i][j];
        };

        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 枚举矩阵中每个位置作为路径起点更新最大值
                ans = max(ans, dfs(i, j));
            }
        }
        return ans;
    }
};