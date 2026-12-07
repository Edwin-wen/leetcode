// clang-format off
// ============================================================================
// 1605. 给定行和列的和求可行矩阵 - 方法一：贪心 + 构造
//
// 【题目描述】
// 给你两个非负整数数组 rowSum 和 colSum ，其中 rowSum[i] 是二维矩阵中第 i 行元素的和， colSum[j] 是第 j 列元素的和。换言之你不知道矩阵里的每个元素，但是你知道每一行和每一列的和。
//
// 请找到大小为 rowSum.length x colSum.length 的任意 非负整数 矩阵，且该矩阵满足 rowSum 和 colSum 的要求。
//
// 请你返回任意一个满足题目要求的二维矩阵，题目保证存在 至少一个 可行矩阵。
//
// 示例 1：
//
// 输入：rowSum = [3,8], colSum = [4,7]
// 输出：[[3,0],
// [1,7]]
// 解释：
// 第 0 行：3 + 0 = 3 == rowSum[0]
// 第 1 行：1 + 7 = 8 == rowSum[1]
// 第 0 列：3 + 1 = 4 == colSum[0]
// 第 1 列：0 + 7 = 7 == colSum[1]
// 行和列的和都满足题目要求，且所有矩阵元素都是非负的。
// 另一个可行的矩阵为：[[1,2],
// [3,5]]
//
// 示例 2：
//
// 输入：rowSum = [5,7,10], colSum = [8,6,8]
// 输出：[[0,5,0],
// [6,1,0],
// [2,0,8]]
//
// 示例 3：
//
// 输入：rowSum = [14,9], colSum = [6,9,8]
// 输出：[[0,9,5],
// [6,0,3]]
//
// 示例 4：
//
// 输入：rowSum = [1,0], colSum = [1]
// 输出：[[1],
// [0]]
//
// 示例 5：
//
// 输入：rowSum = [0], colSum = [0]
// 输出：[[0]]
//
// 提示：
//
// - 1 <= rowSum.length, colSum.length <= 500
//
// - 0 <= rowSum[i], colSum[i] <= 10^8
//
// - sum(rowSum) == sum(colSum)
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