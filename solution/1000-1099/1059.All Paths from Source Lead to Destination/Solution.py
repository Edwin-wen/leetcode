# ============================================================================
# 1059. 从起点到终点的所有路径 - 方法一：三色标记 DFS 判环与终点可达性
#
# 【算法思路】
# 满足条件当且仅当：destination 没有任何出边，且从 source 出发的所有路径都不会陷入环、也不会停在非 destination 的死胡同节点上。
# 使用三色状态数组 st 记录每个节点状态：0 表示未访问，1 表示正在当前 DFS 递归栈中，2 表示已确认从该点出发的所有路径均可达 destination。
# DFS 过程中若遇到 st[i] == 1 说明存在环，返回 false；若无出边则必须满足 i == destination；若所有后继节点均可到达终点，则将 st[i] 置为 2 并返回 true。
#
# 【图示推演】
# n = 4, edges = [[0,1],[0,2],[1,3],[2,3]], source = 0, destination = 3
# 邻接表: 0->[1,2], 1->[3], 2->[3], 3->[] (终点无出边, 通过前置检查)
# dfs(0): st[0]=1 -> dfs(1): st[1]=1 -> dfs(3): 无出边且 3==3 -> true -> st[1]=2
#         继续 dfs(2): st[2]=1 -> dfs(3): true -> st[2]=2 -> st[0]=2 -> 返回 true
#
# 【复杂度分析】
# 时间复杂度：O(n + m)，每个节点与每条边至多访问一次；空间复杂度：O(n + m)。
# ============================================================================

class Solution:
    def leadsToDestination(
        self, n: int, edges: list[list[int]], source: int, destination: int
    ) -> bool:
        def dfs(i: int) -> bool:
            # 状态非 0 时：1 表示检测到有向环，2 表示该节点已验证可达终点
            if st[i]:
                return st[i] == 2
            # 无出边节点必须是 destination，否则会卡死在错误终点
            if not g[i]:
                return i == destination

            # 标记正在访问状态 1 防止成环无限递归，全部子路径通过后改为 2
            st[i] = 1
            for j in g[i]:
                if not dfs(j):
                    return False
            st[i] = 2
            return True

        g = [[] for _ in range(n)]
        for a, b in edges:
            g[a].append(b)
        if g[destination]:
            return False

        st = [0] * n
        return dfs(source)
