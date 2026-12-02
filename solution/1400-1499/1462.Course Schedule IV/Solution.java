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
    public List<Boolean> checkIfPrerequisite(int n, int[][] prerequisites, int[][] queries) {
        boolean[][] f = new boolean[n][n];
        for (var p : prerequisites) {
            // 初始化直接先修边
            f[p[0]][p[1]] = true;
        }
        for (int k = 0; k < n; ++k) {
            for (int i = 0; i < n; ++i) {
                for (int j = 0; j < n; ++j) {
                    // 枚举中转点 k，合并间接可达关系
                    f[i][j] |= f[i][k] && f[k][j];
                }
            }
        }
        List<Boolean> ans = new ArrayList<>();
        for (var q : queries) {
            // 查表收集每个查询的布尔结果
            ans.add(f[q[0]][q[1]]);
        }
        return ans;
    }
}