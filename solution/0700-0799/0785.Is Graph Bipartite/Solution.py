# ============================================================================
# 785. 判断二分图 - 方法一：染色法判定二分图
#
# 【算法思路】
# 无向图是二分图等价于图可被二染色（不存在奇环）。用 color 数组记录每个节点的颜色：0 表示未染色，1 和 -1 表示两种对立颜色。
# 由于图可能不连通，需遍历所有节点 i：若 color[i] == 0，则从节点 i 出发启动 DFS，将其染为颜色 1。
# 在 dfs(a, c) 中将 a 染为 c，再依次检查所有邻接点 b：若 color[b] == c（与当前点同色冲突），或 color[b] == 0 且对 b 染反色 -c 的递归返回 false，则立即判定非二分图并返回 false。
#
# 【图示推演】
# 示例：graph = [[1,3], [0,2], [1,3], [0,2]]
# i=0 未染色 -> dfs(0, 1): color[0]=1
#   邻接 1 -> dfs(1, -1): color[1]=-1 -> 邻接 0(color=1!= -1), 邻接 2 -> dfs(2, 1): color[2]=1
#     邻接 3 -> dfs(3, -1): color[3]=-1 -> 邻接 0(1), 2(1) 均异色
# 所有连通块无颜色冲突 -> 返回 true
#
# 【复杂度分析】
# - 时间复杂度：O(V + E)，其中 V = n 为顶点数，E 为无向边数，每个点与每条边至多访问常数次。
# - 空间复杂度：O(V)，颜色数组及最坏情况下的 DFS 递归栈深度为 O(n)。
# ============================================================================

class Solution:
    def isBipartite(self, graph: list[list[int]]) -> bool:
        def dfs(a: int, c: int) -> bool:
            # DFS 将节点 a 染为颜色 c，要求邻接节点均染为 -c
            color[a] = c
            for b in graph[a]:
                if color[b] == c or (color[b] == 0 and not dfs(b, -c)):
                    return False
            return True

        n = len(graph)
        color = [0] * n
        for i in range(n):
            # 枚举所有未染色的连通块起点逐一验证
            if color[i] == 0 and not dfs(i, 1):
                return False
        return True
