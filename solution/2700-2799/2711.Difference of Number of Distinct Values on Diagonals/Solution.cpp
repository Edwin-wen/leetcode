// clang-format off
// ============================================================================
// 2711. 对角线上不同值的数量差 - 方法一：模拟
//
// 【算法思路】
// 矩阵尺寸 m, n <= 50，可以直接按题意对每个单元格 (i, j) 分别向左上与右下两条对角线方向模拟扫描。
// 使用哈希集合分别统计左上对角线不同元素个数 tl 与右下对角线不同元素个数 br，将 |tl - br| 填入答案矩阵。
//
// 【图示推演】
// 以 grid = [[1,2,3],[3,1,5],[3,2,1]] 中单元格 (1, 1) 为例：
//   左上对角线: (0,0)=1 -> 集合 {1}, tl = 1
//   右下对角线: (2,2)=1 -> 集合 {1}, br = 1
//   ans[1][1] = |1 - 1| = 0
//
// 【复杂度分析】
// 时间复杂度：O(m * n * min(m, n))，每个单元格沿对角线最多扫描 min(m, n) 步。
// 空间复杂度：O(min(m, n))，不计返回矩阵，哈希集合最多存 min(m, n) 个元素。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> differenceOfDistinctValues(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        vector<vector<int>> ans(m, vector<int>(n));
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                int x = i, y = j;
                unordered_set<int> s;
                // 向左上方向扫描对角线并统计不同值
                while (x > 0 && y > 0) {
                    s.insert(grid[--x][--y]);
                }
                int tl = s.size();
                x = i;
                y = j;
                s.clear();
                // 向右下方向扫描对角线并统计不同值
                while (x < m - 1 && y < n - 1) {
                    s.insert(grid[++x][++y]);
                }
                int br = s.size();
                // 计算两条对角线不同值数量的绝对差
                ans[i][j] = abs(tl - br);
            }
        }
        return ans;
    }
};