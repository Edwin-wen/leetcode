// clang-format off
// ============================================================================
// 1279. 红绿灯路口 - 方法一：互斥锁同步
// 【算法思路】
// 两条道路不能同时亮绿灯，且同一时刻换灯与车辆通过需要互斥，避免竞态条件与死锁。
// 维护当前绿灯所在道路编号 road（初始为 1，即 A 路），并对整个 carArrived 方法加互斥锁串行化访问。
// 当车辆到达时，若 roadId != road，则先调用 turnGreen 切换绿灯并更新 road = roadId，最后调用 crossCar 放行车辆。
// 【图示推演】
// 初始状态：road = 1（A 路绿灯）
//   车辆 1 (roadId=1) 到达 -> 获取锁 -> roadId == road，无需换灯 -> crossCar -> 释放锁
//   车辆 2 (roadId=2) 到达 -> 获取锁 -> roadId != road -> turnGreen()，road=2 -> crossCar -> 释放锁
//   车辆 3 (roadId=2) 到达 -> 获取锁 -> roadId == road，无需换灯 -> crossCar -> 释放锁
// 【复杂度分析】
// 时间复杂度：单次调用 O(1)；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class TrafficLight {
    // 记录当前亮绿灯的道路编号，初始为 1（A 路）
    private int road = 1;

    public TrafficLight() {
    }

    public synchronized void carArrived(int carId, // ID of the car
        int roadId, // ID of the road the car travels on. Can be 1 (road A) or 2 (road B)
        int direction, // Direction of the car
        Runnable turnGreen, // Use turnGreen.run() to turn light to green on current road
        Runnable crossCar // Use crossCar.run() to make car cross the intersection
    ) {
        // 若来车所在道路当前为红灯，则切换绿灯并更新状态
        if (roadId != road) {
            turnGreen.run();
            road = roadId;
        }
        // 在互斥锁保护下放行当前车辆
        crossCar.run();
    }
}