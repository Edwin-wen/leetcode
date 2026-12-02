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
// ============================================================================
// clang-format on

class ParkingSystem {
    private int[] cnt;

    public ParkingSystem(int big, int medium, int small) {
        // 下标 1、2、3 分别存储大、中、小车位数量
        cnt = new int[] {0, big, medium, small};
    }

    public boolean addCar(int carType) {
        // 若无空余车位则返回 false
        if (cnt[carType] == 0) {
            return false;
        }
        // 扣减对应车位数量并返回 true
        --cnt[carType];
        return true;
    }
}

/**
 * Your ParkingSystem object will be instantiated and called as such:
 * ParkingSystem obj = new ParkingSystem(big, medium, small);
 * boolean param_1 = obj.addCar(carType);
 */