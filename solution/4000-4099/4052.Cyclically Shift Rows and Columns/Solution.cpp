// clang-format off
// ============================================================================
// 4052. 行列循环移位 - 方法一：模拟
// 【题目描述】
// 给你一个整数 n、一个大小为 n x n 的二维整数数组 grid，以及两个长度均为 n 的整数数组 rowShift 和 colShift，其中：
//
// - rowShift[i] 表示将 grid 的第 i 行向左 循环移位 的位数。
//
// - colShift[j] 表示将 grid 的第 j 列向上 循环移位 的位数。
//
// 首先按照 rowShift 对每一行进行循环移位，然后按照 colShift 对每一列进行循环移位。
//
// 返回完成所有移位操作后的网格。
//
// 将第 i 行向左 循环移位 k 位时，只移动该行。原本位于第 j 列的元素会移动到第 (j - k + n) % n 列，其余各行保持不变。
//
// 将第 j 列向上 循环移位 k 位时，只移动该列。原本位于第 i 行的元素会移动到第 (i - k + n) % n 行，其余各列保持不变。
//
// 示例 1：
//
// 输入： n = 2, grid = [[1,2],[3,4]], rowShift = [1,0], colShift = [0,1]
//
// 输出： [[2,4],[3,1]]
//
// 解释：
//
// grid 的变化过程如下：
//
// [图示见题面]
//
// 示例 2：
//
// 输入： n = 3, grid = [[1,2,3],[4,5,6],[7,8,9]], rowShift = [1,2,0], colShift = [2,2,1]
//
// 输出： [[7,8,5],[2,3,9],[6,4,1]]
//
// 解释：
//
// grid 的变化过程如下：
//
// [图示见题面]
//
// 提示：
//
// - 1 <= n == grid.length == grid[i].length <= 10
//
// - 1 <= grid[i][j] <= 100
//
// - rowShift.length == colShift.length == n
//
// - 0 <= rowShift[i], colShift[i] < n
//
// 【算法思路】
// 严格按题意分两步模拟：先对每一行执行循环左移，将 grid[i][j] 放入中间矩阵 t[i][(j - rowShift[i] + n) % n]。
// 再对中间矩阵 t 的每一列执行循环上移，将 t[i][j] 放入答案矩阵 ans[(i - colShift[j] + n) % n][j]。因为列移位基于行移位后的新列下标，使用中间矩阵可清晰隔离两步操作。
// 【图示推演】
// 示例: grid = [[1, 2], [3, 4]], rowShift = [1, 0], colShift = [0, 1]
// 步骤1 行左移: 第0行左移1位 -> [2, 1], 第1行左移0位 -> [3, 4]
// 中间矩阵 t = [[2, 1], [3, 4]]
// 步骤2 列上移: 第0列上移0位 -> [2, 3], 第1列上移1位 -> [4, 1]
// 最终答案 ans = [[2, 4], [3, 1]]
// 【复杂度分析】
// 时间复杂度：O(n^2)，空间复杂度：O(n^2)，其中 n 为网格边长。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> cyclicShift(int n, vector<vector<int>>& grid, vector<int>& rowShift, vector<int>& colShift) {
        // 创建中间矩阵 t 存放所有行循环左移后的结果
        vector<vector<int>> t(n, vector<int>(n));
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // 第 i 行元素向左循环移位 rowShift[i] 位
                t[i][(j - rowShift[i] + n) % n] = grid[i][j];
            }
        }
        vector<vector<int>> ans(n, vector<int>(n));
        for (int j = 0; j < n; j++) {
            for (int i = 0; i < n; i++) {
                // 第 j 列元素向上循环移位 colShift[j] 位写入答案
                ans[(i - colShift[j] + n) % n][j] = t[i][j];
            }
        }
        return ans;
    }
};
