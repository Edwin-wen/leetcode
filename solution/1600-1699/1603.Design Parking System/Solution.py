# ============================================================================
# 1603. 设计停车系统 - 方法一：模拟
#
# 【算法思路】
# 停车场仅有大（1）、中（2）、小（3）三种车位，直接用数组 cnt 记录每种车位的剩余数量即可。
# 初始化时将 cnt 设为 [0, big, medium, small]，使车型编号 carType 可直接作为下标访问（无需额外分支判断）。
# 每次调用 addCar(carType) 时，若 cnt[carType] == 0 说明无空位返回 false；否则将对应余量减 1 并返回 true。
#
# 【图示推演】
# 以 ParkingSystem(1, 1, 0) 为例，cnt = [0, 1, 1, 0]：
#   addCar(1): cnt[1]=1 > 0 -> cnt[1] 变为 0，返回 true
#   addCar(2): cnt[2]=1 > 0 -> cnt[2] 变为 0，返回 true
#   addCar(3): cnt[3]=0 -> 返回 false
#   addCar(1): cnt[1]=0 -> 返回 false。
#
# 【复杂度分析】
# 时间复杂度：O(1)，初始化和每次 addCar 操作均为常数时间。
# 空间复杂度：O(1)，仅使用固定大小的计数数组。
# ============================================================================

class ParkingSystem:
    def __init__(self, big: int, medium: int, small: int):
        # 按车型编号 1、2、3 存储三种车位的剩余数量
        self.cnt = [0, big, medium, small]

    def addCar(self, carType: int) -> bool:
        # 无空位返回 False，否则扣减余量并返回 True
        if self.cnt[carType] == 0:
            return False
        self.cnt[carType] -= 1
        return True


# Your ParkingSystem object will be instantiated and called as such:
# obj = ParkingSystem(big, medium, small)
# param_1 = obj.addCar(carType)
