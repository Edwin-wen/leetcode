// clang-format off
// ============================================================================
// 566. 重塑矩阵 - 方法一：模拟（行优先下标映射）
//
// 【算法思路】
// 先检查原矩阵元素总数 m * n 是否等于目标矩阵大小 r * c，若不等则无法重塑，直接返回原矩阵。
// 可行时按行优先一维序号 i in [0, mn) 映射：原位置 (i / n, i % n) 搬运到目标位置 (i / c, i % c)。
//
// 【图示推演】
//   mat (2x2): [[1, 2], [3, 4]]  --展平-->  [1, 2, 3, 4]
//   i=0: mat[0][0]=1 -> ans[0][0]   i=2: mat[1][0]=3 -> ans[0][2]
//   i=1: mat[0][1]=2 -> ans[0][1]   i=3: mat[1][1]=4 -> ans[0][3]
//   重塑为 1x4: [[1, 2, 3, 4]]
//
// 【复杂度分析】
// 时间复杂度 O(rc)，空间复杂度 O(1)（不计返回结果矩阵空间）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> matrixReshape(vector<vector<int>>& mat, int r, int c) {
        int m = mat.size(), n = mat[0].size();
        // 元素总数不匹配时无法重塑，返回原矩阵
        if (m * n != r * c) {
            return mat;
        }
        vector<vector<int>> ans(r, vector<int>(c));
        // 按行优先一维序号将 (i/n, i%n) 映射至 (i/c, i%c)
        for (int i = 0; i < m * n; ++i) {
            ans[i / c][i % c] = mat[i / n][i % n];
        }
        return ans;
    }
};