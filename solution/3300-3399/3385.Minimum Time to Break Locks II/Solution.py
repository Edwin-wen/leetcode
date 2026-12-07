# ============================================================================
# 3385. 破解锁的最少时间 II - 方法一：二分图最小权匹配 (最小费用最大流)
# 【题目描述】
# Bob 被困在了一个地窖里，他需要破解 n 个锁才能逃出地窖，每一个锁都需要一定的 能量 才能打开。每一个锁需要的能量存放在一个数组 strength 里，其中 strength[i] 表示打开第 i 个锁需要的能量。
#
# Bob 有一把剑，它具备以下的特征：
#
# - 一开始剑的能量为 0 。
#
# - 剑的能量增加因子 X 一开始的值为 1 。
#
# - 每分钟，剑的能量都会增加当前的 X 值。
#
# - 打开第 i 把锁，剑的能量需要到达 至少 strength[i] 。
#
# - 打开一把锁以后，剑的能量会变回 0 ，X 的值会增加 1。
#
# 你的任务是打开所有 n 把锁并逃出地窖，请你求出需要的 最少 分钟数。
#
# 请你返回 Bob 打开所有 n 把锁需要的 最少 时间。
#
# 示例 1：
#
# 输入：strength = [3,4,1]
#
# 输出：4
#
# 解释：
#
# | 时间 |
# | 能量 |
# | X |
# | 操作 |
# | 更新后的 X |
#
# | 0 |
# | 0 |
# | 1 |
# | 什么也不做 |
# | 1 |
#
# | 1 |
# | 1 |
# | 1 |
# | 打开第 3 把锁 |
# | 2 |
#
# | 2 |
# | 2 |
# | 2 |
# | 什么也不做 |
# | 2 |
#
# | 3 |
# | 4 |
# | 2 |
# | 打开第 2 把锁 |
# | 3 |
#
# | 4 |
# | 3 |
# | 3 |
# | 打开第 1 把锁 |
# | 3 |
#
# 无法用少于 4 分钟打开所有的锁，所以答案为 4 。
#
# 示例 2：
#
# 输入：strength = [2,5,4]
#
# 输出：6
#
# 解释：
#
# | 时间 |
# | 能量 |
# | X |
# | 操作 |
# | 更新后的 X |
#
# | 0 |
# | 0 |
# | 1 |
# | 什么也不做 |
# | 1 |
#
# | 1 |
# | 1 |
# | 1 |
# | 什么也不做 |
# | 1 |
#
# | 2 |
# | 2 |
# | 1 |
# | 打开第 1 把锁 |
# | 2 |
#
# | 3 |
# | 2 |
# | 2 |
# | 什么也不做 |
# | 2 |
#
# | 4 |
# | 4 |
# | 2 |
# | 打开第 3 把锁 |
# | 3 |
#
# | 5 |
# | 3 |
# | 3 |
# | 什么也不做 |
# | 3 |
#
# | 6 |
# | 6 |
# | 3 |
# | 打开第 2 把锁 |
# | 4 |
#
# 无法用少于 6 分钟打开所有的锁，所以答案为 6。
#
# 提示：
#
# - n == strength.length
#
# - 1 <= n <= 80
#
# - 1 <= strength[i] <= 10^6
#
# 【算法思路】
# 打开第 j+1 把锁（0-indexed 的第 j 次）时，能量增长因子恒为 j+1，因此若将第 i 把锁安排在第 j+1 次打开，其耗时固定为 ceil(strength[i] / (j + 1))。
# 将问题建模为二分图最小权完美匹配：左部 n 个点表示锁，右部 n 个点表示开锁次序 1..n；源点 s 向每把锁连容量 1 费用 0 的边，每个次序向汇点 t 连容量 1 费用 0 的边，锁 i 向次序 j 连容量 1 费用 ceil(strength[i] / (j + 1)) 的边。使用带势能优化（Primal-Dual Dijkstra）的最小费用最大流求流量为 n 时的最小费用即可。
# 【图示推演】
# 示例 1: strength = [3, 4, 1], n = 3
# 费用矩阵 cost[i][j] = ceil(strength[i] / (j+1)):
# 锁0(3): [3, 2, 1]  |  锁1(4): [4, 2, 2]  |  锁2(1): [1, 1, 1]
# 最优匹配: 锁2->次序1(1), 锁1->次序2(2), 锁0->次序3(1)
# 总最小费用 = 1 + 2 + 1 = 4
# 【复杂度分析】
# 时间复杂度：O(n^3 log n)，共增广 n 次，每次 Dijkstra 复杂度 O(n^2 log n)。空间复杂度：O(n^2)。
# ============================================================================

class MCFGraph:
    class Edge(NamedTuple):
        src: int
        dst: int
        cap: int
        flow: int
        cost: int

    class _Edge:
        def __init__(self, dst: int, cap: int, cost: int) -> None:
            self.dst = dst
            self.cap = cap
            self.cost = cost
            self.rev: Optional[MCFGraph._Edge] = None

    def __init__(self, n: int) -> None:
        self._n = n
        self._g: list[list[MCFGraph._Edge]] = [[] for _ in range(n)]
        self._edges: list[MCFGraph._Edge] = []

    def add_edge(self, src: int, dst: int, cap: int, cost: int) -> int:
        assert 0 <= src < self._n
        assert 0 <= dst < self._n
        assert 0 <= cap
        m = len(self._edges)
        e = MCFGraph._Edge(dst, cap, cost)
        re = MCFGraph._Edge(src, 0, -cost)
        e.rev = re
        re.rev = e
        self._g[src].append(e)
        self._g[dst].append(re)
        self._edges.append(e)
        return m

    def get_edge(self, i: int) -> Edge:
        assert 0 <= i < len(self._edges)
        e = self._edges[i]
        re = cast(MCFGraph._Edge, e.rev)
        return MCFGraph.Edge(re.dst, e.dst, e.cap + re.cap, re.cap, e.cost)

    def edges(self) -> list[Edge]:
        return [self.get_edge(i) for i in range(len(self._edges))]

    def flow(self, s: int, t: int, flow_limit: Optional[int] = None) -> Tuple[int, int]:
        return self.slope(s, t, flow_limit)[-1]

    def slope(
        self, s: int, t: int, flow_limit: Optional[int] = None
    ) -> list[Tuple[int, int]]:
        assert 0 <= s < self._n
        assert 0 <= t < self._n
        assert s != t
        if flow_limit is None:
            flow_limit = cast(int, sum(e.cap for e in self._g[s]))

        dual = [0] * self._n
        prev: list[Optional[Tuple[int, MCFGraph._Edge]]] = [None] * self._n

        # 使用势能数组 dual 配合 Dijkstra 寻找最短增广路
        def refine_dual() -> bool:
            pq = [(0, s)]
            visited = [False] * self._n
            dist: list[Optional[int]] = [None] * self._n
            dist[s] = 0
            while pq:
                dist_v, v = heappop(pq)
                if visited[v]:
                    continue
                visited[v] = True
                if v == t:
                    break
                dual_v = dual[v]
                for e in self._g[v]:
                    w = e.dst
                    if visited[w] or e.cap == 0:
                        continue
                    reduced_cost = e.cost - dual[w] + dual_v
                    new_dist = dist_v + reduced_cost
                    dist_w = dist[w]
                    if dist_w is None or new_dist < dist_w:
                        dist[w] = new_dist
                        prev[w] = v, e
                        heappush(pq, (new_dist, w))
            else:
                return False
            dist_t = dist[t]
            # 更新势能以维持残量边约化费用非负
            for v in range(self._n):
                if visited[v]:
                    dual[v] -= cast(int, dist_t) - cast(int, dist[v])
            return True

        flow = 0
        cost = 0
        prev_cost_per_flow: Optional[int] = None
        result = [(flow, cost)]
        while flow < flow_limit:
            if not refine_dual():
                break
            f = flow_limit - flow
            v = t
            while prev[v] is not None:
                u, e = cast(Tuple[int, MCFGraph._Edge], prev[v])
                f = min(f, e.cap)
                v = u
            v = t
            while prev[v] is not None:
                u, e = cast(Tuple[int, MCFGraph._Edge], prev[v])
                e.cap -= f
                assert e.rev is not None
                e.rev.cap += f
                v = u
            c = -dual[s]
            flow += f
            cost += f * c
            if c == prev_cost_per_flow:
                result.pop()
            result.append((flow, cost))
            prev_cost_per_flow = c
        return result


class Solution:
    def findMinimumTime(self, a: list[int]) -> int:
        n = len(a)
        s = n * 2
        t = s + 1
        g = MCFGraph(t + 1)

        for i in range(n):
            g.add_edge(s, i, 1, 0)
            g.add_edge(i + n, t, 1, 0)
            for j in range(n):
                # 锁 i 排在第 j+1 次打开的费用为 ceil(a[i] / (j + 1))
                g.add_edge(i, j + n, 1, (a[i] - 1) // (j + 1) + 1)

        return g.flow(s, t, n)[1]
