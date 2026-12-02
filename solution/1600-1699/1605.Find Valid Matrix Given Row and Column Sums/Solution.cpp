// clang-format off
// ============================================================================
// 1605. 给定行和列的和求可行矩阵 - 方法一：贪心 + 构造
//
// 【算法思路】
// 题目保证 sum(rowSum) == sum(colSum) 且存在可行非负矩阵，因此可以逐格贪心构造。
// 遍历每个位置 (i, j)，在不超过当前行剩余和 rowSum[i] 与当前列剩余和 colSum[j] 的前提下，尽可能填入最大值 x = min(rowSum[i], colSum[j])。
// 随后同时扣减 rowSum[i] -= x 与 colSum[j] -= x，此时至少有一行或一列的剩余和归零，且剩余子问题依然满足行总和等于列总和，归纳可得最终矩阵完全满足约束。
//
// 【图示推演】
// 以 rowSum = [3, 8], colSum = [4, 7] 为例：
//   (0,0): x = min(3, 4) = 3 -> ans[0][0]=3, rowSum=[0,8], colSum=[1,7]
//   (0,1): x = min(0, 7) = 0 -> ans[0][1]=0, rowSum=[0,8], colSum=[1,7]
//   (1,0): x = min(8, 1) = 1 -> ans[1][0]=1, rowSum=[0,7], colSum=[0,7]
//   (1,1): x = min(7, 7) = 7 -> ans[1][1]=7, rowSum=[0,0], colSum=[0,0]
//   得到可行矩阵 [[3, 0], [1, 7]]。
//
// 【复杂度分析】
// 时间复杂度：O(mn)，遍历矩阵的每一个位置进行常数次更新。
// 空间复杂度：O(1)（不计返回矩阵 ans 所占用的 O(mn) 空间）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> restoreMatrix(vector<int>& rowSum, vector<int>& colSum) {
        int m = rowSum.size(), n = colSum.size();
        vector<vector<int>> ans(m, vector<int>(n));
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 贪心填入当前行、列剩余和的较小值
                int x = min(rowSum[i], colSum[j]);
                ans[i][j] = x;
                // 同步扣减第 i 行的剩余和
                rowSum[i] -= x;
                // 同步扣减第 j 列的剩余和
                colSum[j] -= x;
            }
        }
        return ans;
    }
};