# ============================================================================
# 3841. 查询树上回文路径 - 方法一：欧拉序 + 树状数组 + 倍增
#
# 【算法思路】
# 路径字符可重排成回文串，当且仅当路径上各字母出现次数的奇偶位掩码 mask 至多有 1 位为 1，即 (mask & (mask - 1)) == 0。
# 通过 DFS 求出每个节点的进入/离开时间戳 (tin[u], tout[u]) 与倍增祖先表 up：在异或树状数组的 tin[u] 和 tout[u] 两处同时异或 bit[u]，则前缀异或 query(tin[u] + 1) 恰好等于根到 u 的路径掩码 pref(u)（不在该路径上的已离开子树均被异或两次抵消）。
# 更新节点 u 时只需在 tin[u] 和 tout[u] 异或新旧掩码差值 delta；查询路径 (u, v) 时求出 LCA w = lca(u, v)，路径掩码为 pref(u) ^ pref(v) ^ bit[w]，检查是否至多 1 位为 1 即可。
#
# 【图示推演】
# 以树 0('a') - 1('a') - 2('c') 为例：
#   查询 (0, 2): w = lca(0, 2) = 0
#   pref(0) = bit('a'), pref(2) = bit('a')^bit('a')^bit('c') = bit('c')
#   mask = pref(0) ^ pref(2) ^ bit[0] = bit('c') -> mask & (mask-1) == 0 -> true。
#   更新节点 1 为 'b' 后，mask 变为 bit('a')^bit('b')^bit('c') -> 3 位为 1 -> false。
#
# 【复杂度分析】
# - 时间复杂度：O((n + q) log n)，倍增预处理 O(n log n)，每次更新或查询树状数组与 LCA 均为 O(log n)。
# - 空间复杂度：O(n log n)，主要来自倍增祖先表 up。
# ============================================================================

class BinaryIndexedTree:
    def __init__(self, n: int):
        self.n = n
        self.tree = [0] * (n + 1)

    def update(self, i: int, delta: int) -> None:
        i += 1
        while i <= self.n:
            self.tree[i] ^= delta
            i += i & -i

    def query(self, i: int) -> int:
        res = 0
        while i:
            res ^= self.tree[i]
            i -= i & -i
        return res


class Solution:
    def palindromePath(
        self, n: int, edges: list[list[int]], s: str, queries: list[str]
    ) -> list[bool]:
        g = [[] for _ in range(n)]
        for u, v in edges:
            g[u].append(v)
            g[v].append(u)

        parent = [-1] * n
        depth = [0] * n
        tin = [0] * n
        tout = [0] * n
        timer = 0

        def dfs(u: int, p: int) -> None:
            nonlocal timer
            parent[u] = p
            tin[u] = timer
            timer += 1
            for v in g[u]:
                if v != p:
                    depth[v] = depth[u] + 1
                    dfs(v, u)
            tout[u] = timer

        dfs(0, -1)

        m = n.bit_length()
        up = [parent[:]]
        up[0][0] = 0
        for j in range(1, m):
            prev = up[-1]
            up.append([prev[prev[i]] for i in range(n)])

        def lca(u: int, v: int) -> int:
            if depth[u] < depth[v]:
                u, v = v, u
            d = depth[u] - depth[v]
            j = 0
            while d:
                if d & 1:
                    u = up[j][u]
                d >>= 1
                j += 1
            if u == v:
                return u
            for j in range(m - 1, -1, -1):
                if up[j][u] != up[j][v]:
                    u = up[j][u]
                    v = up[j][v]
            return parent[u]

        bit = [1 << (ord(c) - ord("a")) for c in s]
        tree = BinaryIndexedTree(n)

        for u in range(n):
            # 在进入与离开时刻同时异或 bit[u]，维护根到节点的路径异或掩码
            tree.update(tin[u], bit[u])
            tree.update(tout[u], bit[u])

        ans = []
        for q in queries:
            op, a, b = q.split()
            u = int(a)
            if op == "update":
                x = bit[u]
                y = 1 << (ord(b) - ord("a"))
                if x != y:
                    # 单点修改字符时，在 tin[u] 与 tout[u] 异或新旧掩码差值 delta
                    delta = x ^ y
                    tree.update(tin[u], delta)
                    tree.update(tout[u], delta)
                    bit[u] = y
            else:
                v = int(b)
                w = lca(u, v)
                # 路径掩码 = pref(u) ^ pref(v) ^ bit[lca]，校验是否至多 1 位为 1
                mask = tree.query(tin[u] + 1) ^ tree.query(tin[v] + 1) ^ bit[w]
                ans.append(mask & (mask - 1) == 0)

        return ans
