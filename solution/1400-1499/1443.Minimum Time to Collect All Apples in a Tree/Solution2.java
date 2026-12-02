// clang-format off
// ============================================================================
// 1443. 收集树上所有苹果的最少时间 - 方法二：显式栈后序遍历
// 【算法思路】
// 当树退化为长度为 10^5 的链时，递归 DFS 可能导致栈溢出，因此改用显式栈模拟后序遍历。
// 栈中存储三元组 (u, fa, state)：state=0 表示首次访问，先压入 (u, fa, 1) 再压入所有非父邻居；state=1 表示子树已处理完毕，汇总子节点代价 nxt，若当前节点有苹果或 nxt > 0，则 cost[u] = nxt + (u == 0 ? 0 : 2)。
// 【图示推演】
// 树：0 - 1 - 4(苹果), 0 - 2(苹果)
// 后序弹出顺序：4 -> 1 -> 2 -> 0
// cost[4] = 2 -> cost[1] = 2 + 2 = 4; cost[2] = 2 -> cost[0] = 4 + 2 = 6
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，避免递归爆栈。
// ============================================================================
// clang-format on

class Solution {
    public int minTime(int n, int[][] edges, List<Boolean> hasApple) {
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int[] e : edges) {
            int u = e[0], v = e[1];
            g[u].add(v);
            g[v].add(u);
        }
        int[] cost = new int[n];
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {0, -1, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int u = cur[0], fa = cur[1], state = cur[2];
            if (state == 0) {
                // 首次访问 u：压入后序结算标记 state=1，再压入子节点
                stk.push(new int[] {u, fa, 1});
                for (int v : g[u]) {
                    if (v != fa) {
                        stk.push(new int[] {v, u, 0});
                    }
                }
            } else {
                int nxt = 0;
                for (int v : g[u]) {
                    if (v != fa) {
                        // 后序结算：汇总所有子树的往返耗时
                        nxt += cost[v];
                    }
                }
                if (hasApple.get(u) || nxt > 0) {
                    // 若当前节点有苹果或子树有耗时，非根节点额外加 2
                    cost[u] = u == 0 ? nxt : nxt + 2;
                }
            }
        }
        return cost[0];
    }
}
