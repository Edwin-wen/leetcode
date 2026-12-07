# ============================================================================
# 3235. 判断矩形的两个角落是否可达 - 方法一：DFS + 数学
# 【算法思路】
# 若起点 (0, 0) 或终点 (xCorner, yCorner) 落在任意圆内（含边界），则必然不可达；否则只有当若干在矩形内相交的圆连通并同时触碰「左/上边界」与「右/下边界」时，才会阻断对角路径。
# 从所有触碰左或上边界的圆出发做 DFS，若两圆相交且连心线上按半径比例分割的交点位于矩形内部，则沿该边继续搜索，一旦触及右或下边界即返回不可达。
# 【图示推演】
# 矩形 (0,0)-(xCorner,yCorner):
#   上边界 ───────┐
#   │   ○─○       │  若圆链连通 左╱上边界 与 右╱下边界
#   │      ╲      │  则完全阻断 (0,0) -> (xCorner,yCorner)
#   └───────●─────┘  下边界
# 对每个触碰左╱上边界的圆执行 DFS，判定能否到达触碰右╱下边界的圆
# 【复杂度分析】
# 时间复杂度 O(n^2)，空间复杂度 O(n)，其中 n 为圆的数量。
# ============================================================================

class Solution:
    def canReachCorner(
        self, xCorner: int, yCorner: int, circles: list[list[int]]
    ) -> bool:
        def in_circle(x: int, y: int, cx: int, cy: int, r: int) -> int:
            return (x - cx) ** 2 + (y - cy) ** 2 <= r**2

        def cross_left_top(cx: int, cy: int, r: int) -> bool:
            a = abs(cx) <= r and 0 <= cy <= yCorner
            b = abs(cy - yCorner) <= r and 0 <= cx <= xCorner
            return a or b

        def cross_right_bottom(cx: int, cy: int, r: int) -> bool:
            a = abs(cx - xCorner) <= r and 0 <= cy <= yCorner
            b = abs(cy) <= r and 0 <= cx <= xCorner
            return a or b

        def dfs(i: int) -> bool:
            x1, y1, r1 = circles[i]
            # 已到达触碰右或下边界的圆，说明路径被阻断
            if cross_right_bottom(x1, y1, r1):
                return True
            vis[i] = True
            for j, (x2, y2, r2) in enumerate(circles):
                if vis[j] or not ((x1 - x2) ** 2 + (y1 - y2) ** 2 <= (r1 + r2) ** 2):
                    continue
                if (
                    # 两圆相交且连心线定比分点在矩形内部，继续深搜圆 j
                    (x1 * r2 + x2 * r1 < (r1 + r2) * xCorner)
                    and (y1 * r2 + y2 * r1 < (r1 + r2) * yCorner)
                    and dfs(j)
                ):
                    return True
            return False

        vis = [False] * len(circles)
        for i, (x, y, r) in enumerate(circles):
            # 起点或终点被圆覆盖，直接返回不可达
            if in_circle(0, 0, x, y, r) or in_circle(xCorner, yCorner, x, y, r):
                return False
            if (not vis[i]) and cross_left_top(x, y, r) and dfs(i):
                return False
        return True
