# ============================================================================
# 1279. 红绿灯路口 - 方法一：互斥锁同步
# 【算法思路】
# 两条道路不能同时亮绿灯，且同一时刻换灯与车辆通过需要互斥，避免竞态条件与死锁。
# 维护当前绿灯所在道路编号 road（初始为 1，即 A 路），并对整个 carArrived 方法加互斥锁串行化访问。
# 当车辆到达时，若 roadId != road，则先调用 turnGreen 切换绿灯并更新 road = roadId，最后调用 crossCar 放行车辆。
# 【图示推演】
# 初始状态：road = 1（A 路绿灯）
#   车辆 1 (roadId=1) 到达 -> 获取锁 -> roadId == road，无需换灯 -> crossCar -> 释放锁
#   车辆 2 (roadId=2) 到达 -> 获取锁 -> roadId != road -> turnGreen()，road=2 -> crossCar -> 释放锁
#   车辆 3 (roadId=2) 到达 -> 获取锁 -> roadId == road，无需换灯 -> crossCar -> 释放锁
# 【复杂度分析】
# 时间复杂度：单次调用 O(1)；空间复杂度：O(1)。
# ============================================================================

from threading import Lock


class TrafficLight:
    def __init__(self):
        # 创建互斥锁，保证换灯与过路口的原子性
        self.lock = Lock()
        self.road = 1

    def carArrived(
        self,
        carId: int,  # ID of the car
        # ID of the road the car travels on. Can be 1 (road A) or 2 (road B)
        roadId: int,
        direction: int,  # Direction of the car
        # Use turnGreen() to turn light to green on current road
        turnGreen: 'Callable[[], None]',
        # Use crossCar() to make car cross the intersection
        crossCar: 'Callable[[], None]',
    ) -> None:
        self.lock.acquire()
        # 若当前道路不是绿灯，先更新道路状态并切换绿灯
        if self.road != roadId:
            self.road = roadId
            turnGreen()
        # 放行车辆后释放互斥锁
        crossCar()
        self.lock.release()
