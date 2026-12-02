// clang-format off
// ============================================================================
// 1314. 矩阵区域和 - 方法一：二维前缀和
// 【算法思路】
// 预处理 (m + 1) x (n + 1) 的二维前缀和数组 s，其中 s[i][j] 表示矩阵左上角 (0, 0) 到 (i-1, j-1) 的子矩阵元素和。
// 对每个位置 (i, j)，将其邻域边界裁剪到矩阵范围内得到 [x1, x2] x [y1, y2]，利用二维容斥公式 O(1) 计算该子矩阵和。
// 【图示推演】
// 二维前缀和容斥计算区域 [x1..x2, y1..y2]：
//   (0,0) -------- (0,y1) -------- (0,y2+1)
//     |     +s[x1][y1]  |   -s[x1][y2+1]  |
//   (x1,0) ------- (x1,y1) ------- (x1,y2+1)
//     |   -s[x2+1][y1]  |   [目标区域]    |
//   (x2+1,0) ----- (x2+1,y1) ----- (x2+1,y2+1)
// 【复杂度分析】
// 时间复杂度：O(mn)，预处理二维前缀和与填充答案矩阵均只需遍历一次。
// 空间复杂度：O(mn)，用于存储二维前缀和数组 s。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> matrixBlockSum(vector<vector<int>>& mat, int k) {
        int m = mat.size();
        int n = mat[0].size();

        vector<vector<int>> s(m + 1, vector<int>(n + 1));
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 递推构建二维前缀和数组 s
                s[i + 1][j + 1] = s[i][j + 1] + s[i + 1][j] - s[i][j] + mat[i][j];
            }
        }

        vector<vector<int>> ans(m, vector<int>(n));
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 将查询窗口 [i-k, i+k] x [j-k, j+k] 裁剪至合法边界
                int x1 = max(i - k, 0);
                int y1 = max(j - k, 0);
                int x2 = min(m - 1, i + k);
                int y2 = min(n - 1, j + k);
                // 利用四点容斥 O(1) 求子矩阵区域和
                ans[i][j] = s[x2 + 1][y2 + 1] - s[x1][y2 + 1] - s[x2 + 1][y1] + s[x1][y1];
            }
        }
        return ans;
    }
};