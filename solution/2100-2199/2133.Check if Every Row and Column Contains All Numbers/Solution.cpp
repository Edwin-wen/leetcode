// clang-format off
// ============================================================================
// 2133. 检查是否每一行每一列都包含全部整数 - 方法一：哈希表 / 布尔标记数组
// 【算法思路】
// 题目保证矩阵中所有元素均在 [1, n] 范围内，因此某一行或某一列恰好包含 1..n 的全部整数，当且仅当该行或该列中不存在重复元素。
// 分别遍历每一行和每一列，使用布尔数组（或哈希集合）记录已出现的数字，一旦发现重复立即返回 false；全部通过则返回 true。
// 【图示推演】
// 以 matrix = [[1,2,3],[3,1,2],[2,3,1]] (n = 3) 为例：
//   逐行检查: [1,2,3], [3,1,2], [2,3,1] 均无重复
//   逐列检查: [1,3,2], [2,1,3], [3,2,1] 均无重复 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n^2)，空间复杂度：O(n)，其中 n 为矩阵的边长。
// ============================================================================
// clang-format on

class Solution {
public:
    bool checkValid(vector<vector<int>>& matrix) {
        int n = matrix.size();
        bool vis[n + 1];
        for (const auto& row : matrix) {
            // 每行重置访问标记数组，检查是否存在重复元素
            memset(vis, false, sizeof(vis));
            for (int x : row) {
                if (vis[x]) {
                    return false;
                }
                vis[x] = true;
            }
        }
        for (int j = 0; j < n; ++j) {
            // 每列重置访问标记数组，检查是否存在重复元素
            memset(vis, false, sizeof(vis));
            for (int i = 0; i < n; ++i) {
                if (vis[matrix[i][j]]) {
                    // 当前列出现重复数字，不构成 1..n 排列
                    return false;
                }
                vis[matrix[i][j]] = true;
            }
        }
        return true;
    }
};
