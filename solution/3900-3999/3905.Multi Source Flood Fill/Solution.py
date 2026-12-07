# ============================================================================
# 3905. 多源图像渲染 - 方法一：多源 BFS
# 【算法思路】
# 将所有初始源点同时入队并写入结果网格 ans，按时间步分层进行多源广度优先搜索。
# 每一时间步用哈希表 vis 汇聚本轮新到达的未着色单元格，对同一单元格保留最大颜色值；本轮扩展结束后统一写入 ans 并作为下一轮队列，直至队列为空。
# 【图示推演】
# 以 n=3, m=3, sources=[[0,0,1],[2,2,2]] 为例：
# t=0: [1,0,0] / [0,0,0] / [0,0,2]
# t=1: [1,1,0] / [1,0,2] / [0,2,2]
# t=2: (0,2),(1,1),(2,0) 同时被颜色 1 和 2 到达，取最大值 2
# 最终: [1,1,2] / [1,2,2] / [2,2,2]
# 【复杂度分析】
# 时间复杂度：O(nm)，每个单元格最多被正式着色并入队一次。
# 空间复杂度：O(nm)，用于存储结果网格、队列及单轮哈希表 vis。
# ============================================================================

class Solution:
    def colorGrid(self, n: int, m: int, sources: list[list[int]]) -> list[list[int]]:
        ans = [[0] * m for _ in range(n)]
        q = sources
        dirs = (-1, 0, 1, 0, -1)
        # 将所有初始源点颜色写入结果网格
        for r, c, color in q:
            ans[r][c] = color
        while q:
            # 用哈希表 vis 暂存本时间步新到达单元格的最大颜色
            vis = defaultdict(int)
            for r, c, color in q:
                for a, b in pairwise(dirs):
                    x, y = r + a, c + b
                    # 越界或已着色的单元格不再扩散
                    if not 0 <= x < n or not 0 <= y < m or ans[x][y]:
                        continue
                    vis[(x, y)] = max(vis[(x, y)], color)
            q.clear()
            # 本步结束后统一落盘着色并构建下一时间步队列
            for (x, y), color in vis.items():
                q.append((x, y, color))
                ans[x][y] = color
        return ans
