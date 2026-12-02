# ============================================================================
# 2174. 通过翻转行或列来去除所有的 1 II - 方法一：状态压缩 + BFS
#
# 【算法思路】
# 矩阵总格子数 m * n <= 15，可将整个 0/1 矩阵压缩为一个 m*n 位的二进制整数 state，第 i*n + j 位表示 grid[i][j] 的当前状态，目标是到达全 0 状态（state == 0）。
# 以初始 state 为起点进行 BFS 按层搜索：每步枚举一个位置 (i, j)（原矩阵中为 1），将 state 中第 i 行和第 j 列对应的所有二进制位清零得到新状态 nxt，若未访问过则入队；首次出队 state == 0 时的层数即为最少操作次数。
#
# 【图示推演】
# 以 grid = [[0,1,0],[1,0,1],[0,1,0]] (3x3) 为例：
#   初始 state: 4 个 1 位于 (0,1),(1,0),(1,2),(2,1)
#   第1层 BFS：选 (1,0) 清零第1行与第0列 -> 仅剩 (0,1),(2,1)
#   第2层 BFS：选 (2,1) 清零第2行与第1列 -> state == 0
#   首次到达 0 的层数为 2，返回 2
#
# 【复杂度分析】
# - 时间复杂度：O(2^(mn) * mn * (m + n))，最多访问 2^(mn) 个状态，每个状态最多枚举 mn 个格子并清除行列。
# - 空间复杂度：O(2^(mn))，用于 BFS 队列与去重哈希集合 vis。
# ============================================================================

class Solution:
    def removeOnes(self, grid: list[list[int]]) -> int:
        m, n = len(grid), len(grid[0])
        # 将矩阵中所有 1 的位置压缩为初始二进制状态 state
        state = sum(1 << (i * n + j) for i in range(m) for j in range(n) if grid[i][j])
        q = deque([state])
        vis = {state}
        ans = 0
        while q:
            for _ in range(len(q)):
                state = q.popleft()
                # BFS 首次出队全 0 状态，返回最少操作次数 ans
                if state == 0:
                    return ans
                for i in range(m):
                    for j in range(n):
                        if grid[i][j] == 0:
                            continue
                        nxt = state
                        for r in range(m):
                            # 清除第 j 列与第 i 行对应的所有位，生成下一个状态 nxt
                            nxt &= ~(1 << (r * n + j))
                        for c in range(n):
                            nxt &= ~(1 << (i * n + c))
                        if nxt not in vis:
                            vis.add(nxt)
                            q.append(nxt)
            ans += 1
        return -1
