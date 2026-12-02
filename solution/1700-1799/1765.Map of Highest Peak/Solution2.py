# ============================================================================
# 1765. 地图中的最高点 - 方法二：按层多源 BFS
#
# 【算法思路】
# 与方法一核心等价，将所有水域格子作为初始源点（高度 0）入队，陆地格子初始化为 -1。
# 在 BFS 外层循环中按当前队列长度分层弹出节点，将未访问的四邻域陆地高度设为当前高度 + 1 并加入下一层。
#
# 【图示推演】
# 以 isWater = [[0, 1], [0, 0]] 为例：
#   第 0 层：[(0,1)] -> 高度 0
#   第 1 层：[(0,0), (1,1)] -> 高度 1
#   第 2 层：[(1,0)] -> 高度 2
#   最终得到高度矩阵 [[1, 0], [2, 1]]
#
# 【复杂度分析】
# 时间复杂度：O(m * n)，每个网格单元仅被访问一次。
# 空间复杂度：O(m * n)，用于存储 BFS 队列与结果矩阵。
# ============================================================================

class Solution:
    def highestPeak(self, isWater: list[list[int]]) -> list[list[int]]:
        m, n = len(isWater), len(isWater[0])
        ans = [[-1] * n for _ in range(m)]
        q = deque()
        for i, row in enumerate(isWater):
            for j, v in enumerate(row):
                # 将所有水域格子作为初始源点入队并设高度为 0
                if v:
                    q.append((i, j))
                    ans[i][j] = 0
        while q:
            # 按当前层长度逐层弹出扩展
            for _ in range(len(q)):
                i, j = q.popleft()
                for a, b in pairwise((-1, 0, 1, 0, -1)):
                    x, y = i + a, j + b
                    if 0 <= x < m and 0 <= y < n and ans[x][y] == -1:
                        # 更新未访问相邻陆地的高度并入队
                        ans[x][y] = ans[i][j] + 1
                        q.append((x, y))
        return ans
