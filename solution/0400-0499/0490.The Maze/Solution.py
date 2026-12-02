# ============================================================================
# 490. 迷宫 - 方法一：深度优先搜索（DFS）
#
# 【算法思路】
# 球一旦滚出就会沿着同一方向持续前进直到撞墙或边界停下，中间路过的格子不能作为转弯点，因此只需以「可停靠格子」作为状态节点做 DFS。
# 从起点出发，若当前停靠点已访问则剪枝返回；否则标记 vis[i][j] = true，沿四个方向一直模拟滚动到墙前得到新停靠点并递归搜索，最终判断终点是否被访问。
#
# 【图示推演】
# 球从 (i, j) 向方向 (a, b) 滚动：
# (i, j) --[持续满足 maze[x+a][y+b]==0]--> ... --> 停靠点 (x, y)（前方是墙或越界）
# 仅对停靠点 (x, y) 标记 vis 并继续向四向递归，不标记途中经过的空格
# 若某次停靠点恰好为 destination，则 vis[dest] 置 true
#
# 【复杂度分析】
# 时间复杂度 O(mn(m + n))，空间复杂度 O(mn)。
# ============================================================================

class Solution:
    def hasPath(
        self, maze: list[list[int]], start: list[int], destination: list[int]
    ) -> bool:
        def dfs(i, j):
            # 已访问过的停靠格无需重复搜索
            if vis[i][j]:
                return
            vis[i][j] = True
            if [i, j] == destination:
                return
            for a, b in [[0, -1], [0, 1], [1, 0], [-1, 0]]:
                x, y = i, j
                # 沿方向 (a, b) 持续前滚直到遇到墙壁或边界
                while 0 <= x + a < m and 0 <= y + b < n and maze[x + a][y + b] == 0:
                    x, y = x + a, y + b
                # 从撞墙后的停靠坐标 (x, y) 递归展开
                dfs(x, y)

        m, n = len(maze), len(maze[0])
        vis = [[False] * n for _ in range(m)]
        dfs(start[0], start[1])
        return vis[destination[0]][destination[1]]
