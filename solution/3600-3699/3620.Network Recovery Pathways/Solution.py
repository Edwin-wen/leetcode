# ============================================================================
# 3620. 恢复网络路径 - 方法一：二分查找 + 堆优化 Dijkstra 算法
# 【算法思路】
# 路径分数是路径上的最小边权，随着最小边权下界 mid 增大，可用边越来越少，存在总代价不超过 k 的路径的可行性具有单调性，因此可以对答案进行二分查找。
# 建图时过滤掉任一端点离线的边，并统计边权范围 [l, r]；每次二分判定 check(mid) 时仅走边权 >= mid 的边，用小根堆优化的 Dijkstra 算法求 0 到 n - 1 的最短路，若队头距离超过 k 则直接失败，到达 n - 1 则成功。
# 【图示推演】
# 示例 edges=[[0,1,5],[1,3,10],[0,2,3],[2,3,4]], k=10：
#   边权范围 [l=3, r=10]
#   mid=7 -> 仅保留权>=7 的边 -> 0 无法出发 -> check(7)=false, r=6
#   mid=5 -> 保留 0->1(5),1->3(10) -> 最短路 15 > 10 -> check(5)=false, r=4
#   mid=4 -> 0 无出边 -> check(4)=false, r=3 -> 最终 check(3)=true(0->2->3 代价7) -> 返回 3
# 【复杂度分析】
# 时间复杂度：O((n + m) log n log W)，其中 W 为最大边权；空间复杂度：O(n + m)，用于存储邻接表与优先队列。
# ============================================================================

class Solution:
    def findMaxPathScore(
        self, edges: list[list[int]], online: list[bool], k: int
    ) -> int:
        def check(mid: int) -> int:
            dist = [inf] * n
            dist[0] = 0
            pq = [(0, 0)]
            while pq:
                d, u = heappop(pq)
                # 当前最小距离已超过预算 k，后续节点必然不可达
                if d > k:
                    return False
                if u == n - 1:
                    return True
                if dist[u] < d:
                    continue
                for v, w in g[u]:
                    # 仅保留边权不小于当前二分下界 mid 的边
                    if w < mid:
                        continue
                    if dist[u] + w < dist[v]:
                        dist[v] = dist[u] + w
                        heappush(pq, (dist[v], v))
            return False

        n = len(online)
        g = [[] for _ in range(n)]
        l, r = inf, 0
        for (
            u,
            v,
            w,
        ) in edges:
            # 跳过包含离线节点的边，保证路径只经过在线节点
            if not online[u] or not online[v]:
                continue
            g[u].append((v, w))
            l = min(l, w)
            r = max(r, w)

        while l < r:
            # 向上取整二分最大可行路径分数
            mid = (l + r + 1) >> 1
            if check(mid):
                l = mid
            else:
                r = mid - 1
        return l if check(l) else -1
