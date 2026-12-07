// clang-format off
// ============================================================================
// 2368. 受限条件下可到达节点的数目 - 方法三：显式栈 DFS
//
// 【题目描述】
// 现有一棵由 n 个节点组成的无向树，节点编号从 0 到 n - 1 ，共有 n - 1 条边。
//
// 给你一个二维整数数组 edges ，长度为 n - 1 ，其中 edges[i] = [a_i, b_i] 表示树中节点 a_i 和 b_i 之间存在一条边。另给你一个整数数组 restricted 表示 受限 节点。
//
// 在不访问受限节点的前提下，返回你可以从节点 0 到达的 最多 节点数目。
//
// 注意，节点 0 不 会标记为受限节点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 7, edges = [[0,1],[1,2],[3,1],[4,0],[0,5],[5,6]], restricted = [4,5]
// 输出：4
// 解释：上图所示正是这棵树。
// 在不访问受限节点的前提下，只有节点 [0,1,2,3] 可以从节点 0 到达。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 7, edges = [[0,1],[0,2],[0,5],[0,4],[3,2],[6,5]], restricted = [4,2,1]
// 输出：3
// 解释：上图所示正是这棵树。
// 在不访问受限节点的前提下，只有节点 [0,5,6] 可以从节点 0 到达。
//
// 提示：
//
// - 2 <= n <= 10^5
//
// - edges.length == n - 1
//
// - edges[i].length == 2
//
// - 0 <= a_i, b_i < n
//
// - a_i != b_i
//
// - edges 表示一棵有效的树
//
// - 1 <= restricted.length < n
//
// - 1 <= restricted[i] < n
//
// - restricted 中的所有值 互不相同
//
// 【算法思路】
// 当树退化为长度为 n = 10^5 的链时，递归 DFS 可能导致栈溢出，因此改用显式栈模拟深度优先遍历。
// 同样先将受限节点标记在 vis 中，初始将 0 压栈；循环弹栈，若未访问则标记已访问、答案加一，并将所有未访问邻居压栈。
//
// 【图示推演】
// 示例：n = 7, restricted = [4, 5]
//   初始 vis={4, 5}, stk=[0], ans=0
//   弹 0 -> 标访 ans=1, 压 1 | 弹 1 -> 标访 ans=2, 压 2, 3
//   弹 3 -> 标访 ans=3 | 弹 2 -> 标访 ans=4 -> 栈空返回 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点与边至多处理一次。
// 空间复杂度：O(n)，用于邻接表、访问数组和显式栈。
// ============================================================================
// clang-format on

class Solution {
    public int reachableNodes(int n, int[][] edges, int[] restricted) {
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        boolean[] vis = new boolean[n];
        for (int i : restricted) {
            // 将受限节点提前标记为已访问
            vis[i] = true;
        }
        int ans = 0;
        Deque<Integer> stk = new ArrayDeque<>();
        stk.push(0);
        while (!stk.isEmpty()) {
            // 从显式栈弹出当前节点，避免深层递归溢出
            int i = stk.pop();
            if (vis[i]) {
                continue;
            }
            vis[i] = true;
            ++ans;
            for (int j : g[i]) {
                // 将未访问邻居压入栈中
                if (!vis[j]) {
                    stk.push(j);
                }
            }
        }
        return ans;
    }
}
