# ============================================================================
# 1617. 统计子树中城市之间最大距离 - 方法一：二进制枚举 + DFS 求直径
# 【算法思路】
# 由于城市数 n <= 15，可用长度为 n 的二进制掩码 mask 枚举所有非空城市子集（跳过仅含 1 个节点的 2 的幂）。
# 对每个子集，任取其最高位节点 cur 执行第一次 DFS，访问节点时将其从临时掩码 msk 中清除：若结束后 msk == 0 说明子集连通（是一棵合法子树），且此时找到的最远点 nxt 为直径一端；再从 nxt 执行第二次 DFS 即可求得子树直径 mx，将 ans[mx - 1] 加 1。
# 【图示推演】
# 以 n = 4, edges = [[1,2],[2,3],[2,4]]（0-indexed: 0-1, 1-2, 1-3）为例：
# mask = 0111(2)（节点 {0, 1, 2}）：
# 第 1 次 DFS 从 cur=2 出发 -> 访问 2->1->0，msk 清零（连通），最远点 nxt=0
# 第 2 次 DFS 从 nxt=0 出发 -> 最远到达 2，直径 mx = 2 -> ans[1] += 1
# 【复杂度分析】
# 时间复杂度：O(2^n * n)，枚举 2^n 个子集，每个子集最多执行两次 O(n) 的 DFS。
# 空间复杂度：O(n)，存储邻接表、答案数组及递归栈。
# ============================================================================

class Solution:
    def countSubgraphsForEachDiameter(
        self, n: int, edges: list[list[int]]
    ) -> list[int]:
        def dfs(u: int, d: int = 0):
            nonlocal mx, nxt, msk
            if mx < d:
                mx, nxt = d, u
            # 清除已访问节点 u 在 msk 中的标记位
            msk ^= 1 << u
            for v in g[u]:
                if msk >> v & 1:
                    dfs(v, d + 1)

        g = defaultdict(list)
        for u, v in edges:
            u, v = u - 1, v - 1
            g[u].append(v)
            g[v].append(u)
        ans = [0] * (n - 1)
        nxt = mx = 0
        for mask in range(1, 1 << n):
            # 跳过仅含 1 个节点的子集
            if mask & (mask - 1) == 0:
                continue
            msk, mx = mask, 0
            cur = msk.bit_length() - 1
            dfs(cur)
            # 若子集连通则从最远点 nxt 再做一次 DFS 求直径
            if msk == 0:
                msk, mx = mask, 0
                dfs(nxt)
                ans[mx - 1] += 1
        return ans
