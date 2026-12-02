// clang-format off
// ============================================================================
// 2368. 受限条件下可到达节点的数目 - 方法二：BFS
//
// 【算法思路】
// 建图后同样将所有受限节点预先标记为已访问，避免跨入受限分支。
// 使用队列从节点 0 开始广度优先搜索：每出队一个节点答案加一，并将其所有未访问邻居标记已访问后入队，队列为空时返回总数。
//
// 【图示推演】
// 示例：n = 7, restricted = [4, 5]
//   初始 vis={0, 4, 5}, q=[0], ans=0
//   弹出 0(ans=1) -> 邻居 1 入队；弹出 1(ans=2) -> 邻居 2, 3 入队
//   依次弹出 2(ans=3), 3(ans=4) -> 队列空，返回 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点至多入队出队一次。
// 空间复杂度：O(n)，用于邻接表、访问数组和队列。
// ============================================================================
// clang-format on

class Solution {
    public int reachableNodes(int n, int[][] edges, int[] restricted) {
        List<Integer>[] g = new List[n];
        boolean[] vis = new boolean[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        for (int v : restricted) {
            // 将受限节点预先标记为已访问
            vis[v] = true;
        }
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(0);
        int ans = 0;
        // 每弹出一个可达节点，答案加一
        for (vis[0] = true; !q.isEmpty(); ++ans) {
            int i = q.pollFirst();
            for (int j : g[i]) {
                // 扩展未访问邻居并立即标记，防止重复入队
                if (!vis[j]) {
                    q.offer(j);
                    vis[j] = true;
                }
            }
        }
        return ans;
    }
}