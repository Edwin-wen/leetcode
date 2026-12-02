// clang-format off
// ============================================================================
// 886. 可能的二分法 - 方法一：DFS 染色法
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
    private List<Integer>[] g;
    private int[] color;

    public boolean possibleBipartition(int n, int[][] dislikes) {
        g = new List[n];
        color = new int[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : dislikes) {
            // 将不喜欢关系构造成无向图邻接表
            int a = e[0] - 1, b = e[1] - 1;
            g[a].add(b);
            g[b].add(a);
        }
        for (int i = 0; i < n; ++i) {
            if (color[i] == 0) {
                if (!dfs(i, 1)) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean dfs(int i, int c) {
        color[i] = c;
        for (int j : g[i]) {
            // 若邻居已染同色，说明无法分为两组
            if (color[j] == c) {
                return false;
            }
            // 对未染色邻居染相反颜色 3 - c 并递归校验
            if (color[j] == 0 && !dfs(j, 3 - c)) {
                return false;
            }
        }
        return true;
    }
}
