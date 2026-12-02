# ============================================================================
# 490. 迷宫 - 方法二：广度优先搜索（BFS）
#
# 【算法思路】
# 与 DFS 相同，仅将「停靠点」视作图中的节点。将起点加入队列并标记已访问，每次出队后向四个方向一直滚动到墙前。
# 若某个方向滚动停下后恰好到达 destination 可立即返回 true；否则若该停靠点尚未访问，则标记并入队继续扩展。
#
# 【图示推演】
# 队列初始：[start]，vis[start] = true
# 出队 (i, j) -> 枚举 4 个方向沿空地滚动至墙前停靠点 (x, y)
# 若 (x, y) == destination -> 提前返回 true
# 否则若 !vis[x][y] -> 标记 vis[x][y]=true 并入队；队列空仍未到则返回 false
#
# 【复杂度分析】
# 时间复杂度 O(mn(m + n))，空间复杂度 O(mn)。
# ============================================================================

class Solution:
    def hasPath(
        self, maze: list[list[int]], start: list[int], destination: list[int]
    ) -> bool:
        m, n = len(maze), len(maze[0])
        q = deque([start])
        rs, cs = start
        vis = {(rs, cs)}
        while q:
            i, j = q.popleft()
            for a, b in [[0, -1], [0, 1], [-1, 0], [1, 0]]:
                x, y = i, j
                # 沿方向 (a, b) 不断滚动至不能再前进
                while 0 <= x + a < m and 0 <= y + b < n and maze[x + a][y + b] == 0:
                    x, y = x + a, y + b
                # 停靠坐标等于终点时直接返回 True
                if [x, y] == destination:
                    return True
                # 未访问过的停靠点加入 vis 并入队
                if (x, y) not in vis:
                    vis.add((x, y))
                    q.append((x, y))
        return False
