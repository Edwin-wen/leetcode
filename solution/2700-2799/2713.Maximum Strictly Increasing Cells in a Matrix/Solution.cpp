// clang-format off
// ============================================================================
// 2713. 矩阵中严格递增的单元格数 - 方法一：排序 + 动态规划
//
// 【算法思路】
// 由于移动要求目标单元格的值严格大于当前单元格，因此可以按单元格数值从小到大分组处理，维护 rowMax[i] 和 colMax[j] 分别表示第 i 行、第 j 列当前已知的最大递增路径长度。
// 对于同一数值的所有位置，先统一根据现有 rowMax、colMax 计算以各位置为终点的最大长度 1 + max(rowMax[i], colMax[j])，再批量写回 rowMax 和 colMax，防止相同数值之间发生非法转移。
//
// 【图示推演】
// 以 mat = [[3, 1], [3, 4]] 为例：
//   值=1: (0,1) -> len=1 -> rowMax=[1,0], colMax=[0,1]
//   值=3: (0,0)->max(1,0)+1=2, (1,0)->max(0,0)+1=1
//         批量更新 -> rowMax=[2,1], colMax=[2,1]
//   值=4: (1,1)->max(1,1)+1=2 -> 最终 ans = 2
//
// 【复杂度分析】
// 时间复杂度：O(m * n * log(m * n))，按值排序分组的时间开销。
// 空间复杂度：O(m * n)，哈希表存储所有单元格坐标。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxIncreasingCells(vector<vector<int>>& mat) {
        int m = mat.size(), n = mat[0].size();
        map<int, vector<pair<int, int>>> g;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 按数值分组记录所有单元格坐标（map 自动按值升序）
                g[mat[i][j]].emplace_back(i, j);
            }
        }
        vector<int> rowMax(m);
        vector<int> colMax(n);
        int ans = 0;
        for (auto& [_, pos] : g) {
            vector<int> mx;
            for (auto& [i, j] : pos) {
                // 计算当前值各位置的最大递增链长，暂存避免同值互相影响
                mx.push_back(max(rowMax[i], colMax[j]) + 1);
                ans = max(ans, mx.back());
            }
            for (int k = 0; k < mx.size(); ++k) {
                auto& [i, j] = pos[k];
                // 批量将当前值的结果更新到行、列最大值数组
                rowMax[i] = max(rowMax[i], mx[k]);
                colMax[j] = max(colMax[j], mx[k]);
            }
        }
        return ans;
    }
};