# ============================================================================
# 802. 找到最终的安全状态 - 方法一：反图 + 拓扑排序
# 【算法思路】
# 原图中出度为 0 的终端节点一定是安全节点；若一个节点的所有出边都指向安全节点，则该节点也是安全节点。
# 将原图的所有有向边反向构造反图 rg，原节点的出度即为反图中的入度 indeg。
# 在反图上执行 BFS 拓扑排序：从所有入度为 0 的节点出发，不断削减反图邻接点的入度，入度降为 0 则入队。最终所有入度为 0 的节点即为全部安全节点。
# 【图示推演】
# 以 graph = [[1,2],[2,3],[5],[0],[5],[],[]] 为例：
#   初始反图入度(原出度): indeg = [2, 2, 1, 1, 1, 0, 0]，队列 q = [5, 6]
#   弹出 5 -> 反图边 5->2, 5->4 使 indeg[2]=0, indeg[4]=0 -> 入队 2, 4
#   弹出 6, 2, 4 -> indeg[0]=1, indeg[1]=1 无法归零（0->1->3->0 成环）
#   最终 indeg == 0 的节点为 [2, 4, 5, 6]。
# 【复杂度分析】
# 时间复杂度：O(n + m)，其中 n 为节点数，m 为边数，建反图与拓扑排序均为线性。
# 空间复杂度：O(n + m)，用于存储反图邻接表、入度数组和队列。
# ============================================================================

class Solution:
    def eventualSafeNodes(self, graph: list[list[int]]) -> list[int]:
        rg = defaultdict(list)
        indeg = [0] * len(graph)
        for i, vs in enumerate(graph):
            for j in vs:
                # 构建反图 rg，原出度即为反图入度 indeg
                rg[j].append(i)
            indeg[i] = len(vs)
        q = deque([i for i, v in enumerate(indeg) if v == 0])
        while q:
            i = q.popleft()
            for j in rg[i]:
                # 拓扑排序递减入度，归零节点即为新确认的安全节点
                indeg[j] -= 1
                if indeg[j] == 0:
                    q.append(j)
        # 返回所有入度为 0 的节点编号
        return [i for i, v in enumerate(indeg) if v == 0]
