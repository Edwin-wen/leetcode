// clang-format off
// ============================================================================
// 3047. 求交集区域内的最大正方形面积 - 方法一：枚举
//
// 【算法思路】
// 正方形必须完全落在某两个矩形的交集内，其最大边长受交集矩形的宽和高中的较小值限制。
// 枚举所有矩形对 (i, j)（i < j）：
//   交集宽度 w = min(x2, x4) - max(x1, x3)
//   交集高度 h = min(y2, y4) - max(y1, y3)
// 取边长 e = min(w, h)，若 e > 0，则两矩形存在正面积交集，用 e * e（64 位整数）更新最大面积。
//
// 【图示推演】
// 以矩形 0: [1,1]..[3,3] 与矩形 1: [2,2]..[4,4] 为例：
//   交集左下角 = (max(1,2), max(1,2)) = (2, 2)
//   交集右上角 = (min(3,4), min(3,4)) = (3, 3)
//   w = 3 - 2 = 1, h = 3 - 2 = 1 -> e = min(1, 1) = 1 -> 面积 1 * 1 = 1。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为矩形数量，枚举所有矩形对。
// 空间复杂度：O(1)，仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
public:
    long long largestSquareArea(vector<vector<int>>& bottomLeft, vector<vector<int>>& topRight) {
        long long ans = 0;
        for (int i = 0; i < bottomLeft.size(); ++i) {
            int x1 = bottomLeft[i][0], y1 = bottomLeft[i][1];
            int x2 = topRight[i][0], y2 = topRight[i][1];
            for (int j = i + 1; j < bottomLeft.size(); ++j) {
                int x3 = bottomLeft[j][0], y3 = bottomLeft[j][1];
                int x4 = topRight[j][0], y4 = topRight[j][1];
                // 计算两个矩形交集区域的宽度 w 与高度 h
                int w = min(x2, x4) - max(x1, x3);
                int h = min(y2, y4) - max(y1, y3);
                // 能放入交集的最大正方形边长受宽、高中较小者限制
                int e = min(w, h);
                if (e > 0) {
                    // 用 64 位整数计算正方形面积并更新最大值
                    ans = max(ans, 1LL * e * e);
                }
            }
        }
        return ans;
    }
};