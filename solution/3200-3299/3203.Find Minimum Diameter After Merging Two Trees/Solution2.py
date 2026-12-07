# ============================================================================
# 3203. 合并两棵树后的最小直径 - 方法二：两次显式栈
#
# 【算法思路】
# 与方法一数学结论相同：合并后的最小直径为 max(d1, d2, ceil(d1/2) + ceil(d2/2) + 1)。
# 为避免当树退化为长度为 10^5 的长链时递归 DFS 发生栈溢出，改用显式栈迭代实现求最远点函数 farthest(start)。
# 对每棵树调用两次 farthest：先从节点 0 找到最远端点 a，再从 a 出发找到最远距离即为直径。
#
# 【图示推演】
#   farthest(0): 栈中维护 (当前节点 i, 父节点 fa, 距离 t)，弹出并压入邻接点，记录最大 t 及端点 a
#   farthest(a): 从直径一端 a 出发再次迭代遍历，记录的最大距离即为树直径
#   合并答案: max(d1, d2, (d1 + 1) / 2 + (d2 + 1) / 2 + 1)
#
# 【复杂度分析】
# 时间复杂度：O(n + m)，空间复杂度：O(n + m)，其中 n 和 m 分别为两棵树的节点数。
# ============================================================================

class Solution:
    def minimumDiameterAfterMerge(
        self, edges1: list[list[int]], edges2: list[list[int]]
    ) -> int:
        d1 = self.treeDiameter(edges1)
        d2 = self.treeDiameter(edges2)
        # 取原树直径与连接两树中心后跨树直径的最大值
        return max(d1, d2, (d1 + 1) // 2 + (d2 + 1) // 2 + 1)

    def treeDiameter(self, edges: list[list[int]]) -> int:
        n = len(edges) + 1
        g = [[] for _ in range(n)]
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)

        def farthest(start: int) -> tuple:
            ans, node = 0, start
            stk = [(start, -1, 0)]
            # 显式栈迭代搜索距起点最远的节点与距离
            while stk:
                i, fa, t = stk.pop()
                if ans < t:
                    ans = t
                    node = i
                for j in g[i]:
                    if j != fa:
                        stk.append((j, i, t + 1))
            return ans, node

        # 两次调用 farthest 求出树的直径
        _, a = farthest(0)
        ans, _ = farthest(a)
        return ans
