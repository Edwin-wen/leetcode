# ============================================================================
# 2421. 好路径的数目 - 方法一：按点权排序 + 并查集
# 【算法思路】
# 好路径要求两端点值相同，且路径上所有节点值均不超过两端点值。将所有节点按点权 vals[i] 从小到大排序，逐个将节点激活并合并到并查集中。
# 处理节点 a（点权 v）时，仅考虑点权 <= v 的相邻节点 b：若 a 与 b 尚未连通，则两个连通块中所有点权恰为 v 的节点两两之间都会形成一条新的好路径，贡献 size[pa][v] * size[pb][v]，随后合并连通块并累加该点权计数。初始答案计入 n 条单点路径。
# 【图示推演】
# 以 vals = [1, 3, 2, 1, 3], edges = [[0,1],[0,2],[2,3],[2,4]] 为例：
#   初始单点路径 ans = 5；按点权升序处理：0(1), 3(1), 2(2), 1(3), 4(3)
#   处理 2(2): 合并邻接点 0(1), 3(1)，连通块 {0,2,3} 中值为 2 的只有节点 2，贡献 0
#   处理 1(3): 合并邻接点 0(1)，连通块 {0,1,2,3} 中值为 3 的有 {1}
#   处理 4(3): 合并邻接点 2(2)，两侧值为 3 的个数为 1 * 1 = 1 -> ans = 5 + 1 = 6
# 【复杂度分析】
# 时间复杂度：O(n log n)，排序耗时 O(n log n)，并查集合并每条边仅触发常数次。
# 空间复杂度：O(n)，用于存储邻接表、并查集及各连通块的点权计数。
# ============================================================================

class Solution:
    def numberOfGoodPaths(self, vals: list[int], edges: list[list[int]]) -> int:
        def find(x):
            if p[x] != x:
                p[x] = find(p[x])
            return p[x]

        g = defaultdict(list)
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)

        n = len(vals)
        p = list(range(n))
        size = defaultdict(Counter)
        for i, v in enumerate(vals):
            size[i][v] = 1

        ans = n
        # 按点权从小到大遍历节点
        for v, a in sorted(zip(vals, range(n))):
            for b in g[a]:
                # 仅合并点权不超过当前值 v 的邻居节点
                if vals[b] > v:
                    continue
                pa, pb = find(a), find(b)
                if pa != pb:
                    # 两连通块内值为 v 的节点两两构成好路径，随后合并计数
                    ans += size[pa][v] * size[pb][v]
                    p[pa] = pb
                    size[pb][v] += size[pa][v]
        return ans
