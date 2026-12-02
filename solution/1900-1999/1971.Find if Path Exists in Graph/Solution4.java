// clang-format off
// ============================================================================
// 1971. 寻找图中是否存在路径 - 方法四：显式栈迭代 DFS
//
// 【算法思路】
// 1. 当图退化为长链且 n 高达 2*10^5 时，递归 DFS 可能导致系统调用栈溢出。
// 2. 改用显式栈 stk 模拟深度优先遍历：若 source == destination 直接返回 true；否则将起点入栈并标记。
// 3. 每次弹出栈顶 i，遍历其邻接点 j：若 j == destination 立即提前返回 true；若 j 未访问则标记并压栈。
//
// 【图示推演】
// 示例：n = 3, edges = [[0,1],[1,2]], source = 0, destination = 2
//   stk=[0], vis={0} -> 弹出 0，压入 1 -> stk=[1], vis={0,1}
//   弹出 1 -> 发现邻居 2 == destination -> 提前返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为顶点数，m 为边数。
// 空间复杂度：O(n + m)，用于存储邻接表、访问标记及显式栈。
// ============================================================================
// clang-format on

class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if (source == destination) {
            return true;
        }
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (var e : edges) {
            int u = e[0], v = e[1];
            // 构建无向图邻接表
            g[u].add(v);
            g[v].add(u);
        }
        boolean[] vis = new boolean[n];
        vis[source] = true;
        Deque<Integer> stk = new ArrayDeque<>();
        stk.push(source);
        while (!stk.isEmpty()) {
            int i = stk.pop();
            for (int j : g[i]) {
                // 邻接点即为终点，提前返回 true
                if (j == destination) {
                    return true;
                }
                if (!vis[j]) {
                    // 标记未访问邻接点并压入显式栈
                    vis[j] = true;
                    stk.push(j);
                }
            }
        }
        return false;
    }
}
