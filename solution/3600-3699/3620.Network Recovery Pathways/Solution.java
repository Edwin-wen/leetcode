// clang-format off
// ============================================================================
// 3620. 恢复网络路径 - 方法一：二分查找 + 堆优化 Dijkstra 算法
// 【算法思路】
// 路径分数是路径上的最小边权，随着最小边权下界 mid 增大，可用边越来越少，存在总代价不超过 k 的路径的可行性具有单调性，因此可以对答案进行二分查找。
// 建图时过滤掉任一端点离线的边，并统计边权范围 [l, r]；每次二分判定 check(mid) 时仅走边权 >= mid 的边，用小根堆优化的 Dijkstra 算法求 0 到 n - 1 的最短路，若队头距离超过 k 则直接失败，到达 n - 1 则成功。
// 【图示推演】
// 示例 edges=[[0,1,5],[1,3,10],[0,2,3],[2,3,4]], k=10：
//   边权范围 [l=3, r=10]
//   mid=7 -> 仅保留权>=7 的边 -> 0 无法出发 -> check(7)=false, r=6
//   mid=5 -> 保留 0->1(5),1->3(10) -> 最短路 15 > 10 -> check(5)=false, r=4
//   mid=4 -> 0 无出边 -> check(4)=false, r=3 -> 最终 check(3)=true(0->2->3 代价7) -> 返回 3
// 【复杂度分析】
// 时间复杂度：O((n + m) log n log W)，其中 W 为最大边权；空间复杂度：O(n + m)，用于存储邻接表与优先队列。
// ============================================================================
// clang-format on

class Solution {
    int n;
    List<int[]>[] g;
    long k;

    boolean check(int mid) {
        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE / 4);
        dist[0] = 0;

        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        pq.offer(new long[] {0, 0});

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            long d = cur[0];
            int u = (int) cur[1];

            // 当前最小距离已超过预算 k，后续节点必然不可达
            if (d > k) return false;
            if (u == n - 1) return true;
            if (dist[u] < d) continue;

            for (int[] e : g[u]) {
                int v = e[0], w = e[1];
                // 仅保留边权不小于当前二分下界 mid 的边
                if (w < mid) continue;

                long nd = d + w;
                if (nd < dist[v]) {
                    dist[v] = nd;
                    pq.offer(new long[] {nd, v});
                }
            }
        }

        return false;
    }

    public int findMaxPathScore(int[][] edges, boolean[] online, long k) {
        this.k = k;
        n = online.length;
        g = new ArrayList[n];
        for (int i = 0; i < n; i++) g[i] = new ArrayList<>();

        int l = Integer.MAX_VALUE;
        int r = 0;

        for (int[] e : edges) {
            int u = e[0], v = e[1], w = e[2];
            // 跳过包含离线节点的边，保证路径只经过在线节点
            if (!online[u] || !online[v]) continue;

            g[u].add(new int[] {v, w});
            l = Math.min(l, w);
            r = Math.max(r, w);
        }

        while (l < r) {
            // 向上取整二分最大可行路径分数
            int mid = (l + r + 1) >>> 1;
            if (check(mid))
                l = mid;
            else
                r = mid - 1;
        }

        return check(l) ? l : -1;
    }
}