# ============================================================================
# 1453. 圆形靶内的最大飞镖数量 - 方法一：枚举两点确定候选圆心
# 【题目描述】
# Alice 向一面非常大的墙上掷出 n 支飞镖。给你一个数组 darts ，其中 darts[i] = [x_i, y_i] 表示 Alice 掷出的第 i 支飞镖落在墙上的位置。
#
# Bob 知道墙上所有 n 支飞镖的位置。他想要往墙上放置一个半径为 r 的圆形靶。使 Alice 掷出的飞镖尽可能多地落在靶上。
#
# 给你整数 r ，请返回能够落在 任意 半径为 r 的圆形靶内或靶上的最大飞镖数。
#
# 示例 1 ：
#
# [图示见题面]
#
# 输入：darts = [[-2,0],[2,0],[0,2],[0,-2]], r = 2
# 输出：4
# 解释：如果圆形靶的圆心为 (0,0) ，半径为 2 ，所有的飞镖都落在靶上，此时落在靶上的飞镖数最大，值为 4 。
#
# 示例 2 ：
#
# [图示见题面]
#
# 输入：darts = [[-3,0],[3,0],[2,6],[5,4],[0,9],[7,8]], r = 5
# 输出：5
# 解释：如果圆形靶的圆心为 (0,4) ，半径为 5 ，则除了 (7,8) 之外的飞镖都落在靶上，此时落在靶上的飞镖数最大，值为 5 。
#
# 提示：
#
# - 1 <= darts.length <= 100
#
# - darts[i].length == 2
#
# - -10^4 <= x_i, y_i <= 10^4
#
# - darts 中的元素互不相同
#
# - 1 <= r <= 5000
#
# 【算法思路】
# 若最优圆至少覆盖 2 个点，总可将圆平移直至至少有 2 个飞镖落在圆周上；否则答案至少为 1。
# 枚举任意两点 P1, P2，若其距离 d <= 2r，由中垂线几何性质可算出以半径 r 过两点的两个候选圆心；对每个候选圆心统计落在圆内或圆周上（加 1e-7 浮点容差）的飞镖数并取最大值。
# 【图示推演】
# 已知 P1(x1,y1), P2(x2,y2), 距离 d <= 2r, 中点 M((x1+x2)/2, (y1+y2)/2)
# 圆心到中点距离 h = sqrt(r^2 - (d/2)^2)
# 单位法向量 n = (dy/d, -dx/d)
# 两个候选圆心：C1 = M + h*n, C2 = M - h*n -> 分别统计距离 <= r + 1e-7 的点数
# 【复杂度分析】
# 时间复杂度 O(n^3)，空间复杂度 O(1)，其中 n <= 100 为飞镖数量。
# ============================================================================

class Solution:
    def numPoints(self, darts: list[list[int]], r: int) -> int:
        def countDarts(x, y):
            count = 0
            for x1, y1 in darts:
                # 加上 1e-7 浮点容差，统计落在圆内及圆周上的飞镖数
                if dist((x, y), (x1, y1)) <= r + 1e-7:
                    count += 1
            return count

        def possibleCenters(x1, y1, x2, y2):
            dx, dy = x2 - x1, y2 - y1
            d = sqrt(dx * dx + dy * dy)
            if d > 2 * r:
                return []
            mid_x, mid_y = (x1 + x2) / 2, (y1 + y2) / 2
            # 由中垂线和勾股定理求两个候选圆心坐标
            dist_to_center = sqrt(r * r - (d / 2) * (d / 2))
            offset_x = dist_to_center * dy / d
            offset_y = dist_to_center * -dx / d
            return [
                (mid_x + offset_x, mid_y + offset_y),
                (mid_x - offset_x, mid_y - offset_y),
            ]

        n = len(darts)
        max_darts = 1

        for i in range(n):
            for j in range(i + 1, n):
                # 枚举所有点对并更新覆盖飞镖数的最大值
                centers = possibleCenters(
                    darts[i][0], darts[i][1], darts[j][0], darts[j][1]
                )
                for center in centers:
                    max_darts = max(max_darts, countDarts(center[0], center[1]))

        return max_darts
