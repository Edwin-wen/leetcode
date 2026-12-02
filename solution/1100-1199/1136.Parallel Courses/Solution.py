# ============================================================================
# 1136. 并行课程 - 方法一：拓扑排序
# 【算法思路】
# 将先修关系 [prev, nxt] 建模为有向边 prev -> nxt，并用数组 indeg 统计每门课的入度；每学期可以并行修读所有当前入度为 0 的课程。
# 使用按层 BFS 拓扑排序：初始将所有入度为 0 的课程入队，每处理一整层学期数 ans 加 1，并递减剩余未修课程数 n；同时将后继课程入度减 1，入度归 0 则入队。结束后若 n == 0 返回 ans，否则存在环返回 -1。
# 【图示推演】
# 示例：n = 3, relations = [[1,3],[2,3]]
# 建图(0-based): 0->2, 1->2, indeg = [0, 0, 2]
# 第 1 学期队列: [0, 1] -> 修完 0,1 (剩余 n=1), indeg[2] 减为 0 入队
# 第 2 学期队列: [2]    -> 修完 2   (剩余 n=0), 队列空 -> 返回 ans=2
# 【复杂度分析】
# 时间复杂度：O(n + m)，其中 n 为课程数，m 为先修关系数。
# 空间复杂度：O(n + m)，用于邻接表、入度数组与队列。
# ============================================================================

class Solution:
    def minimumSemesters(self, n: int, relations: list[list[int]]) -> int:
        g = defaultdict(list)
        indeg = [0] * n
        for prev, nxt in relations:
            prev, nxt = prev - 1, nxt - 1
            # 建图并统计入度
            g[prev].append(nxt)
            indeg[nxt] += 1
        q = deque(i for i, v in enumerate(indeg) if v == 0)
        ans = 0
        while q:
            # 按层 BFS，每层对应一个学期
            ans += 1
            for _ in range(len(q)):
                i = q.popleft()
                n -= 1
                for j in g[i]:
                    indeg[j] -= 1
                    # 后继课程入度归 0 后入队
                    if indeg[j] == 0:
                        q.append(j)
        # 剩余课程数为 0 时返回学期数，否则返回 -1
        return -1 if n else ans
