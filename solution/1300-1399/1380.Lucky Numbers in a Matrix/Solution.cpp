// clang-format off
// ============================================================================
// 1380. 矩阵中的幸运数 - 方法一：维护行最小值和列最大值
// 【算法思路】
// 幸运数需同时满足「所在行最小」且「所在列最大」，由于矩阵中所有元素互不相同，只需分别预处理出每行的最小值与每列的最大值。
// 第一次遍历矩阵更新数组 rows[i]（第 i 行最小值）和 cols[j]（第 j 列最大值）。
// 第二次遍历所有位置 (i, j)，若 rows[i] == cols[j]，说明该元素既是行最小又是列最大，加入答案列表。
// 【图示推演】
// matrix = [[3,  7,  8],     rows (行最小): [3, 9, 15]
//           [9, 11, 13],     cols (列最大): [15, 16, 17]
//           [15,16, 17]]
// 枚举 (i, j): 仅 (2, 0) 满足 rows[2] == cols[0] == 15 -> 答案 [15]
// 【复杂度分析】
// 时间复杂度：O(m * n)，遍历矩阵两次。
// 空间复杂度：O(m + n)，用于存储每行最小值和每列最大值。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> luckyNumbers(vector<vector<int>>& matrix) {
        int m = matrix.size(), n = matrix[0].size();
        int rows[m];
        int cols[n];
        // 行最小值数组初始化为较大值，列最大值数组初始化为 0
        memset(rows, 0x3f, sizeof(rows));
        memset(cols, 0, sizeof(cols));
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 同步更新第 i 行最小值与第 j 列最大值
                rows[i] = min(rows[i], matrix[i][j]);
                cols[j] = max(cols[j], matrix[i][j]);
            }
        }
        vector<int> ans;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 因元素互异，rows[i] == cols[j] 即说明该位置为幸运数
                if (rows[i] == cols[j]) {
                    ans.push_back(rows[i]);
                }
            }
        }
        return ans;
    }
};