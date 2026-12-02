// clang-format off
// ============================================================================
// 1466. 重新规划路线 - 方法二：BFS
// 【算法思路】
// 与 DFS 建图方式相同：原边 a -> b 建正向边 (b, 1) 与反向边 (a, 0)，边权表示从 0 向外扩展时该边是否需要翻转。
// 从节点 0 开始进行广度优先搜索，借助 vis 数组避免重复访问，每次扩展到未访问邻点时累加对应边权。
// 【图示推演】
// 初始队列 q = [0], vis = {0}, ans = 0
// 出队 0: 扩展 1(权1, ans=1), 4(权0, ans=1), q = [1, 4]
// 出队 1: 扩展 3(权1, ans=2); 出队 4: 扩展 5(权1, ans=3)
// 出队 3: 扩展 2(权0, ans=3); 队列空，返回 3
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为城市数量。
// ============================================================================
// clang-format on

class Solution {
    public int minReorder(int n, int[][] connections) {
        List<int[]>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : connections) {
            int a = e[0], b = e[1];
            // 构建带权邻接表，正向边权 1，反向边权 0
            g[a].add(new int[] {b, 1});
            g[b].add(new int[] {a, 0});
        }
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(0);
        boolean[] vis = new boolean[n];
        vis[0] = true;
        int ans = 0;
        while (!q.isEmpty()) {
            int a = q.poll();
            for (var e : g[a]) {
                int b = e[0], c = e[1];
                // 跳过已访问节点
                if (!vis[b]) {
                    vis[b] = true;
                    q.offer(b);
                    // 累加新发现邻点对应的边权
                    ans += c;
                }
            }
        }
        return ans;
    }
}
