// clang-format off
// ============================================================================
// 2368. 受限条件下可到达节点的数目 - 方法三：显式栈 DFS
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
