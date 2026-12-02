// clang-format off
// ============================================================================
// 1252. 奇数值单元格的数目 - 方法三：数学优化
//
// 【算法思路】
// 在方法二的基础上，单元格 (i, j) 的值 row[i] + col[j] 为奇数，当且仅当 row[i] 与 col[j] 一奇一偶。
// 分别统计 row 中的奇数个数 cnt1（偶数为 m - cnt1）以及 col 中的奇数个数 cnt2（偶数为 n - cnt2）。
// 根据乘法原理，奇数值单元格总数直接等于 cnt1 * (n - cnt2) + cnt2 * (m - cnt1)，无需枚举二维矩阵。
//
// 【图示推演】
// m = 2, n = 3, row = [1, 1], col = [0, 2, 0]
// 奇行数 cnt1 = 2, 偶行数 = 0; 奇列数 cnt2 = 0, 偶列数 = 3
// 答案 = 2 * (3 - 0) + 0 * (2 - 2) = 6
//
// 【复杂度分析】
// 时间复杂度：O(k + m + n)，其中 k 为 indices 的长度。
// 空间复杂度：O(m + n)，用于存储行列增量数组。
// ============================================================================
// clang-format on

class Solution {
public:
    int oddCells(int m, int n, vector<vector<int>>& indices) {
        vector<int> row(m);
        vector<int> col(n);
        for (auto& e : indices) {
            int r = e[0], c = e[1];
            // 累计每行、每列被加 1 的次数
            row[r]++;
            col[c]++;
        }
        int cnt1 = 0, cnt2 = 0;
        for (int v : row) {
            // 分别统计行数组与列数组中的奇数个数 cnt1、cnt2
            cnt1 += v % 2;
        }
        for (int v : col) {
            cnt2 += v % 2;
        }
        // 奇行配偶列 + 偶行配奇列，直接算出奇数单元格总数
        return cnt1 * (n - cnt2) + cnt2 * (m - cnt1);
    }
};