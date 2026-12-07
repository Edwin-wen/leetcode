# ============================================================================
# 3394. 判断网格图能否被切割成块 - 方法一：坐标投影 + 扫描线
# 【算法思路】
# 两条平行切割线把所有互不重叠的矩形分成三块非空区域，等价于矩形在 x 轴或 y 轴上的投影区间合并后至少形成 3 个互不相交（允许端点相接）的独立区间块。
# 分别在 x 轴和 y 轴上构造扫描线事件：起点记为 1（覆盖数 +1），终点记为 0（覆盖数 -1），同坐标时终点 0 排在起点 1 之前以允许在贴边处切割。扫描过程中每当覆盖数 overlap 降回 0 即完成一个独立块，若独立块数 lines >= 3 则存在合法的两条切割线。
# 【图示推演】
# 示例 1: y 轴投影区间 [0,2], [2,4], [2,3], [4,5]
# 扫描线排序后: (0,+1)->(2,-1)[overlap=0, lines=1]->(2,+1)->(2,+1)->(3,-1)->(4,-1)[overlap=0, lines=2]->(4,+1)->(5,-1)[overlap=0, lines=3]
# lines = 3 >= 3（对应 y=2 与 y=4 两条水平切割线）-> 返回 true
# 【复杂度分析】
# 时间复杂度：O(m log m)，其中 m 为矩形数量，主要开销为排序。空间复杂度：O(m)。
# ============================================================================

class Solution:
    def countLineIntersections(self, coordinates: list[tuple[int, int]]) -> bool:
        lines = 0
        overlap = 0
        for value, marker in coordinates:
            if marker == 0:
                overlap -= 1
            else:
                overlap += 1

            # 覆盖数归零表示完成一个独立区间块，累计 >= 3 块即合法
            if overlap == 0:
                lines += 1

        return lines >= 3

    def checkValidCuts(self, n: int, rectangles: list[list[int]]) -> bool:
        y_coordinates = []
        x_coordinates = []

        for rect in rectangles:
            x1, y1, x2, y2 = rect
            y_coordinates.append((y1, 1))  # start
            y_coordinates.append((y2, 0))  # end

            x_coordinates.append((x1, 1))  # start
            x_coordinates.append((x2, 0))  # end

        # Sort by coordinate value, and for tie, put end (0) before start (1)
        # 按坐标升序且同坐标终点 (0) 在起点 (1) 之前排序
        y_coordinates.sort(key=lambda x: (x[0], x[1]))
        x_coordinates.sort(key=lambda x: (x[0], x[1]))

        # 检查水平或竖直方向是否存在合法的两条切割线
        return self.countLineIntersections(
            y_coordinates
        ) or self.countLineIntersections(x_coordinates)
