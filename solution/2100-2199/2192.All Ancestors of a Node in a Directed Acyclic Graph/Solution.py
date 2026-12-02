# ============================================================================
# 2192. 有向无环图中一个节点的所有祖先 - 方法一：BFS
# 【算法思路】
# 根据 edges 构建有向图的邻接表 g。由于结果要求每个节点的祖先列表按升序排列，可以从 0 到 n - 1 依次枚举每个节点 s 作为祖先起点。
# 对每个起点 s 做一次图遍历（BFS），将 s 加入所有从 s 出发可达的后代节点 j 的祖先列表 ans[j] 中，并用 vis 数组避免重复访问。因为 s 是从小到大枚举的，ans[j] 天然保持升序且无重复。
# 【图示推演】
# 以边集 [[0,3],[1,3],[3,5]] 为例：
# 枚举 s=0: BFS 可达 3, 5 -> ans[3]=[0], ans[5]=[0]
# 枚举 s=1: BFS 可达 3, 5 -> ans[3]=[0,1], ans[5]=[0,1]
# 枚举 s=3: BFS 可达 5    -> ans[5]=[0,1,3]
# 所有祖先列表自然升序，无需额外排序去重
# 【复杂度分析】
# 时间复杂度：O(n * (n + m))，其中 n 为节点数，m 为边数，共执行 n 次 BFS。
# 空间复杂度：O(n + m)，用于邻接表、队列与访问标记数组（不计答案数组空间）。
# ============================================================================

class Solution:
    def getAncestors(self, n: int, edges: list[list[int]]) -> list[list[int]]:
        def bfs(s: int):
            q = deque([s])
            vis = {s}
            while q:
                i = q.popleft()
                for j in g[i]:
                    # 若后代 j 未访问过，则标记访问并记录 s 为其祖先
                    if j not in vis:
                        vis.add(j)
                        q.append(j)
                        ans[j].append(s)

        g = defaultdict(list)
        # 构建有向图邻接表 g
        for u, v in edges:
            g[u].append(v)
        ans = [[] for _ in range(n)]
        # 按编号从小到大枚举起点 i，使每个节点的祖先列表天然升序
        for i in range(n):
            bfs(i)
        return ans
