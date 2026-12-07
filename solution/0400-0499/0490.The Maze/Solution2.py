# ============================================================================
# 490. 迷宫 - 方法二：广度优先搜索（BFS）
#
# 【题目描述】
# 由空地（用 0 表示）和墙（用 1 表示）组成的迷宫 maze 中有一个球。球可以途经空地向 上、下、左、右 四个方向滚动，且在遇到墙壁前不会停止滚动。当球停下时，可以选择向下一个方向滚动。
#
# 给你一个大小为 m x n 的迷宫 maze ，以及球的初始位置 start 和目的地 destination ，其中 start = [start_row, start_col] 且 destination = [destination_row, destination_col] 。请你判断球能否在目的地停下：如果可以，返回 true ；否则，返回 false 。
#
# 你可以 假定迷宫的边缘都是墙壁（参考示例）。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：maze = [[0,0,1,0,0],[0,0,0,0,0],[0,0,0,1,0],[1,1,0,1,1],[0,0,0,0,0]], start = [0,4], destination = [4,4]
# 输出：true
# 解释：一种可能的路径是 : 左 -> 下 -> 左 -> 下 -> 右 -> 下 -> 右。
#
# 示例 2：
#
# [图示见题面]
#
# 输入：maze = [[0,0,1,0,0],[0,0,0,0,0],[0,0,0,1,0],[1,1,0,1,1],[0,0,0,0,0]], start = [0,4], destination = [3,2]
# 输出：false
# 解释：不存在能够使球停在目的地的路径。注意，球可以经过目的地，但无法在那里停驻。
#
# 示例 3：
#
# 输入：maze = [[0,0,0,0,0],[1,1,0,0,1],[0,0,0,0,0],[0,1,0,0,1],[0,1,0,0,0]], start = [4,3], destination = [0,1]
# 输出：false
#
# 提示：
#
# - m == maze.length
#
# - n == maze[i].length
#
# - 1 <= m, n <= 100
#
# - maze[i][j] is 0 or 1.
#
# - start.length == 2
#
# - destination.length == 2
#
# - 0 <= start_row, destination_row < m
#
# - 0 <= start_col, destination_col < n
#
# - 球和目的地都在空地上，且初始时它们不在同一位置
#
# - 迷宫 至少包括 2 块空地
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
