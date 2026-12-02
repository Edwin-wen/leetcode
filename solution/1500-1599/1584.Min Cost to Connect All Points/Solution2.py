# ============================================================================
# 1584. 连接所有点的最小费用 - 方法二：Kruskal 算法
#
# 【算法思路】
# 1. 枚举所有点对 (i, j) 生成无向边 (cost, i, j)，并按曼哈顿距离 cost 升序排序。
# 2. 使用并查集维护连通性，按边权从小到大遍历：若两端已在同一连通块则跳过（避免成环），否则合并两端并累加费用。
# 3. 当剩余连通分量数降至 1（即已选出 n - 1 条边）时提前结束并返回总费用。
#
# 【图示推演】
# points = [[0,0], [2,2], [3,10], [5,2], [7,0]]
# 按权排序关键边: (3, 1-3), (4, 0-1), (4, 3-4), (7, 0-3 跳过), (9, 1-2)
# 依次合并 1-3(+3), 0-1(+4), 3-4(+4), 1-2(+9) -> 连通块数=1，返回 20
#
# 【复杂度分析】
# - 时间复杂度：O(n^2 log n)，共有 O(n^2) 条边，排序占主导。
# - 空间复杂度：O(n^2)，用于存储全部边列表。
# ============================================================================

class Solution:
    def minCostConnectPoints(self, points: list[list[int]]) -> int:
        def find(x: int) -> int:
            if p[x] != x:
                p[x] = find(p[x])
            return p[x]

        n = len(points)
        g = []
        for i, (x1, y1) in enumerate(points):
            for j in range(i + 1, n):
                x2, y2 = points[j]
                t = abs(x1 - x2) + abs(y1 - y2)
                g.append((t, i, j))
        p = list(range(n))
        ans = 0
        # 按边权升序遍历所有边，贪心构建最小生成树
        for cost, i, j in sorted(g):
            pa, pb = find(i), find(j)
            # 若两点已连通则跳过，避免形成环
            if pa == pb:
                continue
            p[pa] = pb
            ans += cost
            n -= 1
            # 合并满 n - 1 条边后全图连通，提前结束
            if n == 1:
                break
        return ans
