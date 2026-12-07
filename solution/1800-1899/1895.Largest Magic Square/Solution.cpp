// clang-format off
// ============================================================================
// 1895. 最大的幻方 - 方法一：行列前缀和 + 从大到小枚举
//
// 【题目描述】
// 一个 k x k 的 幻方 指的是一个 k x k 填满整数的方格阵，且每一行、每一列以及两条对角线的和 全部相等 。幻方中的整数 不需要互不相同 。显然，每个 1 x 1 的方格都是一个幻方。
//
// 给你一个 m x n 的整数矩阵 grid ，请你返回矩阵中 最大幻方 的 尺寸 （即边长 k）。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：grid = [[7,1,4,5,6],[2,5,1,6,4],[1,5,4,3,2],[1,2,7,3,4]]
// 输出：3
// 解释：最大幻方尺寸为 3 。
// 每一行，每一列以及两条对角线的和都等于 12 。
// - 每一行的和：5+1+6 = 5+4+3 = 2+7+3 = 12
// - 每一列的和：5+5+2 = 1+4+7 = 6+3+3 = 12
// - 对角线的和：5+4+3 = 6+4+2 = 12
//
// 示例 2：
//
// [图示见题面]
//
// 输入：grid = [[5,1,3,1],[9,3,3,1],[1,3,3,8]]
// 输出：2
//
// 提示：
//
// - m == grid.length
//
// - n == grid[i].length
//
// - 1 <= m, n <= 50
//
// - 1 <= grid[i][j] <= 10^6
//
// 【算法思路】
// 预处理每行的前缀和 rowsum 与每列的前缀和 colsum，以便 O(1) 查询任意子方阵中单行或单列的元素和。
// 从最大可能边长 k = min(m, n) 向下枚举到 2，遍历所有 k x k 子方阵的左上角 (i, j)，调用 check 依次验证所有行和、所有列和以及主副两条对角线和是否都等于第一行和。
// 一旦找到合法幻方立即返回当前 k；若均不满足，任意 1 x 1 格子都是幻方，返回 1。
//
// 【图示推演】
// 示例: grid = [[7,1,4,5,6],[2,5,1,6,4],[1,5,4,3,2],[1,2,7,3,4]]
// 枚举 k=4: 无合法幻方
// 枚举 k=3, 左上角 (1,1) 子阵 [[5,1,6],[5,4,3],[2,7,3]]:
//   行和均=12, 列和均=12, 主对角5+4+3=12, 副对角6+4+2=12 -> 返回 3
//
// 【复杂度分析】
// - 时间复杂度：O(m * n * min(m, n)^2)，其中 m、n 为矩阵行列数。
// - 空间复杂度：O(m * n)，用于存储行、列前缀和矩阵。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> rowsum;
    vector<vector<int>> colsum;

    int largestMagicSquare(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        rowsum.assign(m + 1, vector<int>(n + 1, 0));
        colsum.assign(m + 1, vector<int>(n + 1, 0));
        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= n; ++j) {
                // 预处理行前缀和 rowsum 与列前缀和 colsum
                rowsum[i][j] = rowsum[i][j - 1] + grid[i - 1][j - 1];
                colsum[i][j] = colsum[i - 1][j] + grid[i - 1][j - 1];
            }
        }
        // 从最大可能边长 k 向下枚举，找到首个幻方即返回
        for (int k = min(m, n); k > 1; --k) {
            for (int i = 0; i + k - 1 < m; ++i) {
                for (int j = 0; j + k - 1 < n; ++j) {
                    int i2 = i + k - 1, j2 = j + k - 1;
                    if (check(grid, i, j, i2, j2)) {
                        return k;
                    }
                }
            }
        }
        return 1;
    }

    bool check(vector<vector<int>>& grid, int x1, int y1, int x2, int y2) {
        // 以第一行和 val 为基准，依次校验其余行、所有列及两条对角线
        int val = rowsum[x1 + 1][y2 + 1] - rowsum[x1 + 1][y1];
        for (int i = x1 + 1; i <= x2; ++i) {
            if (rowsum[i + 1][y2 + 1] - rowsum[i + 1][y1] != val) {
                return false;
            }
        }
        for (int j = y1; j <= y2; ++j) {
            if (colsum[x2 + 1][j + 1] - colsum[x1][j + 1] != val) {
                return false;
            }
        }
        int s = 0;
        for (int i = x1, j = y1; i <= x2; ++i, ++j) {
            s += grid[i][j];
        }
        if (s != val) {
            return false;
        }
        s = 0;
        for (int i = x1, j = y2; i <= x2; ++i, --j) {
            s += grid[i][j];
        }
        if (s != val) {
            return false;
        }
        return true;
    }
};
