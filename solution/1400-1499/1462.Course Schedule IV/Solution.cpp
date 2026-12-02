// clang-format off
// ============================================================================
// 1462. 课程表 IV - 方法一：Floyd 算法
// 【算法思路】
// 判断课程 u 是否为课程 v 的先修课程，本质上是求有向图的传递闭包（全源可达性）。
// 使用布尔矩阵 f[i][j] 记录 i 能否到达 j，通过 Floyd 三重循环枚举中转点 k，若 f[i][k] 且 f[k][j] 则置 f[i][j] 为 true，之后 O(1) 回答每次查询。
// 【图示推演】
// 先修关系: 0 -> 1, 1 -> 2
// 初始矩阵: f[0][1] = true, f[1][2] = true
// 枚举中转点 k = 1: f[0][1] && f[1][2] 成立 -> f[0][2] = true
// 查询 [0, 2] -> 直接查表得 true
// 【复杂度分析】
// 时间复杂度：O(n^3 + q)，空间复杂度：O(n^2)，其中 n 为课程数，q 为查询数。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<bool> checkIfPrerequisite(int n, vector<vector<int>>& prerequisites, vector<vector<int>>& queries) {
        bool f[n][n];
        memset(f, false, sizeof(f));
        for (auto& p : prerequisites) {
            // 根据直接先修关系初始化可达矩阵
            f[p[0]][p[1]] = true;
        }
        for (int k = 0; k < n; ++k) {
            for (int i = 0; i < n; ++i) {
                for (int j = 0; j < n; ++j) {
                    // Floyd 传递闭包：若 i 可达 k 且 k 可达 j，则 i 可达 j
                    f[i][j] |= (f[i][k] && f[k][j]);
                }
            }
        }
        vector<bool> ans;
        for (auto& q : queries) {
            // O(1) 查表回答每组查询
            ans.push_back(f[q[0]][q[1]]);
        }
        return ans;
    }
};