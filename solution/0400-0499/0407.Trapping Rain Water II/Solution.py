# ============================================================================
# 407. 接雨水 II - 方法一：优先队列（小根堆）
#
# 【题目描述】
# 给你一个 m x n 的矩阵，其中的值均为非负整数，代表二维高度图每个单元的高度，请计算图中形状最多能接多少体积的雨水。
#
# 示例 1:
#
# [图示见题面]
#
# 输入: heightMap = [[1,4,3,1,3,2],[3,2,1,3,2,4],[2,3,3,2,3,1]]
# 输出: 4
# 解释: 下雨后，雨水将会被上图蓝色的方块中。总的接雨水量为1+2+1=4。
#
# 示例 2:
#
# [图示见题面]
#
# 输入: heightMap = [[3,3,3,3,3],[3,2,2,2,3],[3,2,1,2,3],[3,2,2,2,3],[3,3,3,3,3]]
# 输出: 10
#
# 提示:
#
# - m == heightMap.length
#
# - n == heightMap[i].length
#
# - 1 <= m, n <= 200
#
# - 0 <= heightMap[i][j] <= 2 * 10^4
#
# 【算法思路】
# 二维矩阵中水会从最外圈边界流出，任意格子的最终蓄水高度由「所有通往边界路径上的最大高度的最小值」（木桶短板）决定。
# 将矩阵四条边界上的格子作为初始围栏加入小根堆并标记已访问；每次弹出当前堆中最低的围栏 (h, i, j) 向四周未访问邻居 (x, y) 扩展。
# 若邻居高度 heightMap[x][y] < h，则该格可积水 h - heightMap[x][y]，并将更新后的围栏高度 max(h, heightMap[x][y]) 入堆作为新边界。
#
# 【图示推演】
# 以 heightMap = [[3,3,3],[3,1,3],[3,3,3]] 为例：
#   边界高度全为 3 入堆，中心 (1,1) 高度为 1 未入堆。
#   弹出最低边界 (h=3) 访问邻居 (1,1)：
#     1 < 3 -> 积水 += 3 - 1 = 2
#     以新围栏高度 max(3, 1) = 3 入堆并标记已访问。
#   所有格子均访问完毕，总接水量 = 2。
#
# 【复杂度分析】
# 时间复杂度：O(mn log(mn))，每个单元格最多入堆、出堆各一次。
# 空间复杂度：O(mn)，访问数组 vis 与小根堆最多存储 mn 个元素。
# ============================================================================

class Solution:
    def trapRainWater(self, heightMap: list[list[int]]) -> int:
        m, n = len(heightMap), len(heightMap[0])
        vis = [[False] * n for _ in range(m)]
        pq = []
        for i in range(m):
            for j in range(n):
                # 将矩形四条边上的格子作为初始围栏压入小根堆
                if i == 0 or i == m - 1 or j == 0 or j == n - 1:
                    heappush(pq, (heightMap[i][j], i, j))
                    vis[i][j] = True
        ans = 0
        dirs = (-1, 0, 1, 0, -1)
        while pq:
            # 弹出当前最矮瓶颈围栏向四连通方向扩展
            h, i, j = heappop(pq)
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                if x >= 0 and x < m and y >= 0 and y < n and not vis[x][y]:
                    # 若未访问邻居低于当前水位 h，累加两者高度差
                    ans += max(0, h - heightMap[x][y])
                    vis[x][y] = True
                    # 以 max(h, heightMap[x][y]) 作为更新后的围栏高度入堆
                    heappush(pq, (max(h, heightMap[x][y]), x, y))
        return ans
