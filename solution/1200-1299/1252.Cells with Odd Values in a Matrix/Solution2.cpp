// clang-format off
// ============================================================================
// 1252. 奇数值单元格的数目 - 方法二：空间优化
//
// 【算法思路】
// 矩阵中单元格 (i, j) 的最终值恰好等于第 i 行被加 1 的次数与第 j 列被加 1 的次数之和，即 row[i] + col[j]。
// 因此无需维护二维矩阵，只需用长度为 m 的数组 row 和长度为 n 的数组 col 分别累计每行、每列的增量次数。
// 最后枚举所有 (i, j)，统计 (row[i] + col[j]) % 2 == 1 的单元格数量即可。
//
// 【图示推演】
// m = 2, n = 3, indices = [[0,1], [1,1]]
// 累计行列增量: row = [1, 1], col = [0, 2, 0]
// 各格奇偶: row[i]+col[j] 分别为 [1,3,1] 和 [1,3,1] -> 奇数共 6 个
//
// 【复杂度分析】
// 时间复杂度：O(k + m * n)，其中 k 为 indices 的长度。
// 空间复杂度：O(m + n)，仅需两个一维计数数组。
// ============================================================================
// clang-format on

class Solution {
public:
    int oddCells(int m, int n, vector<vector<int>>& indices) {
        vector<int> row(m);
        vector<int> col(n);
        for (auto& e : indices) {
            int r = e[0], c = e[1];
            // 仅记录第 r 行与第 c 列的增量次数
            row[r]++;
            col[c]++;
        }
        int ans = 0;
        for (int i : row) {
            for (int j : col) {
                // 单元格 (i, j) 的最终值为 row[i] + col[j]，累加其奇偶性
                ans += (i + j) % 2;
            }
        }
        // 返回奇数值单元格总数
        return ans;
    }
};