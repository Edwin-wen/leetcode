// clang-format off
// ============================================================================
// 2493. 将节点分成尽可能多的组 - 方法一：枚举起点 + BFS 分层检验
// 【算法思路】
// 相邻节点所属组号之差必须恰好为 1，因此每个连通分量必须为二分图（不能存在奇环），且单个连通分量的最大分组数等于以该分量内某个节点为起点进行 BFS 所能达到的最大层数。
// 枚举每个节点 i ∈ [0, n-1] 作为第 1 组起点进行 BFS：记录各节点层号 dist，同时记录该连通分量中的最小节点编号 root 作为代表元。
// 若遇到已访问的邻居 b 且 |dist[b] - dist[a]| != 1，说明存在奇环无法分组，直接返回 -1；否则用本次 BFS 最大深度 mx 更新 d[root]，最终累加所有连通分量的 d[root]。
// 【图示推演】
// 示例: n = 6, edges = [[1,2],[1,4],[1,5],[2,6],[2,3],[4,6]]
// 以 5 (下标 4) 为起点 BFS:
//   第 1 组: {5}
//   第 2 组: {1}
//   第 3 组: {2, 4}
//   第 4 组: {3, 6} -> 最大深度 mx = 4, 连通块最小节点 root = 0 -> d[0] = 4
// 所有边均满足层差为 1，最终返回 4。
// 【复杂度分析】
// 时间复杂度：O(n * (n + m))，其中 n 为节点数，m 为边数，对每个起点执行一次 BFS。
// 空间复杂度：O(n + m)，邻接表、队列与距离数组占用 O(n + m) 空间。
// ============================================================================
// clang-format on

class Solution {
    public int magnificentSets(int n, int[][] edges) {
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int a = e[0] - 1, b = e[1] - 1;
            g[a].add(b);
            g[b].add(a);
        }
        int[] d = new int[n];
        int[] dist = new int[n];
        for (int i = 0; i < n; ++i) {
            Deque<Integer> q = new ArrayDeque<>();
            q.offer(i);
            Arrays.fill(dist, 0);
            dist[i] = 1;
            int mx = 1;
            int root = i;
            while (!q.isEmpty()) {
                int a = q.poll();
                // 以连通分量中最小节点编号作为代表元 root
                root = Math.min(root, a);
                for (int b : g[a]) {
                    if (dist[b] == 0) {
                        dist[b] = dist[a] + 1;
                        mx = Math.max(mx, dist[b]);
                        q.offer(b);
                    // 检查是否存在奇环（相邻点层差不为 1）
                    } else if (Math.abs(dist[b] - dist[a]) != 1) {
                        return -1;
                    }
                }
            }
            // 更新当前连通分量的最大分组数
            d[root] = Math.max(d[root], mx);
        }
        return Arrays.stream(d).sum();
    }
}