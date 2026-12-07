# ============================================================================
# 3313. 查找树中最后标记的节点 - 方法二：求树的直径 + 显式栈
# 【算法思路】
# 树上任意节点的最远点必为树直径的两个端点 a、b 之一。当树退化为链且 n = 10^5 时，递归 DFS 可能触发栈溢出，因此将三次遍历全部改为显式栈迭代实现。
# 三次显式栈遍历依次求出直径端点 a、各点到 a 的距离 dist2 及另一端点 b、各点到 b 的距离 dist3，最后对每个点 i 比较 dist2[i] 与 dist3[i] 取更远端点。
# 【图示推演】
# 显式栈保存 (当前节点 i, 父节点 fa)，避免重复回走
# 遍历 1 (起点 0) -> 最远点 a; 遍历 2 (起点 a) -> dist2 与最远点 b
# 遍历 3 (起点 b) -> dist3; 对每个 i 取 dist2[i] > dist3[i] ? a : b
# 【复杂度分析】
# 时间复杂度：O(n)，三次线性遍历。
# 空间复杂度：O(n)，用于邻接表、距离数组和显式栈。
# ============================================================================

class Solution:
    def lastMarkedNodes(self, edges: list[list[int]]) -> list[int]:
        def dfs(start: int, dist: list[int]) -> None:
            # 显式栈迭代求单源距离，避免 Python 递归深度限制
            stk = [(start, -1)]
            while stk:
                i, fa = stk.pop()
                for j in g[i]:
                    if j != fa:
                        dist[j] = dist[i] + 1
                        stk.append((j, i))

        n = len(edges) + 1
        g = [[] for _ in range(n)]
        for u, v in edges:
            g[u].append(v)
            g[v].append(u)

        dist1 = [-1] * n
        dist1[0] = 0
        # 依次求得直径两端 a、b 以及所有点到 a、b 的距离
        dfs(0, dist1)
        a = dist1.index(max(dist1))

        dist2 = [-1] * n
        dist2[a] = 0
        dfs(a, dist2)
        b = dist2.index(max(dist2))

        dist3 = [-1] * n
        dist3[b] = 0
        dfs(b, dist3)

        # 对每个节点选择更远的直径端点
        return [a if x > y else b for x, y in zip(dist2, dist3)]
