# ============================================================================
# 3373. 连接两棵树后最大目标节点数目 II - 方法二：二分图染色 (显式栈)
# 【算法思路】
# 利用树的二分性，与方法一相同：分别统计两棵树中两种深度奇偶性（0/1）的节点数量，答案为 cnt1[c1[i]] + max(cnt2[0], cnt2[1])。
# 由于 n, m <= 10^5，树退化为链时递归 DFS 可能栈溢出，故使用显式栈保存 (节点 a, 父节点 fa, 颜色 d)，每次扩展子节点时将颜色翻转为 d ^ 1。
# 【图示推演】
# 显式栈染色过程（从根 0 开始）：
# 1. 初始栈: [(0, -1, 0)]
# 2. 弹出 (0, -1, 0): c[0]=0, cnt[0]++, 压入邻居 (b, 0, 1)
# 3. 弹出 (b, 0, 1): c[b]=1, cnt[1]++, 压入邻居 (c, b, 0)
# 4. 两棵树染色完成后，对树 1 每个节点 i 计算 cnt1[c1[i]] + max(cnt2[0], cnt2[1])
# 【复杂度分析】
# 时间复杂度：O(n + m)，两棵树各线性遍历一次。空间复杂度：O(n + m)。
# ============================================================================

class Solution:
    def maxTargetNodes(
        self, edges1: list[list[int]], edges2: list[list[int]]
    ) -> list[int]:
        def build(edges: list[list[int]]) -> list[list[int]]:
            n = len(edges) + 1
            g = [[] for _ in range(n)]
            for a, b in edges:
                g[a].append(b)
                g[b].append(a)
            return g

        def dfs(g: list[list[int]], c: list[int], cnt: list[int]) -> None:
            # 显式栈存 (节点, 父节点, 颜色) 进行迭代染色
            stk = [(0, -1, 0)]
            while stk:
                a, fa, d = stk.pop()
                c[a] = d
                cnt[d] += 1
                for b in g[a]:
                    if b != fa:
                        # 子节点入栈时用 d ^ 1 翻转颜色
                        stk.append((b, a, d ^ 1))

        g1 = build(edges1)
        g2 = build(edges2)
        n, m = len(g1), len(g2)
        c1 = [0] * n
        c2 = [0] * m
        cnt1 = [0, 0]
        cnt2 = [0, 0]
        dfs(g2, c2, cnt2)
        dfs(g1, c1, cnt1)
        t = max(cnt2)
        # 节点 i 的答案为树 1 同色点数加上树 2 最大色点数
        return [t + cnt1[c1[i]] for i in range(n)]
