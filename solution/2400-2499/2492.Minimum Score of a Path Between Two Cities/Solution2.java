// clang-format off
// ============================================================================
// 2492. 两个城市间路径的最小分数 - 方法二：BFS
// 【算法思路】
// 由于路径可重复走边且 1 与 n 连通，答案即为节点 1 所在连通块的最小边权。
// 使用队列从节点 1 开始 BFS 遍历整个连通块，遍历每个出队节点的所有邻接边并更新最小边权 ans，将未访问的邻居节点标记并入队，避免了链状图下递归栈溢出的风险。
// 【图示推演】
// 初始队列 q = [1], vis[1] = true, ans = inf
// 弹出 1 -> 遍历邻边更新 ans，未访问邻居入队
// 逐层扩展直至队列为空 -> ans 即为节点 1 所在连通块的最小边权。
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为节点数，m 为边数。
// 空间复杂度：O(n + m)，邻接表、访问数组与队列共占用 O(n + m) 空间。
// ============================================================================
// clang-format on

class Solution {
    public int minScore(int n, int[][] roads) {
        List<int[]>[] g = new ArrayList[n + 1];
        Arrays.setAll(g, k -> new ArrayList<>());

        for (int[] e : roads) {
            int a = e[0], b = e[1], w = e[2];
            g[a].add(new int[] {b, w});
            g[b].add(new int[] {a, w});
        }

        boolean[] vis = new boolean[n + 1];
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(1);
        vis[1] = true;
        int ans = Integer.MAX_VALUE;

        while (!q.isEmpty()) {
            for (int k = q.size(); k > 0; --k) {
                int a = q.pollFirst();
                for (int[] nb : g[a]) {
                    int b = nb[0], w = nb[1];
                    // 更新连通块内遇到的最小边权
                    ans = Math.min(ans, w);
                    // 将未访问的邻居标记后入队
                    if (!vis[b]) {
                        vis[b] = true;
                        q.offer(b);
                    }
                }
            }
        }
        // 返回最终最小分数
        return ans;
    }
}
