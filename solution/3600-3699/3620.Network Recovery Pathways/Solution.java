// clang-format off
// ============================================================================
// 3620. 恢复网络路径 - 方法一：二分查找 + 堆优化 Dijkstra 算法
// 【题目描述】
// 给你一个包含 n 个节点（编号从 0 到 n - 1）的有向无环图。图由长度为 m 的二维数组 edges 表示，其中 edges[i] = [u_i, v_i, cost_i] 表示从节点 u_i 到节点 v_i 的单向通信，恢复成本为 cost_i。
//
// 一些节点可能处于离线状态。给定一个布尔数组 online，其中 online[i] = true 表示节点 i 在线。节点 0 和 n - 1 始终在线。
//
// 从 0 到 n - 1 的路径如果满足以下条件，那么它是 有效 的：
//
// - 路径上的所有中间节点都在线。
//
// - 路径上所有边的总恢复成本不超过 k。
//
// 对于每条有效路径，其 分数 定义为该路径上的最小边成本。
//
// 返回所有有效路径中的 最大 路径分数（即最大 最小 边成本）。如果没有有效路径，则返回 -1。
//
// 示例 1:
//
// 输入: edges = [[0,1,5],[1,3,10],[0,2,3],[2,3,4]], online = [true,true,true,true], k = 10
//
// 输出: 3
//
// 解释:
//
// [图示见题面]
//
// -
//
// 图中有两条从节点 0 到节点 3 的可能路线：
//
// -
//
// 路径 0 → 1 → 3
//
// -
//
// 总成本 = 5 + 10 = 15，超过了 k (15 > 10)，因此此路径无效。
//
// -
//
// 路径 0 → 2 → 3
//
// -
//
// 总成本 = 3 + 4 = 7 <= k，因此此路径有效。
//
// -
//
// 此路径上的最小边成本为 min(3, 4) = 3。
//
// -
//
// 没有其他有效路径。因此，所有有效路径分数中的最大值为 3。
//
// 示例 2:
//
// 输入: edges = [[0,1,7],[1,4,5],[0,2,6],[2,3,6],[3,4,2],[2,4,6]], online = [true,true,true,false,true], k = 12
//
// 输出: 6
//
// 解释:
//
// [图示见题面]
//
// -
//
// 节点 3 离线，因此任何通过 3 的路径都是无效的。
//
// -
//
// 考虑从 0 到 4 的其余路线：
//
// -
//
// 路径 0 → 1 → 4
//
// -
//
// 总成本 = 7 + 5 = 12 <= k，因此此路径有效。
//
// -
//
// 此路径上的最小边成本为 min(7, 5) = 5。
//
// -
//
// 路径 0 → 2 → 3 → 4
//
// -
//
// 节点 3 离线，因此无论成本多少，此路径无效。
//
// -
//
// 路径 0 → 2 → 4
//
// -
//
// 总成本 = 6 + 6 = 12 <= k，因此此路径有效。
//
// -
//
// 此路径上的最小边成本为 min(6, 6) = 6。
//
// -
//
// 在两条有效路径中，它们的分数分别为 5 和 6。因此，答案是 6。
//
// 提示:
//
// - n == online.length
//
// - 2 <= n <= 5 * 10^4
//
// - 0 <= m == edges.length <= min(10^5, n * (n - 1) / 2)
//
// - edges[i] = [u_i, v_i, cost_i]
//
// - 0 <= u_i, v_i < n
//
// - u_i != v_i
//
// - 0 <= cost_i <= 10^9
//
// - 0 <= k <= 5 * 10^13
//
// - online[i] 是 true 或 false，且 online[0] 和 online[n - 1] 均为 true。
//
// - 给定的图是一个有向无环图。
//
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