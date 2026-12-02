// clang-format off
// ============================================================================
// 885. 螺旋矩阵 III - 方法一：按步长规律模拟
//
// 【算法思路】
// 从 (rStart, cStart) 出发，按「东 -> 南 -> 西 -> 北」顺时针螺旋行走，各段步长呈现出 1, 1, 2, 2, 3, 3, ... 的严格规律（即每走完两个方向，步长加 1）。
// 每次移动一步后检查当前坐标是否落在 [0, rows) x [0, cols) 的网格边界内：若在界内则加入答案数组；当收集到 rows * cols 个有效坐标时立即返回。
//
// 【图示推演】
// 示例：rows = 1, cols = 4, rStart = 0, cStart = 0
// 起点：(0,0) -> ans=[(0,0)]
// k=1 东1步: (0,1) 在界内 -> ans=[(0,0),(0,1)]
// k=1 南1步: (1,1) 越界忽略
// k=2 西2步: (1,0), (1,-1) 越界忽略
// k=2 北2步: (0,-1), (-1,-1) 越界忽略
// k=3 东3步: (-1,0), (-1,1), (-1,2) 越界忽略
// ... 继续螺旋，依次在界内收集 (0,2), (0,3)，满 4 个点返回
//
// 【复杂度分析】
// - 时间复杂度：O(max(rows, cols)^2)，螺旋覆盖整个网格所需的总步数为最大边长的平方级。
// - 空间复杂度：O(1)（不计返回结果数组所占用的 O(rows * cols) 空间）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> spiralMatrixIII(int rows, int cols, int rStart, int cStart) {
        int cnt = rows * cols;
        vector<vector<int>> ans;
        ans.push_back({rStart, cStart});
        if (cnt == 1) return ans;
        for (int k = 1;; k += 2) {
            // 一轮螺旋四个方向：东走 k 步、南走 k 步、西走 k+1 步、北走 k+1 步
            vector<vector<int>> dirs = {{0, 1, k}, {1, 0, k}, {0, -1, k + 1}, {-1, 0, k + 1}};
            for (auto& dir : dirs) {
                int r = dir[0], c = dir[1], dk = dir[2];
                while (dk-- > 0) {
                    rStart += r;
                    cStart += c;
                    // 仅当当前坐标落在网格范围内时才记入答案
                    if (rStart >= 0 && rStart < rows && cStart >= 0 && cStart < cols) {
                        ans.push_back({rStart, cStart});
                        // 收集满 rows * cols 个网格点后立即返回
                        if (ans.size() == cnt) return ans;
                    }
                }
            }
        }
    }
};