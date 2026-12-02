# ============================================================================
# 2146. 价格范围内最高排名的 K 样物品 - 方法一：BFS + 排序
# 【算法思路】
# 从起点 start 出发执行广度优先搜索（BFS），按层扩展即可得到起点到每个可达格子的最短步数 step；访问后将 grid[nx][ny] 置为 0 以避免重复入队。
# 在遍历过程中，将所有价格落在 [low, high] 内的物品按四元组 (距离, 价格, 行, 列) 收集到列表 pq 中；搜索结束后对 pq 升序排序并截取前 k 个坐标返回。
# 【图示推演】
# 以 grid = [[1,2,0,1],[1,3,0,1],[0,2,5,1]], pricing = [2,5], start = [0,0], k = 3 为例：
#   BFS 收集候选 (距离, 价格, 行, 列): (1,2,0,1), (2,3,1,1), (3,2,2,1), (4,5,2,2)
#   按四元组升序排序并取前 3 个坐标: [[0,1], [1,1], [2,1]]
# 【复杂度分析】
# 时间复杂度：O(m * n * log(m * n))，空间复杂度：O(m * n)，其中 m 和 n 分别为网格的行数和列数。
# ============================================================================

class Solution:
    def highestRankedKItems(
        self, grid: list[list[int]], pricing: list[int], start: list[int], k: int
    ) -> list[list[int]]:
        m, n = len(grid), len(grid[0])
        row, col = start
        low, high = pricing
        q = deque([(row, col)])
        pq = []
        if low <= grid[row][col] <= high:
            pq.append((0, grid[row][col], row, col))
        grid[row][col] = 0
        dirs = (-1, 0, 1, 0, -1)
        step = 0
        # 按层 BFS 扩展，step 即为起点到当前层的最短距离
        while q:
            step += 1
            for _ in range(len(q)):
                x, y = q.popleft()
                for a, b in pairwise(dirs):
                    nx, ny = x + a, y + b
                    if 0 <= nx < m and 0 <= ny < n and grid[nx][ny] > 0:
                        if low <= grid[nx][ny] <= high:
                            # 收集价格在 [low, high] 范围内的物品四元组 (距离, 价格, 行, 列)
                            pq.append((step, grid[nx][ny], nx, ny))
                        grid[nx][ny] = 0
                        q.append((nx, ny))
        # 按四元组字典序升序排序并截取前 k 个坐标
        pq.sort()
        return [list(x[2:]) for x in pq[:k]]
