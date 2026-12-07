# ============================================================================
# 3283. 吃掉所有兵需要的最多移动次数 - 方法一：BFS + 状态压缩 + 记忆化搜索
# 【算法思路】
# 棋盘大小为 50x50，兵数 n <= 15。首先分别以每个兵和马的初始位置为起点做一次 BFS，预处理出点 i 到棋盘任意格 (x, y) 的马步最短距离 dist[i][x][y]。
# 随后用状态压缩博弈记忆化搜索 dfs(last, state, k)：last 表示马当前所在点编号（0..n-1 为兵，n 为起点），state 为剩余兵的位掩码，k 表示当前回合（1 为 Alice 取最大值，0 为 Bob 取最小值），枚举下一个要吃的兵进行转移。
# 【图示推演】
# 示例: kx=0, ky=2, positions=[[1,1],[2,2],[3,3]] (n=3)
# 1. BFS 预处理 dist[0..3][50][50]
# 2. 博弈搜索入口: dfs(last=3, state=111, k=1(Alice))
#    Alice 选兵1(2,2) 步数2 -> dfs(1, 101, 0(Bob))
#    Bob 选兵0或兵2(各2步) -> Alice 吃最后一个(4步) -> 2+2+4=8
# 【复杂度分析】
# 时间复杂度 O(n * m^2 + n^2 * 2^n)，空间复杂度 O(n * m^2 + n * 2^n)，其中 m = 50 为棋盘边长，n 为兵数。
# ============================================================================

class Solution:
    def maxMoves(self, kx: int, ky: int, positions: list[list[int]]) -> int:
        @cache
        # 记忆化博弈搜索：last 为当前点，state 为剩余兵掩码，k=1 为 Alice
        def dfs(last: int, state: int, k: int) -> int:
            if state == 0:
                return 0
            if k:
                res = 0
                for i, (x, y) in enumerate(positions):
                    if state >> i & 1:
                        # Alice 回合枚举吃掉第 i 个兵并最大化总步数
                        t = dfs(i, state ^ (1 << i), k ^ 1) + dist[last][x][y]
                        if res < t:
                            res = t
                return res
            else:
                res = inf
                for i, (x, y) in enumerate(positions):
                    if state >> i & 1:
                        # Bob 回合枚举吃掉第 i 个兵并最小化总步数
                        t = dfs(i, state ^ (1 << i), k ^ 1) + dist[last][x][y]
                        if res > t:
                            res = t
                return res

        n = len(positions)
        m = 50
        dist = [[[-1] * m for _ in range(m)] for _ in range(n + 1)]
        dx = [1, 1, 2, 2, -1, -1, -2, -2]
        dy = [2, -2, 1, -1, 2, -2, 1, -1]
        positions.append([kx, ky])
        for i, (x, y) in enumerate(positions):
            dist[i][x][y] = 0
            q = deque([(x, y)])
            step = 0
            # BFS 预处理每个兵和马初始位置到棋盘各格的最短步数
            while q:
                step += 1
                for _ in range(len(q)):
                    x1, y1 = q.popleft()
                    for j in range(8):
                        x2, y2 = x1 + dx[j], y1 + dy[j]
                        if 0 <= x2 < m and 0 <= y2 < m and dist[i][x2][y2] == -1:
                            dist[i][x2][y2] = step
                            q.append((x2, y2))

        ans = dfs(n, (1 << n) - 1, 1)
        dfs.cache_clear()
        return ans
