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

function checkIfPrerequisite(n: number, prerequisites: number[][], queries: number[][]): boolean[] {
    const f = Array.from({ length: n }, () => Array(n).fill(false));
    // 初始化直接先修关系矩阵
    prerequisites.forEach(([a, b]) => (f[a][b] = true));
    for (let k = 0; k < n; ++k) {
        for (let i = 0; i < n; ++i) {
            for (let j = 0; j < n; ++j) {
                // Floyd 枚举中转点 k 计算全源可达性
                f[i][j] ||= f[i][k] && f[k][j];
            }
        }
    }
    return queries.map(([a, b]) => f[a][b]);
}
