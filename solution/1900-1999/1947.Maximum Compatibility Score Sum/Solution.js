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

/**
 * @param {number[][]} students
 * @param {number[][]} mentors
 * @return {number}
 */
var maxCompatibilitySum = function (students, mentors) {
    let ans = 0;
    const m = students.length;
    const vis = Array(m).fill(false);
    const g = Array.from({ length: m }, () => Array(m).fill(0));

    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < m; ++j) {
            for (let k = 0; k < students[i].length; ++k) {
                if (students[i][k] === mentors[j][k]) {
                    // 预处理每对学生与导师的兼容性评分矩阵 g
                    g[i][j]++;
                }
            }
        }
    }

    const dfs = function (i, s) {
        // 所有学生分配完毕，更新最大评分和
        if (i >= m) {
            ans = Math.max(ans, s);
            return;
        }
        for (let j = 0; j < m; ++j) {
            if (!vis[j]) {
                // 回溯枚举未分配的导师 j
                vis[j] = true;
                dfs(i + 1, s + g[i][j]);
                vis[j] = false;
            }
        }
    };

    dfs(0, 0);
    return ans;
};
