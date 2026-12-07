# ============================================================================
# 3809. 最好可到达的塔 - 方法一：一次遍历
# 【算法思路】
# 每座塔是否可到达只取决于它与 center 的曼哈顿距离 |x - cx| + |y - cy| 是否不超过 radius。
# 维护当前最优塔的下标 idx（初始为 -1），遍历所有塔时跳过不可到达的塔。
# 对可到达的塔，依次按质量因子 q 更大、质量相同时坐标 (x, y) 字典序更小的规则更新 idx。
# 【图示推演】
# 示例：towers = [[1,2,5], [2,1,7], [3,1,9]], center = [1,1], radius = 2
#   i=0 (1,2,q=5): dist=|1-1|+|2-1|=1 <= 2 -> idx 更新为 0 (q=5)
#   i=1 (2,1,q=7): dist=|2-1|+|1-1|=1 <= 2 -> q=7 > 5 -> idx 更新为 1 (q=7)
#   i=2 (3,1,q=9): dist=|3-1|+|1-1|=2 <= 2 -> q=9 > 7 -> idx 更新为 2 (q=9)
# 遍历结束，idx=2，返回坐标 [3, 1]
# 【复杂度分析】
# 时间复杂度：O(n)，空间复杂度：O(1)，其中 n 为塔的数量。
# ============================================================================

class Solution:
    def bestTower(
        self, towers: list[list[int]], center: list[int], radius: int
    ) -> list[int]:
        cx, cy = center
        idx = -1
        for i, (x, y, q) in enumerate(towers):
            # 计算当前塔与中心点的曼哈顿距离
            dist = abs(x - cx) + abs(y - cy)
            # 跳过不可到达的塔
            if dist > radius:
                continue
            if (
                idx == -1
                or towers[idx][2] < q
                # 质量更高或同质量坐标切片字典序更小时更新最优下标
                or (towers[idx][2] == q and towers[i][:2] < towers[idx][:2])
            ):
                idx = i
        # 根据是否找到可达塔返回 [-1, -1] 或最优坐标
        return [-1, -1] if idx == -1 else towers[idx][:2]
