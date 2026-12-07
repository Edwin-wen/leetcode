# ============================================================================
# 3829. 设计共享出行系统 - 方法一：有序集合 + 哈希表
#
# 【算法思路】
# 为同时支持「按到达顺序匹配最早的司机与乘客」和「按 riderId 快速取消未匹配乘客」，引入全局自增时间戳 t，用两个有序集合 riders、drivers 分别存储 (t, id)，保证最小元素即为最早到达者。
# 另用哈希表 d 记录 riderId -> t 的映射：添加乘客时双写；匹配时弹出两个有序集合的最小元；取消乘客时通过 d 查到对应时间戳 t 并从 riders 中 O(log n) 移除。
#
# 【图示推演】
# 操作序列示意：
#   addRider(3)  -> t=0: riders={(0,3)}, d={3:0}
#   addDriver(2) -> t=1: drivers={(1,2)}
#   addRider(1)  -> t=2: riders={(0,3),(2,1)}, d={3:0,1:2}
#   match()      -> 弹出 drivers 最小元 (1,2) 与 riders 最小元 (0,3) -> 返回 [2, 3]
#
# 【复杂度分析】
# - 时间复杂度：addRider、addDriver、matchDriverWithRider、cancelRider 均为 O(log n)，其中 n 为当前系统中的乘客或司机数。
# - 空间复杂度：O(n)，用于存储有序集合与哈希表。
# ============================================================================

class RideSharingSystem:

    def __init__(self):
        self.t = 0
        self.riders = SortedList()
        self.drivers = SortedList()
        self.d = defaultdict(int)

    def addRider(self, riderId: int) -> None:
        # 记录乘客到达时间戳并加入有序列表 riders
        self.d[riderId] = self.t
        self.riders.add((self.t, riderId))
        self.t += 1

    def addDriver(self, driverId: int) -> None:
        self.drivers.add((self.t, driverId))
        self.t += 1

    def matchDriverWithRider(self) -> list[int]:
        if len(self.riders) < 1 or len(self.drivers) < 1:
            return [-1, -1]
        # 弹出两个有序列表首元素（最早到达的司机与乘客）
        return [self.drivers.pop(0)[1], self.riders.pop(0)[1]]

    def cancelRider(self, riderId: int) -> None:
        # 通过哈希表定位时间戳并安全移除该乘客（若已匹配则忽略）
        self.riders.discard((self.d[riderId], riderId))


# Your RideSharingSystem object will be instantiated and called as such:
# obj = RideSharingSystem()
# obj.addRider(riderId)
# obj.addDriver(driverId)
# param_3 = obj.matchDriverWithRider()
# obj.cancelRider(riderId)
