// clang-format off
// ============================================================================
// 4004. 使循环数组余额非负的最少移动次数 II - 方法一：最小费用最大流
// 【题目描述】
// 给定一个长度为 n 的 环形数组 balance，其中 balance[i] 是第 i 个人的净余额。
//
// 在一次操作中，一个人可以向其左侧或右侧的相邻人员转移 恰好 1 单位的余额。
//
// 返回使每个人的余额都变为 非负 所需的 最少 操作次数。如果无法做到，则返回 -1。
//
// 示例 1：
//
// 输入：balance = [-1,2,-1]
//
// 输出：2
//
// 解释：
//
// 一种最优的操作序列如下：
//
// - 从 i = 1 向 i = 0 转移 1 单位余额，得到 balance = [0, 1, -1]
//
// - 从 i = 1 向 i = 2 转移 1 单位余额，得到 balance = [0, 0, 0]
//
// 因此，所需的最少操作次数为 2。
//
// 示例 2：
//
// 输入：balance = [4,-1,-2]
//
// 输出：3
//
// 解释：
//
// 一种最优的操作序列如下：
//
// - 从 i = 0 向 i = 1 转移 1 单位余额，得到 balance = [3, 0, -2]
//
// - 从 i = 0 向 i = 2 转移 1 单位余额，得到 balance = [2, 0, -1]
//
// - 从 i = 0 向 i = 2 再转移 1 单位余额，得到 balance = [1, 0, 0]
//
// 因此，所需的最少操作次数为 3。
//
// 示例 3：
//
// 输入：balance = [-3,-3,5]
//
// 输出：-1
//
// 解释：
//
// 对于 balance = [-3, -3, 5]，无法使所有人的余额都变为非负，因此答案为 -1。
//
// 提示：
//
// - 1 <= n == balance.length <= 1000
//
// - -10^5 <= balance[i] <= 10^5
//
// 【算法思路】
// 若总余额小于 0 则必然无解返回 -1；否则将问题建模为最小费用最大流：源点 s 向所有盈余点连容量为 balance[i]、费用 0 的边，所有亏空点向汇点 t 连容量为 -balance[i]、费用 0 的边。
// 环上每个点向左右相邻点各连容量无穷大、费用 1 的边。使用基于 SPFA 的连续最短路增广算法，将总亏空流量 totalDeficit 从 s 送到 t，累计最小费用即为最少移动次数。
// 【图示推演】
// balance = [-1, 2, -1]: 总余额 = 0, 总亏空 = 2
// 建图: s->1(cap=2,cost=0), 0->t(cap=1,cost=0), 2->t(cap=1,cost=0), 环边(cap=INF,cost=1)
// 增广1: s->1->0->t, 推流 1, 单位费用 1, totalCost = 1
// 增广2: s->1->2->t, 推流 1, 单位费用 1, totalCost = 2 -> 返回 2
// 【复杂度分析】
// 时间复杂度最坏 O(n^3)（环图单位费用实际接近 O(n^2)），空间复杂度 O(n)。
// ============================================================================
// clang-format on

class MinCostMaxFlow {

    static class Edge {
        int to;
        int cap;
        int cost;
        int rev;

        Edge(int to, int cap, int cost, int rev) {
            this.to = to;
            this.cap = cap;
            this.cost = cost;
            this.rev = rev;
        }
    }

    private static final int INF = 1 << 29;

    private final int n;
    private final List<Edge>[] graph;

    public MinCostMaxFlow(int n) {
        this.n = n;
        graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
    }

    public void addEdge(int u, int v, int cap, int cost) {
        graph[u].add(new Edge(v, cap, cost, graph[v].size()));
        graph[v].add(new Edge(u, 0, -cost, graph[u].size() - 1));
    }

    public long minCostFlow(int source, int sink, int maxFlow) {
        long totalCost = 0;
        int currentFlow = 0;

        while (currentFlow < maxFlow) {
            int[] dist = new int[n];
            Arrays.fill(dist, INF);

            int[] parentNode = new int[n];
            int[] parentEdge = new int[n];
            boolean[] inQueue = new boolean[n];

            Arrays.fill(parentNode, -1);
            Arrays.fill(parentEdge, -1);

            Queue<Integer> queue = new ArrayDeque<>();
            queue.offer(source);
            dist[source] = 0;
            inQueue[source] = true;

            while (!queue.isEmpty()) {
                int u = queue.poll();
                inQueue[u] = false;

                for (int i = 0; i < graph[u].size(); i++) {
                    Edge e = graph[u].get(i);
                    // SPFA 松弛：沿剩余容量为正的边寻找最小费用增广路
                    if (e.cap > 0 && dist[e.to] > dist[u] + e.cost) {
                        dist[e.to] = dist[u] + e.cost;
                        parentNode[e.to] = u;
                        parentEdge[e.to] = i;

                        if (!inQueue[e.to]) {
                            inQueue[e.to] = true;
                            queue.offer(e.to);
                        }
                    }
                }
            }

            if (dist[sink] == INF) {
                return -1;
            }

            int pushFlow = maxFlow - currentFlow;

            for (int cur = sink; cur != source; cur = parentNode[cur]) {
                Edge e = graph[parentNode[cur]].get(parentEdge[cur]);
                // 沿最短增广路回溯，计算本次可推送的瓶颈流量
                pushFlow = Math.min(pushFlow, e.cap);
            }

            for (int cur = sink; cur != source; cur = parentNode[cur]) {
                Edge e = graph[parentNode[cur]].get(parentEdge[cur]);
                e.cap -= pushFlow;
                graph[cur].get(e.rev).cap += pushFlow;
            }

            currentFlow += pushFlow;
            totalCost += 1L * pushFlow * dist[sink];
        }

        return totalCost;
    }
}

class Solution {

    public long minMoves(int[] balance) {
        int totalBalance = 0;
        int totalDeficit = 0;

        for (int x : balance) {
            totalBalance += x;
            if (x < 0) {
                totalDeficit += -x;
            }
        }

        if (totalBalance < 0) {
            return -1;
        }

        if (totalDeficit == 0) {
            return 0;
        }

        int n = balance.length;
        int source = n;
        int sink = n + 1;
        int INF = 1 << 29;

        MinCostMaxFlow mcmf = new MinCostMaxFlow(n + 2);

        for (int i = 0; i < n; i++) {
            if (balance[i] > 0) {
                // 盈余点从源点获流，亏空点向汇点汇流，环形邻接边单位费用为 1
                mcmf.addEdge(source, i, balance[i], 0);
            } else if (balance[i] < 0) {
                mcmf.addEdge(i, sink, -balance[i], 0);
            }

            mcmf.addEdge(i, (i + 1) % n, INF, 1);
            mcmf.addEdge(i, (i - 1 + n) % n, INF, 1);
        }

        return mcmf.minCostFlow(source, sink, totalDeficit);
    }
}