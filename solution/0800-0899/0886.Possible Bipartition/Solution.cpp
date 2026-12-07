// clang-format off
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
// clang-format on

class Solution {
public:
    bool possibleBipartition(int n, vector<vector<int>>& dislikes) {
        unordered_map<int, vector<int>> g;
        for (auto& e : dislikes) {
            // 将 1-based 编号转为 0-based 并建立无向邻接表
            int a = e[0] - 1, b = e[1] - 1;
            g[a].push_back(b);
            g[b].push_back(a);
        }
        vector<int> color(n);
        function<bool(int, int)> dfs = [&](int i, int c) -> bool {
            color[i] = c;
            for (int j : g[i]) {
                // 对未染色邻居染相反颜色 3 - c 并递归检查
                if (!color[j] && !dfs(j, 3 - c)) return false;
                // 若邻居与当前节点同色，说明存在奇环，无法二分
                if (color[j] == c) return false;
            }
            return true;
        };
        for (int i = 0; i < n; ++i) {
            if (!color[i] && !dfs(i, 1)) return false;
        }
        return true;
    }
};
