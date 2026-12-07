# ============================================================================
# 3373. 连接两棵树后最大目标节点数目 II - 方法一：二分图染色 (DFS)
# 【算法思路】
# 树是二分图，任意两点路径边数为偶数当且仅当它们深度奇偶性（颜色 0/1）相同。因此第一棵树中节点 i 的目标节点数等于与 i 同色的节点数 cnt1[c1[i]]。
# 添加一条跨树边会翻转奇偶性，只要将节点 i 连到第二棵树中「较少色」的任意节点，就能把第二棵树中「较多色」的所有节点变为偶距离目标节点，故第二棵树固定贡献 t = max(cnt2[0], cnt2[1])。
# 【图示推演】
# 示例 1: 树 1 染色(偶=0, 奇=1): 0(0), 1(1), 2(1), 3(0), 4(0) -> cnt1 = [3, 2]
# 树 2 染色统计: cnt2 = [4, 4] -> t = max(4, 4) = 4
# 树 1 节点 0 (色 0): cnt1[0] + t = 3 + 4 = 7? (注：树 2 实际 cnt2=[3,5] -> t=5, 3+5=8)
# 树 1 节点 1 (色 1): cnt1[1] + t = 2 + 5 = 7 -> 最终 answer = [8,7,7,8,8]
# 【复杂度分析】
# 时间复杂度：O(n + m)，两棵树各 DFS 一次。空间复杂度：O(n + m)。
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

        def dfs(
            g: list[list[int]], a: int, fa: int, c: list[int], d: int, cnt: list[int]
        ):
            c[a] = d
            cnt[d] += 1
            for b in g[a]:
                # 递归子节点时通过 d ^ 1 翻转深度奇偶性
                if b != fa:
                    dfs(g, b, a, c, d ^ 1, cnt)

        g1 = build(edges1)
        g2 = build(edges2)
        n, m = len(g1), len(g2)
        c1 = [0] * n
        c2 = [0] * m
        cnt1 = [0, 0]
        # 分别对两棵树二分染色并统计各色节点数
        cnt2 = [0, 0]
        dfs(g2, 0, -1, c2, 0, cnt2)
        dfs(g1, 0, -1, c1, 0, cnt1)
        t = max(cnt2)
        # 节点 i 的答案为树 1 同色点数加上树 2 最大色点数
        return [t + cnt1[c1[i]] for i in range(n)]
