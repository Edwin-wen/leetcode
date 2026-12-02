# ============================================================================
# 2492. 两个城市间路径的最小分数 - 方法三：显式栈迭代 DFS
# 【算法思路】
# 答案等价于节点 1 所在连通块中所有边的最小权值。
# 为避免链状图导致递归深度达到 O(n) 引发栈溢出，使用显式栈从节点 1 出发迭代遍历连通块：弹出未访问节点 a 时标记为已访问，遍历其全部邻边更新最小边权 ans，并将未访问的邻居压入栈中。
# 【图示推演】
# 初始栈 stk = [1], ans = inf
# 弹出节点 a: 若已访问则跳过；否则标记 vis[a] = true
# 扫描 g[a] 中所有边 (b, w): ans = min(ans, w)，未访问的 b 入栈
# 栈空时返回 ans。
# 【复杂度分析】
# 时间复杂度：O(n + m)，其中 n 为节点数，m 为边数。
# 空间复杂度：O(n + m)，邻接表、访问标记与显式栈占用 O(n + m) 空间。
# ============================================================================

class Solution:
    def minScore(self, n: int, roads: list[list[int]]) -> int:
        g = [[] for _ in range(n + 1)]
        for a, b, w in roads:
            g[a].append((b, w))
            g[b].append((a, w))
        ans = inf
        vis = [False] * (n + 1)
        stk = [1]
        while stk:
            a = stk.pop()
            # 跳过已经访问过的节点
            if vis[a]:
                continue
            vis[a] = True
            for b, w in g[a]:
                # 更新连通块内最小边权
                ans = min(ans, w)
                # 将未访问的邻居压入栈中
                if not vis[b]:
                    stk.append(b)
        return ans
