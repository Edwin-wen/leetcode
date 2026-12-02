# ============================================================================
# 815. 公交路线 - 方法一：BFS
# 【算法思路】
# 求从 source 到 target 的最少乘坐公交车数，同一辆公交车内的任意两站之间只需乘车 1 次，因此应按「换乘公交次数」作为 BFS 层级扩展。
# 先建立站点到经过它的所有公交线路索引的倒排哈希表 g；若 source == target 直接返回 0，若起终点任一不在 g 中则返回 -1。
# 使用队列按 (当前站点, 已乘车数) 进行 BFS，并分别维护已访问公交线路集合 visBus 与已访问站点集合 visStop，确保每条线路与每个站点至多扩展一次。
# 【图示推演】
# 示例：routes = [[1,2,7], [3,6,7]], source = 1, target = 6
#   倒排表 g: 1->[0], 2->[0], 7->[0,1], 3->[1], 6->[1]
#   起点入队: (1, 0)
#   第 1 轮乘 0 号车 -> 站 2(1), 站 7(1) 入队
#   第 2 轮从站 7 乘 1 号车 -> 站 3(2), 站 6(2) -> 命中 target=6, 返回 2
# 【复杂度分析】
# 时间复杂度：O(L)，其中 L 为所有公交线路站点总数，每条线路和每个站点最多访问一次。
# 空间复杂度：O(L)，用于存储站点到线路映射表及 BFS 队列与去重集合。
# ============================================================================

class Solution:
    def numBusesToDestination(
        self, routes: list[list[int]], source: int, target: int
    ) -> int:
        if source == target:
            return 0
        # 倒排索引 g 记录每个站点有哪些公交线路经过
        g = defaultdict(list)
        for i, route in enumerate(routes):
            for stop in route:
                g[stop].append(i)
        if source not in g or target not in g:
            return -1
        # 列表模拟 BFS 队列，初始放入 (source, 0)
        q = [(source, 0)]
        vis_bus = set()
        vis_stop = {source}
        for stop, bus_count in q:
            if stop == target:
                return bus_count
            # 遍历当前站点的未访问线路，将该线路未入队站点加入队列
            for bus in g[stop]:
                if bus not in vis_bus:
                    vis_bus.add(bus)
                    for next_stop in routes[bus]:
                        if next_stop not in vis_stop:
                            vis_stop.add(next_stop)
                            q.append((next_stop, bus_count + 1))
        return -1
