// clang-format off
// ============================================================================
// 4052. 行列循环移位 - 方法一：模拟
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
