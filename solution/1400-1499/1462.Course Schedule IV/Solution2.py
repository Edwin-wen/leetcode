# ============================================================================
# 1462. 课程表 IV - 方法二：拓扑排序
# 【算法思路】
# 课程依赖构成有向无环图（DAG），按拓扑序从入度为 0 的课程出发依次向后继节点传递先修关系。
# 处理边 i -> j 时，不仅标记 f[i][j] = true，还将 i 的所有先修课程 h（满足 f[h][i] = true）合并为 j 的先修课程。
# 【图示推演】
# 先修关系: 0 -> 1 -> 2, 初始入度 indeg = [0, 1, 1]
# 出队 0: 置 f[0][1]=true, indeg[1] 变为 0 入队
# 出队 1: 置 f[1][2]=true, 继承 1 的祖先 0 得 f[0][2]=true, indeg[2] 变为 0
# 查询 [0, 2] -> 查表返回 true
# 【复杂度分析】
# 时间复杂度：O(n * (n + m) + q)，最坏 O(n^3)，空间复杂度：O(n^2)，其中 m 为先修关系数。
# ============================================================================

class Solution:
    def checkIfPrerequisite(
        self, n: int, prerequisites: list[list[int]], queries: list[list[int]]
    ) -> list[bool]:
        f = [[False] * n for _ in range(n)]
        g = [[] for _ in range(n)]
        indeg = [0] * n
        for a, b in prerequisites:
            g[a].append(b)
            indeg[b] += 1
        # 将所有入度为 0 的起始课程加入队列
        q = deque(i for i, x in enumerate(indeg) if x == 0)
        while q:
            i = q.popleft()
            for j in g[i]:
                f[i][j] = True
                for h in range(n):
                    # 把 i 的所有祖先先修关系传递给后继 j
                    f[h][j] = f[h][j] or f[h][i]
                indeg[j] -= 1
                if indeg[j] == 0:
                    # 入度归零后将后继课程入队
                    q.append(j)
        return [f[a][b] for a, b in queries]
