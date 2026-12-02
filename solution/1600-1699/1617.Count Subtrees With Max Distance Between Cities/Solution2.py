# ============================================================================
# 1617. 统计子树中城市之间最大距离 - 方法二：二进制枚举 + BFS 求直径
# 【算法思路】
# 与方法一相同，利用二进制掩码 mask 枚举所有至少包含 2 个节点的城市子集。
# 将求连通性与树直径的两次搜索改为队列实现的按层 BFS：首次 BFS 清除访问过的节点位并记录最后出队的最远节点 nxt；若 msk 归零说明子集连通，再从 nxt 做第二次 BFS，扩展层数即为子树直径 mx，将 ans[mx - 1] 加 1。
# 【图示推演】
# 以 mask = 1111(2)（节点 {0, 1, 2, 3}，中心为 1）为例：
# 第 1 次 BFS 从 cur=3 出发：层 0={3} -> 层 1={1} -> 层 2={0, 2}，msk=0（连通），nxt=2
# 第 2 次 BFS 从 nxt=2 出发：层 0={2} -> 层 1={1} -> 层 2={0, 3}，层数 mx = 2
# 更新 ans[2 - 1] += 1
# 【复杂度分析】
# 时间复杂度：O(2^n * n)，枚举 2^n 个子集，每个子集最多执行两次 O(n) 的 BFS。
# 空间复杂度：O(n)，存储邻接表与 BFS 队列。
# ============================================================================

class Solution:
    def countSubgraphsForEachDiameter(
        self, n: int, edges: list[list[int]]
    ) -> list[int]:
        def bfs(u: int) -> int:
            d = -1
            q = deque([u])
            nonlocal msk, nxt
            msk ^= 1 << u
            while q:
                d += 1
                for _ in range(len(q)):
                    nxt = u = q.popleft()
                    for v in g[u]:
                        # 清除邻接点 v 的掩码位并加入队列
                        if msk >> v & 1:
                            msk ^= 1 << v
                            q.append(v)
            return d

        g = defaultdict(list)
        for u, v in edges:
            u, v = u - 1, v - 1
            g[u].append(v)
            g[v].append(u)
        ans = [0] * (n - 1)
        nxt = 0
        # 跳过仅含单个节点的子集
        for mask in range(1, 1 << n):
            if mask & (mask - 1) == 0:
                continue
            msk = mask
            cur = msk.bit_length() - 1
            # 子集连通时从最远点 nxt 再做一次 BFS 求直径
            bfs(cur)
            if msk == 0:
                msk = mask
                mx = bfs(nxt)
                ans[mx - 1] += 1
        return ans
