# ============================================================================
# 2492. 两个城市间路径的最小分数 - 方法二：BFS
# 【算法思路】
# 由于路径可重复走边且 1 与 n 连通，答案即为节点 1 所在连通块的最小边权。
# 使用队列从节点 1 开始 BFS 遍历整个连通块，遍历每个出队节点的所有邻接边并更新最小边权 ans，将未访问的邻居节点标记并入队，避免了链状图下递归栈溢出的风险。
# 【图示推演】
# 初始队列 q = [1], vis[1] = true, ans = inf
# 弹出 1 -> 遍历邻边更新 ans，未访问邻居入队
# 逐层扩展直至队列为空 -> ans 即为节点 1 所在连通块的最小边权。
# 【复杂度分析】
# 时间复杂度：O(n + m)，其中 n 为节点数，m 为边数。
# 空间复杂度：O(n + m)，邻接表、访问数组与队列共占用 O(n + m) 空间。
# ============================================================================

class Solution:
    def minScore(self, n: int, roads: list[list[int]]) -> int:
        g = [[] for _ in range(n + 1)]
        for a, b, w in roads:
            g[a].append((b, w))
            g[b].append((a, w))
        vis = [False] * (n + 1)
        vis[1] = True
        ans = inf
        q = deque([1])
        while q:
            for _ in range(len(q)):
                a = q.popleft()
                for b, w in g[a]:
                    # 用当前边权更新最小分数 ans
                    ans = min(ans, w)
                    # 标记未访问邻居并入队继续 BFS
                    if not vis[b]:
                        vis[b] = True
                        q.append(b)
        # 返回最小分数
        return ans
