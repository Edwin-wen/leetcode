// clang-format off
// ============================================================================
// 311. 稀疏矩阵的乘法 - 方法二：稀疏非零元素预处理
//
// 【算法思路】
// 稀疏矩阵中大部分元素为 0，直接三重循环会浪费大量时间在乘以 0 的无效运算上。
// 先编写辅助函数 f(mat) 将二维矩阵压缩为每行的非零三元组列表（记录非零元素的「列下标」和「数值」）：g1[i] 存 mat1 第 i 行的非零项 (k, x)，g2[k] 存 mat2 第 k 行的非零项 (j, y)。
// 随后仅遍历 g1[i] 中的每个非零项 (k, x)，匹配 g2[k] 中的每个非零项 (j, y)，将乘积 x * y 直接累加到 ans[i][j] 中，从而完全跳过零元素。
//
// 【图示推演】
// 示例：mat1=[[1,0,0],[-1,0,3]], mat2=[[7,0,0],[0,0,0],[0,0,1]]
// 压缩非零表：g1[0]=[(0,1)], g1[1]=[(0,-1),(2,3)];  g2[0]=[(0,7)], g2[1]=[], g2[2]=[(2,1)]
// i=0: g1[0] 取 (0,1) x g2[0] (0,7) -> ans[0][0] += 7
// i=1: g1[1] 取 (0,-1) x g2[0] (0,7) -> ans[1][0] += -7; 取 (2,3) x g2[2] (2,1) -> ans[1][2] += 3
//
// 【复杂度分析】
// - 时间复杂度：最坏 O(mnk)（稠密时），实际正比于有效非零乘法次数与预处理 O(mk + kn) 之和。
// - 空间复杂度：O(mk + kn + mn)，存储两个矩阵的非零元素压缩列表及输出矩阵。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> multiply(vector<vector<int>>& mat1, vector<vector<int>>& mat2) {
        int m = mat1.size(), n = mat2[0].size();
        vector<vector<int>> ans(m, vector<int>(n));
        // 分别提取 mat1 与 mat2 每行的非零元素列表 g1、g2
        auto g1 = f(mat1), g2 = f(mat2);
        for (int i = 0; i < m; ++i) {
            // 仅配对非零元素 (k, x) 与 g2[k] 中的 (j, y)，跳过所有零元乘法
            for (auto& [k, x] : g1[i]) {
                for (auto& [j, y] : g2[k]) {
                    ans[i][j] += x * y;
                }
            }
        }
        return ans;
    }

    vector<vector<pair<int, int>>> f(vector<vector<int>>& mat) {
        int m = mat.size(), n = mat[0].size();
        vector<vector<pair<int, int>>> g(m);
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 预处理压缩：仅保留非零值及其列索引
                if (mat[i][j]) {
                    g[i].emplace_back(j, mat[i][j]);
                }
            }
        }
        return g;
    }
};