# ============================================================================
# 2368. 受限条件下可到达节点的数目 - 方法二：BFS
#
# 【算法思路】
# 建图后同样将所有受限节点预先标记为已访问，避免跨入受限分支。
# 使用队列从节点 0 开始广度优先搜索：每出队一个节点答案加一，并将其所有未访问邻居标记已访问后入队，队列为空时返回总数。
#
# 【图示推演】
# 示例：n = 7, restricted = [4, 5]
#   初始 vis={0, 4, 5}, q=[0], ans=0
#   弹出 0(ans=1) -> 邻居 1 入队；弹出 1(ans=2) -> 邻居 2, 3 入队
#   依次弹出 2(ans=3), 3(ans=4) -> 队列空，返回 4
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点至多入队出队一次。
# 空间复杂度：O(n)，用于邻接表、访问数组和队列。
# ============================================================================

class Solution:
    def reachableNodes(
        self, n: int, edges: list[list[int]], restricted: list[int]
    ) -> int:
        g = defaultdict(list)
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)
        # 将受限节点与起点 0 一并放入已访问集合
        vis = set(restricted + [0])
        q = deque([0])
        ans = 0
        while q:
            i = q.popleft()
            # 每出队一个节点即统计为一个可达节点
            ans += 1
            for j in g[i]:
                # 将未访问邻居入队并标记
                if j not in vis:
                    q.append(j)
                    vis.add(j)
        return ans
