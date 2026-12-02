# ============================================================================
# 785. 判断二分图 - 方法二：并查集
#
# 【算法思路】
# 二分图要求每条边的两个端点分属不同集合，因此对于任意顶点 a，它的所有邻接点都应当与 a 处于对立集合，也就是说 a 的所有邻接点互相之间必须属于同一集合。
# 遍历每个顶点 a 及其邻接表 graph[a] 中的每个邻居 b：先用并查集检查 find(a) 与 find(b) 是否相等，若相等说明相邻两点被划入同一集合，违背二分图性质，直接返回 false。
# 否则将邻居 b 与第一个邻居 graph[a][0] 合并到同一集合，遍历完所有边无冲突则返回 true。
#
# 【图示推演】
# 示例：graph = [[1,3], [0,2], [1,3], [0,2]]
# a=0: b=1(find(0)!=find(1)), union(1, 1); b=3(find(0)!=find(3)), union(3, 1) -> {1, 3}
# a=1: b=0(find(1)!=find(0)), union(0, 0); b=2(find(1)!=find(2)), union(2, 0) -> {0, 2}
# 后续 a=2, 3 检查均满足 find(a) != find(b) -> 划分为 {0, 2} 与 {1, 3} -> 返回 true
#
# 【复杂度分析】
# - 时间复杂度：O((V + E) * alpha(V))，其中 V 为点数，E 为边数，路径压缩并查集单次近似常数。
# - 空间复杂度：O(V)，并查集父节点数组占用 O(n) 空间。
# ============================================================================

class Solution:
    def isBipartite(self, graph: list[list[int]]) -> bool:
        # 路径压缩并查集查找函数
        def find(x: int) -> int:
            if p[x] != x:
                p[x] = find(p[x])
            return p[x]

        p = list(range(len(graph)))
        for a, bs in enumerate(graph):
            for b in bs:
                pa, pb = find(a), find(b)
                if pa == pb:
                    # 相邻两点处于同一集合则不是二分图；否则将当前点的所有邻居相互合并
                    return False
                p[pb] = find(bs[0])
        return True
