// ============================================================================
// 886. 可能的二分法 - 方法一：DFS 染色法
//
// 【题目描述】
// 给定一组 n 人（编号为 1, 2, ..., n）， 我们想把每个人分进任意大小的两组。每个人都可能不喜欢其他人，那么他们不应该属于同一组。
//
// 给定整数 n 和数组 dislikes ，其中 dislikes[i] = [a_i, b_i] ，表示不允许将编号为 a_i 和 b_i的人归入同一组。当可以用这种方法将所有人分进两组时，返回 true；否则返回 false。
//
// 示例 1：
//
// 输入：n = 4, dislikes = [[1,2],[1,3],[2,4]]
// 输出：true
// 解释：group1 [1,4], group2 [2,3]
//
// 示例 2：
//
// 输入：n = 3, dislikes = [[1,2],[1,3],[2,3]]
// 输出：false
//
// 示例 3：
//
// 输入：n = 5, dislikes = [[1,2],[2,3],[3,4],[4,5],[1,5]]
// 输出：false
//
// 提示：
//
// - 1 <= n <= 2000
//
// - 0 <= dislikes.length <= 10^4
//
// - dislikes[i].length == 2
//
// - 1 <= dislikes[i][j] <= n
//
// - a_i < b_i
//
// - dislikes 中每一组都 不同
//
// 【算法思路】
// 将每个人视作无向图中的节点，互不喜欢的关系视作无向边，问题等价于判断该图是否为二分图（能否用两种颜色 1 和 2 给所有节点染色，使每条边两端异色）。
// 用 color[i] 记录节点 i 的颜色（0 表示未染色，1 和 2 表示两组）。遍历每个未染色节点，将其染为 1 并 DFS 染其所有邻居为 3 - c；若遇到邻居已染相同颜色则产生奇环冲突返回 false，全部连通块染色成功则返回 true。
//
// 【图示推演】
// 示例：n = 4, dislikes = [[1, 2], [1, 3], [2, 4]]
// 邻接图：1--2--4, 1--3
// 从 1 出发染 1 -> 邻居 2 染 2 -> 邻居 4 染 1
//              -> 邻居 3 染 2
// 所有边两端均异色，无冲突 -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n + m)，其中 n 为人数，m 为不喜欢关系数，每个点和每条边至多访问一次。
// - 空间复杂度：O(n + m)，邻接表、颜色数组与递归栈空间。
// ============================================================================

impl Solution {
    fn dfs(i: usize, v: usize, color: &mut Vec<usize>, g: &Vec<Vec<usize>>) -> bool {
        color[i] = v;
        for &j in (*g[i]).iter() {
            // 使用 v ^ 3 在颜色 1 和 2 之间切换；返回 true 表示发现冲突
            if color[j] == color[i] || (color[j] == 0 && Self::dfs(j, v ^ 3, color, g)) {
                return true;
            }
        }
        false
    }

    pub fn possible_bipartition(n: i32, dislikes: Vec<Vec<i32>>) -> bool {
        let n = n as usize;
        let mut color = vec![0; n + 1];
        let mut g = vec![Vec::new(); n + 1];
        for d in dislikes.iter() {
            let (i, j) = (d[0] as usize, d[1] as usize);
            // 建立 1-based 无向嫌恶关系图
            g[i].push(j);
            g[j].push(i);
        }
        for i in 1..=n {
            // 对每个未染色连通块执行 DFS，发现冲突即返回 false
            if color[i] == 0 && Self::dfs(i, 1, &mut color, &g) {
                return false;
            }
        }
        true
    }
}
