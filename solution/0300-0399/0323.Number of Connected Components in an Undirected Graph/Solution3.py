# ============================================================================
# 323. 无向图中连通分量的数目 - 方法三：BFS
#
# 【算法思路】
# 与方法一类似，先根据边集构建无向邻接表 g，再用广度优先搜索替代递归 DFS。
# 枚举每个节点 i，若尚未访问，则答案加 1 并将 i 入队；在队列非空时不断出队并将未访问的邻居节点标记后入队，直至将该连通分量遍历完毕。
#
# 【图示推演】
# 以 n = 5, edges = [[0,1], [1,2], [3,4]] 为例：
#   i=0 未访问: ans=1, 队列 [0] -> 弹出 0 入队 1 -> 弹出 1 入队 2 -> 弹出 2
#   i=1, 2 已访问: 跳过
#   i=3 未访问: ans=2, 队列 [3] -> 弹出 3 入队 4 -> 弹出 4
#   遍历结束返回 ans = 2
#
# 【复杂度分析】
# 时间复杂度：O(n + m)，每个点与每条边各被处理一次。
# 空间复杂度：O(n + m)，邻接表与队列共占用 O(n + m) 空间。
# ============================================================================

class Solution:
    def countComponents(self, n: int, edges: list[list[int]]) -> int:
        g = [[] for _ in range(n)]
        # 构建无向邻接表
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)
        vis = set()
        ans = 0
        for i in range(n):
            # 跳过已访问节点
            if i in vis:
                continue
            vis.add(i)
            # 用双端队列从起点开始广度优先遍历
            q = deque([i])
            while q:
                a = q.popleft()
                for b in g[a]:
                    # 将未访问邻居标记后入队
                    if b not in vis:
                        vis.add(b)
                        q.append(b)
            ans += 1
        return ans
