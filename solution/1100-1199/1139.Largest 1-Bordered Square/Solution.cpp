// clang-format off
// ============================================================================
// 1139. 最大的以 1 为边界的正方形 - 方法一：前缀和 + 枚举
// 【题目描述】
// 给你一个由若干 0 和 1 组成的二维网格 grid，请你找出边界全部由 1 组成的最大 正方形 子网格，并返回该子网格中的元素数量。如果不存在，则返回 0。
//
// 示例 1：
//
// 输入：grid = [[1,1,1],[1,0,1],[1,1,1]]
// 输出：9
//
// 示例 2：
//
// 输入：grid = [[1,1,0,0]]
// 输出：1
//
// 提示：
//
// - 1 <= grid.length <= 100
//
// - 1 <= grid[0].length <= 100
//
// - grid[i][j] 为 0 或 1
//
// 【算法思路】
// 逆序遍历网格，预处理两个辅助数组：down[i][j] 表示从 (i, j) 向下连续 1 的个数，right[i][j] 表示从 (i, j) 向右连续 1 的个数。
// 从大到小枚举正方形边长 k（min(m, n) 到 1），再枚举左上角 (i, j)：若左、上、下、右四条边对应的连续 1 长度（down[i][j]、right[i][j]、right[i+k-1][j]、down[i][j+k-1]）均 >= k，则首次满足即返回最大面积 k * k。
// 【图示推演】
// 示例：grid = [[1,1,1],[1,0,1],[1,1,1]]
// down:  [[3,1,3], [2,0,2], [1,1,1]]
// right: [[3,2,1], [1,0,1], [3,2,1]]
// 枚举 k=3, (i,j)=(0,0): down[0][0]=3, right[0][0]=3, right[2][0]=3, down[0][2]=3 均>=3 -> 返回 9
// 【复杂度分析】
// 时间复杂度：O(m * n * min(m, n))，其中 m、n 为网格行数和列数。
// 空间复杂度：O(m * n)，用于存储 down 和 right 预处理数组。
// ============================================================================
// clang-format on

class Solution {
public:
    int largest1BorderedSquare(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        int down[m][n];
        int right[m][n];
        memset(down, 0, sizeof down);
        memset(right, 0, sizeof right);
        for (int i = m - 1; i >= 0; --i) {
            for (int j = n - 1; j >= 0; --j) {
                if (grid[i][j] == 1) {
                    // 自底向上、自右向左预处理每个格子向下和向右的连续 1 长度
                    down[i][j] = i + 1 < m ? down[i + 1][j] + 1 : 1;
                    right[i][j] = j + 1 < n ? right[i][j + 1] + 1 : 1;
                }
            }
        }
        // 从大到小枚举边长 k，首次找到合法正方形即为最大
        for (int k = min(m, n); k > 0; --k) {
            for (int i = 0; i <= m - k; ++i) {
                for (int j = 0; j <= n - k; ++j) {
                    // O(1) 校验正方形的四条边是否均全为 1
                    if (down[i][j] >= k && right[i][j] >= k && right[i + k - 1][j] >= k
                        && down[i][j + k - 1] >= k) {
                        return k * k;
                    }
                }
            }
        }
        return 0;
    }
};