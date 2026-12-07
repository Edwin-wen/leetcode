# ============================================================================
# 1786. 从第一个节点出发到最后一个节点的受限路径数 - 方法二：堆优化 Dijkstra + 动态规划
#
# 【题目描述】
# 现有一个加权无向连通图。给你一个正整数 n ，表示图中有 n 个节点，并按从 1 到 n 给节点编号；另给你一个数组 edges ，其中每个 edges[i] = [u_i, v_i, weight_i] 表示存在一条位于节点 u_i 和 v_i 之间的边，这条边的权重为 weight_i 。
#
# 从节点 start 出发到节点 end 的路径是一个形如 [z_0, z_1,_ z_2, ..., z_k] 的节点序列，满足 z_0 = start 、z_k = end 且在所有符合 0 的节点 z_i 和 z_i+1 之间存在一条边。
#
# 路径的距离定义为这条路径上所有边的权重总和。用 distanceToLastNode(x) 表示节点 n 和 x 之间路径的最短距离。受限路径 为满足 distanceToLastNode(z_i) > distanceToLastNode(z_i+1) 的一条路径，其中 0 。
#
# 返回从节点 1 出发到节点 n 的 受限路径数 。由于数字可能很大，请返回对 10^9 + 7 取余 的结果。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：n = 5, edges = [[1,2,3],[1,3,3],[2,3,1],[1,4,2],[5,2,2],[3,5,1],[5,4,10]]
# 输出：3
# 解释：每个圆包含黑色的节点编号和蓝色的 distanceToLastNode 值。三条受限路径分别是：
# 1) 1 --> 2 --> 5
# 2) 1 --> 2 --> 3 --> 5
# 3) 1 --> 3 --> 5
#
# 示例 2：
#
# [图示见题面]
#
# 输入：n = 7, edges = [[1,3,1],[4,1,2],[7,3,4],[2,5,3],[5,6,1],[6,7,2],[7,5,3],[2,6,4]]
# 输出：1
# 解释：每个圆包含黑色的节点编号和蓝色的 distanceToLastNode 值。唯一一条受限路径是：1 --> 3 --> 7 。
#
# 提示：
#
# - 1
#
# - n - 1
#
# - edges[i].length == 3
#
# - 1
#
# - u_i != v_i
#
# - 1
#
# - 任意两个节点之间至多存在一条边
#
# - 任意两个节点之间至少存在一条路径
#
# 【算法思路】
# 先以节点 n 为源点运行堆优化 Dijkstra 求出所有点到 n 的最短距离 dist。
# 由于受限路径沿 dist 严格递减方向移动，将所有节点按 dist 升序排序即构成该 DAG 的拓扑序。
# 初始化 f[n] = 1，按 dist 从小到大遍历每个节点 i，将所有满足 dist[i] > dist[j] 的邻居方案数 f[j] 累加到 f[i]（对 10^9 + 7 取模），最终返回 f[1]。
#
# 【图示推演】
# 以 dist = [_, 4, 2, 1, 6, 0] 按 dist 升序处理：
#   节点 5(dist=0): f[5] = 1
#   节点 3(dist=1): 邻居中 dist 更小的是 5 -> f[3] = f[5] = 1
#   节点 2(dist=2): 邻居中 dist 更小的是 3, 5 -> f[2] = 1 + 1 = 2
#   节点 1(dist=4): 邻居中 dist 更小的是 2, 3 -> f[1] = 2 + 1 = 3
#
# 【复杂度分析】
# 时间复杂度：O((n + m) log m + n log n)，包含 Dijkstra 与按 dist 排序。
# 空间复杂度：O(n + m)，避免了递归调用栈开销。
# ============================================================================

class Solution:
    def countRestrictedPaths(self, n: int, edges: list[list[int]]) -> int:
        g = defaultdict(list)
        for u, v, w in edges:
            g[u].append((v, w))
            g[v].append((u, w))
        dist = [inf] * (n + 1)
        dist[n] = 0
        q = [(0, n)]
        mod = 10**9 + 7
        while q:
            _, u = heappop(q)
            for v, w in g[u]:
                # 堆优化 Dijkstra 计算每个节点到 n 的最短路
                if dist[v] > dist[u] + w:
                    dist[v] = dist[u] + w
                    heappush(q, (dist[v], v))
        arr = list(range(1, n + 1))
        # 按 dist 升序排序节点以保证递推时依赖已就绪
        arr.sort(key=lambda i: dist[i])
        f = [0] * (n + 1)
        f[n] = 1
        for i in arr:
            for j, _ in g[i]:
                # 将所有 dist 更小邻居的受限路径数累加到 f[i]
                if dist[i] > dist[j]:
                    f[i] = (f[i] + f[j]) % mod
        return f[1]
