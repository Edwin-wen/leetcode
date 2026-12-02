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

impl Solution {
    pub fn max_compatibility_sum(students: Vec<Vec<i32>>, mentors: Vec<Vec<i32>>) -> i32 {
        let mut ans = 0;
        let m = students.len();
        let mut vis = vec![false; m];
        let mut g = vec![vec![0; m]; m];

        for i in 0..m {
            for j in 0..m {
                for k in 0..students[i].len() {
                    if students[i][k] == mentors[j][k] {
                        // 预处理学生 i 与导师 j 的兼容性评分 g[i][j]
                        g[i][j] += 1;
                    }
                }
            }
        }

        fn dfs(i: usize, s: i32, m: usize, g: &Vec<Vec<i32>>, vis: &mut Vec<bool>, ans: &mut i32) {
            // 所有学生配对完成，更新最大评分和
            if i >= m {
                *ans = (*ans).max(s);
                return;
            }
            for j in 0..m {
                if !vis[j] {
                    // 回溯枚举未占用的导师 j 并恢复访问标记
                    vis[j] = true;
                    dfs(i + 1, s + g[i][j], m, g, vis, ans);
                    vis[j] = false;
                }
            }
        }

        dfs(0, 0, m, &g, &mut vis, &mut ans);
        ans
    }
}
