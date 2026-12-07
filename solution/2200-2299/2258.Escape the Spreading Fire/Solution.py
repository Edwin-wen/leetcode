# ============================================================================
# 2258. 逃离火灾 - 方法一：二分答案 + 多源 BFS
# 【题目描述】
# 给你一个下标从 0 开始大小为 m x n 的二维整数数组 grid ，它表示一个网格图。每个格子为下面 3 个值之一：
#
# - 0 表示草地。
#
# - 1 表示着火的格子。
#
# - 2 表示一座墙，你跟火都不能通过这个格子。
#
# 一开始你在最左上角的格子 (0, 0) ，你想要到达最右下角的安全屋格子 (m - 1, n - 1) 。每一分钟，你可以移动到 相邻 的草地格子。每次你移动 之后 ，着火的格子会扩散到所有不是墙的 相邻 格子。
#
# 请你返回你在初始位置可以停留的 最多 分钟数，且停留完这段时间后你还能安全到达安全屋。如果无法实现，请你返回 -1 。如果不管你在初始位置停留多久，你 总是 能到达安全屋，请你返回 10^9 。
#
# 注意，如果你到达安全屋后，火马上到了安全屋，这视为你能够安全到达安全屋。
#
# 如果两个格子有共同边，那么它们为 相邻 格子。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：grid = [[0,2,0,0,0,0,0],[0,0,0,2,2,1,0],[0,2,0,0,1,2,0],[0,0,2,2,2,0,2],[0,0,0,0,0,0,0]]
# 输出：3
# 解释：上图展示了你在初始位置停留 3 分钟后的情形。
# 你仍然可以安全到达安全屋。
# 停留超过 3 分钟会让你无法安全到达安全屋。
#
# 示例 2：
#
# [图示见题面]
#
# 输入：grid = [[0,0,0,0],[0,1,2,0],[0,2,0,0]]
# 输出：-1
# 解释：上图展示了你马上开始朝安全屋移动的情形。
# 火会蔓延到你可以移动的所有格子，所以无法安全到达安全屋。
# 所以返回 -1 。
#
# 示例 3：
#
# [图示见题面]
#
# 输入：grid = [[0,0,0],[2,2,0],[1,2,0]]
# 输出：1000000000
# 解释：上图展示了初始网格图。
# 注意，由于火被墙围了起来，所以无论如何你都能安全到达安全屋。
# 所以返回 10^9 。
#
# 提示：
#
# - m == grid.length
#
# - n == grid[i].length
#
# - 2 <= m, n <= 300
#
# - 4 <= m * n <= 2 * 10^4
#
# - grid[i][j] 是 0 ，1 或者 2 。
#
# - grid[0][0] == grid[m - 1][n - 1] == 0
#
# 【算法思路】
# 若在起点停留 t 分钟后仍能安全到达终点，则停留更短时间也一定可行，答案具有单调性，可在 [-1, m * n] 上二分最大停留时间。
# 判定 check(t)：先用多源 BFS 让火蔓延 t 分钟（若起点着火则直接失败）；随后人与火按分钟同步 BFS——每轮人先向未着火的相邻草地扩展一层，若到达安全屋 (m-1, n-1) 立即返回 true（允许与火同分钟抵达终点），本层结束后火再蔓延一分钟。
# 若二分结果 l == m * n，说明停留任意久都能到达，按题意返回 10^9；否则返回 l。
# 【图示推演】
# 二分上界 r = m * n, 下界 l = -1：
#   check(mid):
#     1. 火队列 q1 先执行 mid 次 spread -> 若 fire[0][0] 则返回 false
#     2. 人队列 q2 从 (0,0) 出发：每轮先扩展人一层（先跳过已着火格子，抵达 (m-1,n-1) 即成功），再执行一次 spread(q1)
#   若 l == m * n 返回 10^9，否则返回 l。
# 【复杂度分析】
# 时间复杂度：O(mn log(mn))，二分次数 O(log(mn))，每次 check 的 BFS 复杂度为 O(mn)。
# 空间复杂度：O(mn)，用于存储火势标记数组、访问标记数组及 BFS 队列。
# ============================================================================

class Solution:
    def maximumMinutes(self, grid: list[list[int]]) -> int:
        # spread：将当前着火边界向外扩散一分钟
        def spread(q: Deque[int]) -> Deque[int]:
            nq = deque()
            while q:
                i, j = q.popleft()
                for a, b in pairwise(dirs):
                    x, y = i + a, j + b
                    if 0 <= x < m and 0 <= y < n and not fire[x][y] and grid[x][y] == 0:
                        fire[x][y] = True
                        nq.append((x, y))
            return nq

        def check(t: int) -> bool:
            for i in range(m):
                for j in range(n):
                    fire[i][j] = False
            q1 = deque()
            for i, row in enumerate(grid):
                for j, x in enumerate(row):
                    if x == 1:
                        fire[i][j] = True
                        q1.append((i, j))
            # 先让火蔓延 t 分钟模拟在起点停留
            while t and q1:
                q1 = spread(q1)
                t -= 1
            if fire[0][0]:
                return False
            q2 = deque([(0, 0)])
            vis = [[False] * n for _ in range(m)]
            vis[0][0] = True
            # 人与火同步按层 BFS：人先扩展一层，随后火再扩散一分钟
            while q2:
                for _ in range(len(q2)):
                    i, j = q2.popleft()
                    if fire[i][j]:
                        continue
                    for a, b in pairwise(dirs):
                        x, y = i + a, j + b
                        if (
                            0 <= x < m
                            and 0 <= y < n
                            and not vis[x][y]
                            and not fire[x][y]
                            and grid[x][y] == 0
                        ):
                            if x == m - 1 and y == n - 1:
                                return True
                            vis[x][y] = True
                            q2.append((x, y))
                q1 = spread(q1)
            return False

        m, n = len(grid), len(grid[0])
        l, r = -1, m * n
        dirs = (-1, 0, 1, 0, -1)
        fire = [[False] * n for _ in range(m)]
        # 在 [-1, m*n] 上二分最大可行停留时间
        while l < r:
            mid = (l + r + 1) >> 1
            if check(mid):
                l = mid
            else:
                r = mid - 1
        return int(1e9) if l == m * n else l
