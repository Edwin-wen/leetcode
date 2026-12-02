# ============================================================================
# 1210. 穿过迷宫的最少移动次数 - 方法一：BFS
# 【算法思路】
# 1. 长度为 2 的蛇可用尾部一维下标 a = i1*n + j1 与朝向 status（0 水平 / 1 垂直）唯一标识，状态总数最多 2*n^2。将 (a, b) 放入队列做按层 BFS，首次到达目标 (n^2-2, n^2-1) 的层数即为最少步数。
# 2. 每步尝试 4 种合法转移：整体右移、整体下移、水平时顺时针旋转（需下方两格均为空）、垂直时逆时针旋转（需右方两格均为空），通过 vis[a][status] 去重。
# 【图示推演】
# 起点: 尾(0,0) 头(0,1), status=0(水平)
# 每层枚举: 右移(j+1), 下移(i+1), 水平顺旋(需 grid[i1+1][j2]==0), 垂直逆旋(需 grid[i2][j1+1]==0)
# 首次出队 (n^2-2, n^2-1) 时返回当前层数 ans；队列耗尽则返回 -1
# 【复杂度分析】
# 时间复杂度：O(n^2)，每个状态至多入队一次；空间复杂度：O(n^2)。
# ============================================================================

class Solution:
    def minimumMoves(self, grid: list[list[int]]) -> int:
        def move(i1, j1, i2, j2):
            if 0 <= i1 < n and 0 <= j1 < n and 0 <= i2 < n and 0 <= j2 < n:
                a, b = i1 * n + j1, i2 * n + j2
                status = 0 if i1 == i2 else 1
                # 确认状态 (a, status) 未访问且两格均无障碍后入队
                if (a, status) not in vis and grid[i1][j1] == 0 and grid[i2][j2] == 0:
                    q.append((a, b))
                    vis.add((a, status))

        n = len(grid)
        target = (n * n - 2, n * n - 1)
        q = deque([(0, 1)])
        vis = {(0, 0)}
        ans = 0
        while q:
            for _ in range(len(q)):
                a, b = q.popleft()
                if (a, b) == target:
                    return ans
                i1, j1 = a // n, a % n
                i2, j2 = b // n, b % n
                move(i1, j1 + 1, i2, j2 + 1)
                move(i1 + 1, j1, i2 + 1, j2)
                # 水平状态顺时针旋转，需保证右下格为空
                if i1 == i2 and i1 + 1 < n and grid[i1 + 1][j2] == 0:
                    move(i1, j1, i1 + 1, j1)
                # 垂直状态逆时针旋转，需保证右下格为空
                if j1 == j2 and j1 + 1 < n and grid[i2][j1 + 1] == 0:
                    move(i1, j1, i1, j1 + 1)
            ans += 1
        return -1
