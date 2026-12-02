// clang-format off
// ============================================================================
// 311. 稀疏矩阵的乘法 - 方法一：直接模拟矩阵乘法
//
// 【算法思路】
// 设 mat1 为 m x k 矩阵，mat2 为 k x n 矩阵，乘积结果 ans 为 m x n 矩阵。
// 根据矩阵乘法的定义，结果矩阵第 i 行第 j 列的元素等于 mat1 第 i 行与 mat2 第 j 列的内积：
//   ans[i][j] = sum_{p=0}^{k-1} mat1[i][p] * mat2[p][j]
// 使用三层循环直接累加计算即可，在本题规模（m, n, k <= 100）下完全满足时间要求。
//
// 【图示推演】
// 示例：mat1 = [[1,0,0], [-1,0,3]] (2x3), mat2 = [[7,0,0], [0,0,0], [0,0,1]] (3x3)
// ans[0][0] = 1*7 + 0*0 + 0*0 = 7;  ans[0][1]=0;  ans[0][2]=0
// ans[1][0] = (-1)*7 + 0*0 + 3*0 = -7;  ans[1][2] = (-1)*0 + 0*0 + 3*1 = 3
// 输出 [[7,0,0], [-7,0,3]]
//
// 【复杂度分析】
// - 时间复杂度：O(mnk)，三层嵌套循环遍历全部 (i, j, k) 组合。
// - 空间复杂度：O(mn)（若不计输出矩阵则为 O(1)）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> multiply(vector<vector<int>>& mat1, vector<vector<int>>& mat2) {
        int m = mat1.size(), n = mat2[0].size();
        vector<vector<int>> ans(m, vector<int>(n));
        // 三重循环按矩阵乘法定义累加内积 ans[i][j] += mat1[i][k] * mat2[k][j]
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                for (int k = 0; k < mat2.size(); ++k) {
                    // 计算第 i 行与第 j 列在第 k 维上的乘积贡献
                    ans[i][j] += mat1[i][k] * mat2[k][j];
                }
            }
        }
        return ans;
    }
};