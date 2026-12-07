# ============================================================================
# 1443. 收集树上所有苹果的最少时间 - 方法一：深度优先搜索（DFS）
# 【题目描述】
# 给你一棵有 n 个节点的无向树，节点编号为 0 到 n-1 ，它们中有一些节点有苹果。通过树上的一条边，需要花费 1 秒钟。你从 节点 0 出发，请你返回最少需要多少秒，可以收集到所有苹果，并回到节点 0 。
#
# 无向树的边由 edges 给出，其中 edges[i] = [from_i, to_i] ，表示有一条边连接 from 和 to_i 。除此以外，还有一个布尔数组 hasApple ，其中 hasApple[i] = true 代表节点 i 有一个苹果，否则，节点 i 没有苹果。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：n = 7, edges = [[0,1],[0,2],[1,4],[1,5],[2,3],[2,6]], hasApple = [false,false,true,false,true,true,false]
# 输出：8
# 解释：上图展示了给定的树，其中红色节点表示有苹果。一个能收集到所有苹果的最优方案由绿色箭头表示。
#
# 示例 2：
#
# [图示见题面]
#
# 输入：n = 7, edges = [[0,1],[0,2],[1,4],[1,5],[2,3],[2,6]], hasApple = [false,false,true,false,false,true,false]
# 输出：6
# 解释：上图展示了给定的树，其中红色节点表示有苹果。一个能收集到所有苹果的最优方案由绿色箭头表示。
#
# 示例 3：
#
# 输入：n = 7, edges = [[0,1],[0,2],[1,4],[1,5],[2,3],[2,6]], hasApple = [false,false,false,false,false,false,false]
# 输出：0
#
# 提示：
#
# - 1 <= n <= 10^5
#
# - edges.length == n - 1
#
# - edges[i].length == 2
#
# - 0 <= a_i < b_i <= n - 1
#
# - hasApple.length == n
#
# 【算法思路】
# 从节点 0 出发收集所有苹果并返回，每条必须经过的边恰好往返走 2 次（耗时 2 秒）。
# DFS 返回以 u 为根的子树收集完苹果并返回 u 父节点所需的总时间：先累加所有子树的耗时 nxt；若当前节点 u 有苹果或 nxt > 0，则返回进入 u 的往返代价 cost + nxt（根节点 cost = 0，其余节点 cost = 2），否则返回 0 表示无需进入该子树。
# 【图示推演】
# 树：0 - 1 - 4(苹果), 1 - 5(苹果), 0 - 2(苹果)
# dfs(4, 2) = 2, dfs(5, 2) = 2 -> dfs(1, 2): nxt = 4 > 0 -> 返回 2 + 4 = 6
# dfs(2, 2): hasApple[2]=true, nxt=0 -> 返回 2 + 0 = 2
# dfs(0, 0): nxt = 6 + 2 = 8 -> 返回 0 + 8 = 8
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为树节点数。
# ============================================================================

class Solution:
    def minTime(self, n: int, edges: list[list[int]], hasApple: list[bool]) -> int:
        def dfs(u, cost):
            if vis[u]:
                return 0
            vis[u] = True
            nxt_cost = 0
            for v in g[u]:
                # 递归累加所有子树的往返收集时间
                nxt_cost += dfs(v, 2)
            # 当前节点及子树均无苹果，无需进入该子树
            if not hasApple[u] and nxt_cost == 0:
                return 0
            # 加上进入当前节点的往返代价 cost
            return cost + nxt_cost

        g = defaultdict(list)
        for u, v in edges:
            g[u].append(v)
            g[v].append(u)
        vis = [False] * n
        return dfs(0, 0)
