# ============================================================================
# 1263. 推箱子 - 方法一：双端队列 + 0-1 BFS
#
# 【算法思路】
# 将 (玩家位置, 箱子位置) 压缩为一维坐标对 (f(si, sj), f(bi, bj)) 作为图中的状态节点，目标是用最少的「推动次数」使箱子到达 'T'。
# 玩家在空地上自由移动不消耗推箱次数（边权为 0），当玩家走入箱子当前格并将箱子沿同方向推进一格时消耗 1 次推动（边权为 1）。
# 采用 0-1 BFS（双端队列）：边权为 0 的新状态压入队头，边权为 1 的新状态压入队尾，配合二维布尔数组 vis 去重，首次出队且箱子位于 'T' 时的推动次数 d 即为最优解。
#
# 【图示推演】
# 初始状态 (S, B, d=0) 入队
# 玩家普通移动 (sx, sy) != (bi, bj): 代价 0 -> (S', B, d) 从队头入队
# 玩家推动箱子 (sx, sy) == (bi, bj) 且 (bx, by) 可达: 代价 1 -> (B, B', d+1) 从队尾入队
# 首次弹出 grid[bi][bj] == 'T' 即返回最少推箱次数 d
#
# 【复杂度分析】
# 时间复杂度：O(m^2 * n^2)，状态总数为 (m * n)^2，每个状态最多入队出队一次。
# 空间复杂度：O(m^2 * n^2)，用于存储访问标记数组 vis 与双端队列。
# ============================================================================

class Solution:
    def minPushBox(self, grid: list[list[str]]) -> int:
        def f(i: int, j: int) -> int:
            return i * n + j

        def check(i: int, j: int) -> bool:
            return 0 <= i < m and 0 <= j < n and grid[i][j] != "#"

        for i, row in enumerate(grid):
            for j, c in enumerate(row):
                if c == "S":
                    si, sj = i, j
                elif c == "B":
                    bi, bj = i, j
        m, n = len(grid), len(grid[0])
        dirs = (-1, 0, 1, 0, -1)
        q = deque([(f(si, sj), f(bi, bj), 0)])
        vis = [[False] * (m * n) for _ in range(m * n)]
        vis[f(si, sj)][f(bi, bj)] = True
        while q:
            s, b, d = q.popleft()
            bi, bj = b // n, b % n
            # 箱子到达目标 'T'，直接返回最少推动次数
            if grid[bi][bj] == "T":
                return d
            si, sj = s // n, s % n
            for a, b in pairwise(dirs):
                sx, sy = si + a, sj + b
                if not check(sx, sy):
                    continue
                if sx == bi and sy == bj:
                    bx, by = bi + a, bj + b
                    if not check(bx, by) or vis[f(sx, sy)][f(bx, by)]:
                        continue
                    vis[f(sx, sy)][f(bx, by)] = True
                    # 推动箱子（代价 +1），从右侧压入双端队列尾部
                    q.append((f(sx, sy), f(bx, by), d + 1))
                elif not vis[f(sx, sy)][f(bi, bj)]:
                    vis[f(sx, sy)][f(bi, bj)] = True
                    # 玩家普通移动（代价 0），从左侧压入双端队列头部
                    q.appendleft((f(sx, sy), f(bi, bj), d))
        return -1
