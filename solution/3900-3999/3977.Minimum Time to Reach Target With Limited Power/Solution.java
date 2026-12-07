// clang-format off
// ============================================================================
// 3977. 有限电量到达目标节点的最少时间 - 方法一：堆优化 Dijkstra
// 【题目描述】
// 给你一个有 n 个节点的 有向 加权图，节点编号从 0 到 n - 1。
//
// 该图由一个二维整数数组 edges 表示，其中 edges[i] = [u_i, v_i, t_i] 表示一条从节点 u_i 到节点 v_i 的有向边，通过该边需要花费 t_i 秒。
//
// 同时给你一个整数 power 表示初始可用电量，以及一个长度为 n 的整数数组 cost，其中 cost[u] 表示从节点 u 通过 任意 一条 出 边转发信号所需的电量。
//
// 给你两个整数 source 和 target。
//
// 信号在时间 0 从 source 出发，拥有 power 单位的电量，并遵循以下规则：
//
// - 只有当剩余电量 至少 为 cost[u] 时，信号才能遍历从节点 u 出发的有向边。
//
// - 信号到达一个节点时不消耗任何电量，除非它稍后通过另一条边离开该节点。
//
// - 当信号从节点 u 转发时，剩余电量将 减少 cost[u] 个单位。
//
// - 遍历一条边 edges[i] = [u_i, v_i, t_i] 会使总时间 增加 t_i 秒。
//
// 返回一个大小为 2 的整数数组 answer，其中：
//
// - answer[0] 是信号到达节点 target 所需的 最小 时间。
//
// - answer[1] 是所有实现 answer[0] 的路径中 最大 的剩余电量。
//
// 如果信号无法到达 target，则返回 [-1, -1]。
//
// 示例 1：
//
// [图示见题面]
//
// 输入： n = 5, edges = [[0,1,1],[1,4,1],[0,2,1],[2,3,1],[3,4,1]], power = 4, cost = [2,3,1,1,1], source = 0, target = 4
//
// 输出： [3,0]
//
// 解释：
//
// - 信号从节点 0 出发，拥有 4 个单位的电量。
//
// - 路径 0 -> 1 -> 4 无效，因为离开节点 0 后，信号剩余 2 个单位的电量，这小于 cost[1] = 3。
//
// - 有效路径 0 -> 2 -> 3 -> 4 总共花费时间为 3。
//
// - 沿着这条路径消耗的总电量为 cost[0] + cost[2] + cost[3] = 4，剩余电量为 0。
//
// - 因此，答案为 [3, 0]。
//
// 示例 2：
//
// [图示见题面]
//
// 输入： n = 3, edges = [[0,1,2],[1,2,2],[2,0,2]], power = 3, cost = [1,1,1], source = 1, target = 1
//
// 输出： [0,3]
//
// 解释：
//
// - 由于 source 和 target 是同一个节点，不需要通过任何节点。
//
// - 因此，花费的最小总时间为 0，并且不消耗电量。
//
// - 因此，答案为 [0, 3]。
//
// 示例 3：
//
// [图示见题面]
//
// 输入： n = 4, edges = [[0,1,3],[2,3,4]], power = 3, cost = [1,1,1,1], source = 0, target = 3
//
// 输出： [-1,-1]
//
// 解释：
//
// 没有从 source 到 target 的有效路径，因此返回 [-1, -1]。
//
// 提示：
//
// - 1 <= n <= 1000
//
// - 0 <= edges.length <= 1000
//
// - edges[i] = [u_i, v_i, t_i]
//
// - 0 <= u_i, v_i <= n - 1
//
// - 1 <= t_i <= 10^9
//
// - 1 <= power <= 1000
//
// - cost.length == n
//
// - 1 <= cost[i] <= 2000
//
// - 0 <= source, target <= n - 1
//
// 【算法思路】
// 本题是带电量约束的最短路问题，将状态扩展为 (节点 u, 剩余电量 p)，定义 dist[u][p] 为到达节点 u 且剩余电量为 p 的最少时间。
// 使用最小堆维护三元组 (d, -p, u)：优先按时间 d 从小到大出队；当时间 d 相同时，按 -p 从小到大（即剩余电量 p 从大到小）出队。因此首次弹出 u == target 时，[d, p] 即为最短时间及对应的最大剩余电量。
// 【图示推演】
// 示例：n=5, power=4, cost=[2,3,1,1,1], source=0, target=4
// 初始入队：(d=0, -p=-4, u=0)
//   弹出 (0, -4, 0)：p=4 >= cost[0]=2，转发后剩电 p=2
//     -> 推入 (1, -2, 1) 与 (1, -2, 2)
//   弹出 (1, -2, 1)：p=2 < cost[1]=3，电量不足跳过
//   弹出 (1, -2, 2)：p=2 >= cost[2]=1，转发后剩电 p=1 -> 推入 (2, -1, 3)
//   弹出 (2, -1, 3)：p=1 >= cost[3]=1，转发后剩电 p=0 -> 推入 (3, 0, 4)
//   弹出 (3, 0, 4)：到达 target=4，返回 [3, 0]。
// 【复杂度分析】
// 时间复杂度 O((n + m) * power * log(n * power))，空间复杂度 O(n * power)，其中 n、m 分别为节点数与边数。
// ============================================================================
// clang-format on

class Solution {
    public long[] minTimeMaxPower(
        int n, int[][] edges, int power, int[] cost, int source, int target) {
        long inf = Long.MAX_VALUE / 4;

        // 构建有向加权图邻接表
        List<int[]>[] g = new ArrayList[n];
        for (int i = 0; i < n; i++) g[i] = new ArrayList<>();

        for (int[] e : edges) {
            g[e[0]].add(new int[] {e[1], e[2]});
        }

        // dist[u][p] 记录到达 u 且剩电 p 时的最少时间
        long[][] dist = new long[n][power + 1];
        for (int i = 0; i < n; i++) Arrays.fill(dist[i], inf);

        // 优先队列按时间升序、时间相同时按 -p 升序（剩电降序）排序
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) return Long.compare(a[0], b[0]);
            return Long.compare(a[1], b[1]);
        });

        dist[source][power] = 0;
        pq.offer(new long[] {0, -power, source});

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            long d = cur[0];
            int p = (int) -cur[1];
            int u = (int) cur[2];

            // 首次弹出目标节点即为最优解
            if (u == target) return new long[] {d, p};
            // 跳过过期状态或电量不足 cost[u] 的状态
            if (d > dist[u][p] || p < cost[u]) continue;

            p -= cost[u];

            for (int[] e : g[u]) {
                int v = e[0];
                int t = e[1];

                long nd = d + t;

                // 松弛出边并更新 dist[v][p]
                if (nd < dist[v][p]) {
                    dist[v][p] = nd;
                    pq.offer(new long[] {nd, -p, v});
                }
            }
        }

        return new long[] {-1, -1};
    }
}