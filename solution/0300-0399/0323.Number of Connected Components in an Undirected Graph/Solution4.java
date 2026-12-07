// clang-format off
// ============================================================================
// 323. 无向图中连通分量的数目 - 方法四：显式栈（迭代 DFS）
//
// 【题目描述】
// 你有一个包含 n 个节点，下标从 0 到 n - 1 的图。给定一个整数 n 和一个数组 edges ，其中 edges[i] = [a_i, b_i] 表示图中 a_i 和 b_i 之间有一条边。
//
// 返回 图中已连接分量的数目 。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: n = 5, edges = [[0, 1], [1, 2], [3, 4]]
// 输出: 2
//
// 示例 2:
//
// [图示见题面]
//
// 输入: n = 5, edges = [[0,1], [1,2], [2,3], [3,4]]
// 输出: 1
//
// 提示：
//
// - 1 <= n <= 2000
//
// - 1 <= edges.length <= 5000
//
// - edges[i] = [a_i, b_i]
//
// - 0 <= a_i <= b_i < n
//
// - a_i != b_i
//
// - edges 中不会出现重复的边
//
// 【算法思路】
// 当无向图存在长链时，递归 DFS 可能触发栈溢出或超过语言递归深度限制。
// 因此改用显式栈模拟深度优先遍历：遇到未访问节点 i 时将连通分量数加 1，先将 i 标记为已访问再压入栈；每次弹出栈顶 u，遍历其邻居 v，将未访问的 v 立即标记并压栈，避免节点重复入栈。
//
// 【图示推演】
// 以 n = 5, edges = [[0,1], [1,2], [3,4]] 为例：
//   i=0 未访问: ans=1, vis[0]=true, stk=[0]
//     弹出 0 -> 标记并压入 1 (stk=[1]) -> 弹出 1 -> 标记并压入 2 (stk=[2]) -> 弹出 2
//   i=3 未访问: ans=2, vis[3]=true, stk=[3]
//     弹出 3 -> 标记并压入 4 (stk=[4]) -> 弹出 4 -> 最终返回 2
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，每条无向边和每个节点均只处理常数次。
// 空间复杂度：O(n + m)，用于存储邻接表、访问数组与显式栈。
// ============================================================================
// clang-format on

class Solution {
    public int countComponents(int n, int[][] edges) {
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        // 构建无向图邻接表
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        boolean[] vis = new boolean[n];
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            // 已访问过的节点不再处理
            if (vis[i]) {
                continue;
            }
            ++ans;
            // 使用显式栈代替递归，避免深链栈溢出
            Deque<Integer> stk = new ArrayDeque<>();
            stk.push(i);
            vis[i] = true;
            while (!stk.isEmpty()) {
                int u = stk.pop();
                for (int v : g[u]) {
                    // 入栈时同步标记 vis，保证每个节点仅入栈一次
                    if (!vis[v]) {
                        vis[v] = true;
                        stk.push(v);
                    }
                }
            }
        }
        return ans;
    }
}
