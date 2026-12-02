# ============================================================================
# 417. 太平洋大西洋水流问题 - 方法一：多源 BFS 逆流搜索
#
# 【算法思路】
# 正向从每个格子往低处流水需要重复探索大量公共路径。逆向思考：水只能从高处或等高处流向低处，因此从太平洋边界（左、上）和大西洋边界（右、下）各自出发，逆流向「高度不低于当前格」的邻格爬坡。
# 分别用队列 q1、q2 和访问矩阵 vis1、vis2 对两大洋执行多源广度优先搜索（BFS）。
# 搜索结束后，同时被 vis1[i][j] 和 vis2[i][j] 标记为 true 的单元格即为雨水可同时流向太平洋和大西洋的坐标。
#
# 【图示推演】
# 逆流规则：当前格 (x, y) -> 邻格 (nx, ny) 需满足 heights[nx][ny] >= heights[x][y]
#   太平洋边界 (上边 & 左边) ===多源 BFS===> 标记 vis1
#   大西洋边界 (下边 & 右边) ===多源 BFS===> 标记 vis2
#   最终答案 = { (i, j) | vis1[i][j] && vis2[i][j] }
#
# 【复杂度分析】
# 时间复杂度：O(mn)，两次 BFS 中每个单元格最多入队一次。
# 空间复杂度：O(mn)，两个布尔访问矩阵与队列最多存储 mn 个元素。
# ============================================================================

class Solution:
    def pacificAtlantic(self, heights: list[list[int]]) -> list[list[int]]:
        def bfs(q: Deque[Tuple[int, int]], vis: list[list[bool]]) -> None:
            while q:
                x, y = q.popleft()
                for dx, dy in pairwise(dirs):
                    nx, ny = x + dx, y + dy
                    # 逆向水流条件：相邻格子高度不低于当前格高度
                    if (
                        0 <= nx < m
                        and 0 <= ny < n
                        and not vis[nx][ny]
                        and heights[nx][ny] >= heights[x][y]
                    ):
                        vis[nx][ny] = True
                        q.append((nx, ny))

        m, n = len(heights), len(heights[0])
        vis1 = [[False] * n for _ in range(m)]
        vis2 = [[False] * n for _ in range(m)]
        q1: Deque[Tuple[int, int]] = deque()
        q2: Deque[Tuple[int, int]] = deque()
        dirs = (-1, 0, 1, 0, -1)

        # 把左边界、右边界分别加入太平洋与大西洋起点队列
        for i in range(m):
            q1.append((i, 0))
            vis1[i][0] = True
            q2.append((i, n - 1))
            vis2[i][n - 1] = True

        # 把上边界、下边界分别加入对应队列
        for j in range(n):
            q1.append((0, j))
            vis1[0][j] = True
            q2.append((m - 1, j))
            vis2[m - 1][j] = True

        bfs(q1, vis1)
        bfs(q2, vis2)

        # 返回两个大洋均可逆向到达的交集单元格
        return [[i, j] for i in range(m) for j in range(n) if vis1[i][j] and vis2[i][j]]
