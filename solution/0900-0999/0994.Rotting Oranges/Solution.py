# ============================================================================
# 994. 腐烂的橘子 - 方法一：BFS
# 【算法思路】
# 腐烂橘子每分钟同时向四周扩散，属于典型的多源广度优先搜索（无权图最短路）问题。
# 先扫描网格统计新鲜橘子总数 cnt，并将所有初始腐烂橘子坐标入队；随后按层进行 BFS，每层代表经过 1 分钟，将相邻新鲜橘子置为 2 并入队、递减 cnt；当 cnt 归零时直接返回当前分钟数，若队列清空仍有新鲜橘子则返回 -1。
# 【图示推演】
# 示例：grid = [[2,1,1],[1,1,0],[0,1,1]]，初始 cnt = 6，队列 = [(0,0)]
#   第 1 分钟：感染 (0,1), (1,0)，剩余 cnt = 4
#   第 2 分钟：感染 (0,2), (1,1)，剩余 cnt = 2
#   第 3 分钟：感染 (2,1)，剩余 cnt = 1
#   第 4 分钟：感染 (2,2)，cnt = 0 -> 返回 4
# 【复杂度分析】
# 时间复杂度：O(mn)，每个单元格至多入队一次。空间复杂度：O(mn)。
# ============================================================================

class Solution:
    def orangesRotting(self, grid: list[list[int]]) -> int:
        m, n = len(grid), len(grid[0])
        cnt = 0
        q = deque()
        for i, row in enumerate(grid):
            for j, x in enumerate(row):
                # 收集所有初始腐烂橘子作为多源起点，并统计新鲜橘子数
                if x == 2:
                    q.append((i, j))
                elif x == 1:
                    cnt += 1
        ans = 0
        dirs = (-1, 0, 1, 0, -1)
        # 按层 BFS 扩散，每轮分钟数加 1
        while q and cnt:
            ans += 1
            for _ in range(len(q)):
                i, j = q.popleft()
                for a, b in pairwise(dirs):
                    x, y = i + a, j + b
                    if 0 <= x < m and 0 <= y < n and grid[x][y] == 1:
                        grid[x][y] = 2
                        q.append((x, y))
                        cnt -= 1
                        # 新鲜橘子数量归零时立即返回总耗时
                        if cnt == 0:
                            return ans
        return -1 if cnt else 0
