# ============================================================================
# 2069. 模拟行走机器人 II - 方法一：分类讨论
# 【算法思路】
# 机器人只在 width x height 网格的外圈边界上逆时针循环移动，记 mx = width - 1, my = height - 1，
# 一圈总步数（周长）为 p = 2 * mx + 2 * my。每次 step(num) 只需将累计步数 cur = (cur + num) % p 并标记 moved = true。
# 查询位置和朝向时，根据 cur 落在四条边中的哪一段直接计算坐标与方向：
# 特别地，未移动过时在 (0, 0) 朝向 East；若已移动过且 cur == 0（回到原点），则是从西边向下走回原点，朝向为 South。
# 【图示推演】
# 以 width = 6, height = 3 为例: mx = 5, my = 2, 周长 p = 14
# 下边 (East):  d ∈ [0, 5]   -> 坐标 (d, 0)，d=0 且已移动时朝 South
# 右边 (North): d ∈ (5, 7]   -> 坐标 (5, d-5)
# 上边 (West):  d ∈ (7, 12]  -> 坐标 (5-(d-7), 2)
# 左边 (South): d ∈ (12, 14) -> 坐标 (0, 2-(d-12))
# 【复杂度分析】
# 时间复杂度：初始化、step、getPos、getDir 均为 O(1)。
# 空间复杂度：O(1)，仅维护常数个状态变量。
# ============================================================================

class Robot:

    def __init__(self, width: int, height: int):
        self.mx = width - 1
        self.my = height - 1
        # 计算矩形边界一圈的步数周期 p = 2*mx + 2*my
        self.p = 2 * self.mx + 2 * self.my
        self.cur = 0
        self.moved = False

    def step(self, num: int) -> None:
        self.moved = True
        # 标记已移动并对周期 p 取模更新当前位置
        self.cur = (self.cur + num) % self.p

    def getPos(self) -> list[int]:
        d = self.cur
        mx, my = self.mx, self.my
        # 根据 d 所在边界段还原机器人的 [x, y] 坐标
        if 0 <= d <= mx:
            return [d, 0]
        if mx < d <= mx + my:
            return [mx, d - mx]
        if mx + my < d <= 2 * mx + my:
            return [mx - (d - (mx + my)), my]
        return [0, my - (d - (2 * mx + my))]

    def getDir(self) -> str:
        d = self.cur
        mx, my = self.mx, self.my
        # 未移动过朝 East；移动后 d == 0 说明绕圈回到原点，朝 South
        if not self.moved:
            return "East"
        if 1 <= d <= mx:
            return "East"
        elif mx < d <= mx + my:
            return "North"
        elif mx + my < d <= 2 * mx + my:
            return "West"
        return "South"


# Your Robot object will be instantiated and called as such:
# obj = Robot(width, height)
# obj.step(num)
# param_2 = obj.getPos()
# param_3 = obj.getDir()
