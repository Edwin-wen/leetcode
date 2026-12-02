# ============================================================================
# 1274. 矩形内船只的数目 - 方法一：四叉树分治（递归）
# 【算法思路】
# 题目保证矩形内至多只有 10 艘船，且提供了区域查询接口 sea.hasShips(topRight, bottomLeft)。
# 采用二维四分治：若当前矩形非法（x1 > x2 或 y1 > y2）或 hasShips 返回 false，直接剪枝返回 0；若退化为单个点且有船，则返回 1。
# 否则以中点 (midx, midy) 将矩形划分为 4 个互不重叠的子矩形，递归统计并相加。
# 【图示推演】
# 矩形 [x1..x2] x [y1..y2] 按 midx=(x1+x2)/2, midy=(y1+y2)/2 四等分：
#   +------------------+------------------+
#   | b: [x1,midx]     | a: [midx+1,x2]   |
#   |    x [midy+1,y2] |    x [midy+1,y2] |
#   +------------------+------------------+
#   | c: [x1,midx]     | d: [midx+1,x2]   |
#   |    x [y1,midy]   |    x [y1,midy]   |
#   +------------------+------------------+
# 无船的子矩形会在入口处被 hasShips 直接剪枝，查询集中在有船路径上。
# 【复杂度分析】
# 时间复杂度：O(C * log(max(m, n)))，其中 C <= 10 为船只数，m, n 为矩形边长；空间复杂度：O(log(max(m, n)))。
# ============================================================================

# """
# This is Sea's API interface.
# You should not implement it, or speculate about its implementation
# """
# class Sea:
#    def hasShips(self, topRight: 'Point', bottomLeft: 'Point') -> bool:
#
# class Point:
# 	def __init__(self, x: int, y: int):
# 		self.x = x
# 		self.y = y


class Solution:
    def countShips(self, sea: "Sea", topRight: "Point", bottomLeft: "Point") -> int:
        def dfs(topRight, bottomLeft):
            x1, y1 = bottomLeft.x, bottomLeft.y
            x2, y2 = topRight.x, topRight.y
            if x1 > x2 or y1 > y2:
                return 0
            # 区域内无船则直接剪枝返回 0
            if not sea.hasShips(topRight, bottomLeft):
                return 0
            # 区域收缩为单点且有船，返回 1
            if x1 == x2 and y1 == y2:
                return 1
            midx = (x1 + x2) >> 1
            midy = (y1 + y2) >> 1
            # 按中点拆分为四个互不重叠的子矩形递归求和
            a = dfs(topRight, Point(midx + 1, midy + 1))
            b = dfs(Point(midx, y2), Point(x1, midy + 1))
            c = dfs(Point(midx, midy), bottomLeft)
            d = dfs(Point(x2, midy), Point(midx + 1, y1))
            return a + b + c + d

        return dfs(topRight, bottomLeft)
