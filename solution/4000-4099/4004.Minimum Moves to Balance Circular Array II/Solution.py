# ============================================================================
# 4004. 使循环数组余额非负的最少移动次数 II - 方法一：最小费用最大流
# 【题目描述】
# 给定一个长度为 n 的 环形数组 balance，其中 balance[i] 是第 i 个人的净余额。
#
# 在一次操作中，一个人可以向其左侧或右侧的相邻人员转移 恰好 1 单位的余额。
#
# 返回使每个人的余额都变为 非负 所需的 最少 操作次数。如果无法做到，则返回 -1。
#
# 示例 1：
#
# 输入：balance = [-1,2,-1]
#
# 输出：2
#
# 解释：
#
# 一种最优的操作序列如下：
#
# - 从 i = 1 向 i = 0 转移 1 单位余额，得到 balance = [0, 1, -1]
#
# - 从 i = 1 向 i = 2 转移 1 单位余额，得到 balance = [0, 0, 0]
#
# 因此，所需的最少操作次数为 2。
#
# 示例 2：
#
# 输入：balance = [4,-1,-2]
#
# 输出：3
#
# 解释：
#
# 一种最优的操作序列如下：
#
# - 从 i = 0 向 i = 1 转移 1 单位余额，得到 balance = [3, 0, -2]
#
# - 从 i = 0 向 i = 2 转移 1 单位余额，得到 balance = [2, 0, -1]
#
# - 从 i = 0 向 i = 2 再转移 1 单位余额，得到 balance = [1, 0, 0]
#
# 因此，所需的最少操作次数为 3。
#
# 示例 3：
#
# 输入：balance = [-3,-3,5]
#
# 输出：-1
#
# 解释：
#
# 对于 balance = [-3, -3, 5]，无法使所有人的余额都变为非负，因此答案为 -1。
#
# 提示：
#
# - 1 <= n == balance.length <= 1000
#
# - -10^5 <= balance[i] <= 10^5
#
# 【算法思路】
# 若总余额小于 0 则必然无解返回 -1；否则将问题建模为最小费用最大流：源点 s 向所有盈余点连容量为 balance[i]、费用 0 的边，所有亏空点向汇点 t 连容量为 -balance[i]、费用 0 的边。
# 环上每个点向左右相邻点各连容量无穷大、费用 1 的边。使用基于 SPFA 的连续最短路增广算法，将总亏空流量 totalDeficit 从 s 送到 t，累计最小费用即为最少移动次数。
# 【图示推演】
# balance = [-1, 2, -1]: 总余额 = 0, 总亏空 = 2
# 建图: s->1(cap=2,cost=0), 0->t(cap=1,cost=0), 2->t(cap=1,cost=0), 环边(cap=INF,cost=1)
# 增广1: s->1->0->t, 推流 1, 单位费用 1, totalCost = 1
# 增广2: s->1->2->t, 推流 1, 单位费用 1, totalCost = 2 -> 返回 2
# 【复杂度分析】
# 时间复杂度最坏 O(n^3)（环图单位费用实际接近 O(n^2)），空间复杂度 O(n)。
# ============================================================================

class Solution:
    def minMoves(self, balance: list[int]) -> int:
        total_balance = sum(balance)
        if total_balance < 0:
            return -1

        n = len(balance)
        total_deficit = sum(-x for x in balance if x < 0)
        if total_deficit == 0:
            return 0

        source = n
        sink = n + 1
        num_nodes = n + 2

        graph = [[] for _ in range(num_nodes)]

        def add_edge(u, v, cap, cost):
            graph[u].append([v, cap, cost, len(graph[v])])
            graph[v].append([u, 0, -cost, len(graph[u]) - 1])

        for i in range(n):
            if balance[i] > 0:
                # 盈余点从源点获流，亏空点向汇点汇流，环形邻接边单位费用为 1
                add_edge(source, i, balance[i], 0)
            elif balance[i] < 0:
                add_edge(i, sink, -balance[i], 0)

            add_edge(i, (i + 1) % n, inf, 1)
            add_edge(i, (i - 1 + n) % n, inf, 1)

        total_cost = 0
        current_flow = 0

        while current_flow < total_deficit:
            dist = [inf] * num_nodes
            parent_node = [-1] * num_nodes
            parent_edge = [-1] * num_nodes
            in_queue = [False] * num_nodes

            queue = deque([source])
            dist[source] = 0
            in_queue[source] = True

            while queue:
                u = queue.popleft()
                in_queue[u] = False

                for idx, (v, cap, cost, _) in enumerate(graph[u]):
                    # SPFA 松弛：沿剩余容量为正的边寻找最小费用增广路
                    if cap > 0 and dist[v] > dist[u] + cost:
                        dist[v] = dist[u] + cost
                        parent_node[v] = u
                        parent_edge[v] = idx
                        if not in_queue[v]:
                            queue.append(v)
                            in_queue[v] = True

            if dist[sink] == inf:
                break

            push_flow = total_deficit - current_flow
            curr = sink
            while curr != source:
                p = parent_node[curr]
                idx = parent_edge[curr]
                # 沿最短增广路回溯，计算本次可推送的瓶颈流量
                push_flow = min(push_flow, graph[p][idx][1])
                curr = p

            curr = sink
            while curr != source:
                p = parent_node[curr]
                idx = parent_edge[curr]
                rev_idx = graph[p][idx][3]
                graph[p][idx][1] -= push_flow
                graph[curr][rev_idx][1] += push_flow
                curr = p

            current_flow += push_flow
            total_cost += push_flow * dist[sink]

        return total_cost if current_flow == total_deficit else -1
