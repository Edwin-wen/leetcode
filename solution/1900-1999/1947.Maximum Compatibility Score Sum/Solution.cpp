// clang-format off
// ============================================================================
// 1947. 最大兼容性评分和 - 方法一：预处理 + 回溯搜索
//
// 【算法思路】
// 首先预处理兼容性矩阵 g[i][j]，表示第 i 名学生与第 j 名导师答案相同的题目数。
// 由于学生与导师数量 m <= 8，全排列总数最多 8! = 40320，可直接用回溯枚举学生与导师的一一配对方案。
// 定义 dfs(i, s) 表示正在为第 i 名学生分配导师、当前累计评分为 s；用 vis 数组标记已被占用的导师，搜索完所有学生时更新最大评分和。
//
// 【图示推演】
// 以示例 1（m = 3）为例，预处理兼容性矩阵 g：
//   g = [[2, 1, 3], [2, 2, 1], [1, 3, 0]]
//   回溯尝试配对：学生0→导师2(3) + 学生1→导师0(2) + 学生2→导师1(3) = 8
// 所有 3! = 6 种配对中最大和为 8。
//
// 【复杂度分析】
// 时间复杂度：O(m^2 * n + m!)，预处理矩阵耗时 O(m^2 * n)，回溯枚举全排列耗时 O(m!)。
// 空间复杂度：O(m^2)，用于存储兼容性矩阵 g、访问数组 vis 及递归栈。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxCompatibilitySum(vector<vector<int>>& students, vector<vector<int>>& mentors) {
        int m = students.size();
        int n = students[0].size();
        vector<vector<int>> g(m, vector<int>(m));
        vector<bool> vis(m);
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < m; ++j) {
                for (int k = 0; k < n; ++k) {
                    // 预处理学生 i 与导师 j 的兼容性评分 g[i][j]
                    g[i][j] += students[i][k] == mentors[j][k];
                }
            }
        }
        int ans = 0;
        auto dfs = [&](this auto&& dfs, int i, int s) {
            // 所有学生分配完毕，更新最大兼容性评分和
            if (i >= m) {
                ans = max(ans, s);
                return;
            }
            for (int j = 0; j < m; ++j) {
                // 枚举尚未分配的导师 j，递归并在返回时回溯撤销标记
                if (!vis[j]) {
                    vis[j] = true;
                    dfs(i + 1, s + g[i][j]);
                    vis[j] = false;
                }
            }
        };
        dfs(0, 0);
        return ans;
    }
};
