// clang-format off
// ============================================================================
// 1603. 设计停车系统 - 方法一：模拟
//
// 【算法思路】
// 停车场仅有大（1）、中（2）、小（3）三种车位，直接用数组 cnt 记录每种车位的剩余数量即可。
// 初始化时将 cnt 设为 [0, big, medium, small]，使车型编号 carType 可直接作为下标访问（无需额外分支判断）。
// 每次调用 addCar(carType) 时，若 cnt[carType] == 0 说明无空位返回 false；否则将对应余量减 1 并返回 true。
//
// 【图示推演】
// 以 ParkingSystem(1, 1, 0) 为例，cnt = [0, 1, 1, 0]：
//   addCar(1): cnt[1]=1 > 0 -> cnt[1] 变为 0，返回 true
//   addCar(2): cnt[2]=1 > 0 -> cnt[2] 变为 0，返回 true
//   addCar(3): cnt[3]=0 -> 返回 false
//   addCar(1): cnt[1]=0 -> 返回 false。
//
// 【复杂度分析】
// 时间复杂度：O(1)，初始化和每次 addCar 操作均为常数时间。
// 空间复杂度：O(1)，仅使用固定大小的计数数组。
//
// 【语言实现说明】
// C 实现使用长度为 3 的动态数组 count，通过下标 carType - 1 访问对应车位余量。
// ============================================================================
// clang-format on

typedef struct {
    int* count;
} ParkingSystem;

ParkingSystem* parkingSystemCreate(int big, int medium, int small) {
    ParkingSystem* res = malloc(sizeof(ParkingSystem));
    res->count = malloc(sizeof(int) * 3);
    // 将大、中、小车位余量依次存入下标 0、1、2
    res->count[0] = big;
    res->count[1] = medium;
    res->count[2] = small;
    return res;
}

bool parkingSystemAddCar(ParkingSystem* obj, int carType) {
    int i = carType - 1;
    // 对应车型已无空车位，返回 false
    if (!obj->count[i]) {
        return 0;
    }
    // 占用一个对应车位并返回 true
    obj->count[i]--;
    return 1;
}

void parkingSystemFree(ParkingSystem* obj) {
    free(obj);
}

/**
 * Your ParkingSystem struct will be instantiated and called as such:
 * ParkingSystem* obj = parkingSystemCreate(big, medium, small);
 * bool param_1 = parkingSystemAddCar(obj, carType);

 * parkingSystemFree(obj);
*/