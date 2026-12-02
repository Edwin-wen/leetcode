# ============================================================================
# 2392. 给定条件下构造矩阵 - 方法一：拓扑排序
# 【算法思路】
# 行约束与列约束相互独立：每个条件 [a, b] 可视为有向边 a -> b，表示数字 a 必须排在数字 b 之前。
# 分别对 rowConditions 和 colConditions 进行 Kahn 拓扑排序，得到长度为 k 的合法行序列 row 与列序列 col；若任一拓扑序列长度不足 k（存在环），则无解返回空矩阵；否则将每个数字 v 填入其对应的 (行号, 列号) 位置。
# 【图示推演】
# 以 k = 3, rowConditions = [[1,2],[3,2]], colConditions = [[2,1],[3,2]] 为例：
#   行拓扑排序：3 -> 1 -> 2  (行号：3在第0行, 1在第1行, 2在第2行)
#   列拓扑排序：3 -> 2 -> 1  (列号：3在第0列, 2在第1列, 1在第2列)
#   构造 3x3 矩阵：ans[0][0]=3, ans[1][2]=1, ans[2][1]=2
# 【复杂度分析】
# 时间复杂度：O(k^2 + n + m)，拓扑排序耗时 O(k + n + m)，构造 k x k 矩阵耗时 O(k^2)。
# 空间复杂度：O(k + n + m)（不含返回矩阵），用于存储邻接表、入度数组与队列。
# ============================================================================

class Solution:
    def buildMatrix(
        self, k: int, rowConditions: list[list[int]], colConditions: list[list[int]]
    ) -> list[list[int]]:
        def f(cond):
            g = defaultdict(list)
            indeg = [0] * (k + 1)
            for a, b in cond:
                # 根据约束建有向图并统计各节点入度
                g[a].append(b)
                indeg[b] += 1
            q = deque([i for i, v in enumerate(indeg[1:], 1) if v == 0])
            res = []
            while q:
                for _ in range(len(q)):
                    i = q.popleft()
                    res.append(i)
                    for j in g[i]:
                        indeg[j] -= 1
                        # 后继节点入度归零后入队继续拓扑排序
                        if indeg[j] == 0:
                            q.append(j)
            return None if len(res) != k else res

        row = f(rowConditions)
        col = f(colConditions)
        if row is None or col is None:
            return []
        ans = [[0] * k for _ in range(k)]
        m = [0] * (k + 1)
        for i, v in enumerate(col):
            # 记录每个数字在列序中的下标并填入矩阵
            m[v] = i
        for i, v in enumerate(row):
            ans[i][m[v]] = v
        return ans
