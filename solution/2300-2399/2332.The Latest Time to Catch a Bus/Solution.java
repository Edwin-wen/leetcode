// clang-format off
// ============================================================================
// 2332. 坐上公交的最晚时间 - 方法一：排序 + 双指针模拟
// 【算法思路】
// 将 buses 与 passengers 均升序排序，用双指针模拟每班车按「先到先上」原则装载乘客的过程，记录最后一班车的剩余空位数 c 及最后一位上车乘客的下标 j。
// 若末班车还有空位（c > 0），最晚可尝试在末班发车时刻 buses[-1] 到达；否则必须挤掉最后一名上车者，从 passengers[j] 开始尝试。
// 由于不能与其他乘客同时刻到达，从候选时刻 ans 向前逐一避开已有的 passengers[j]，找到的第一个空闲时刻即为答案。
// 【图示推演】
// buses = [10, 20], passengers = [2, 17, 18, 19], capacity = 2
// 车1(10): 乘客2上车, 剩余 c=1
// 车2(20): 乘客17, 18上车, 满员 c=0, 最后上车者 j=2 (时刻18)
// 无空位 -> ans 初值 = 18; 18撞车->17撞车->16无人 => 返回 16
// 【复杂度分析】
// 时间复杂度：O(n log n + m log m)，排序占主导，双指针模拟与回退均为线性。
// 空间复杂度：O(log n + log m)，排序所需的栈空间。
// ============================================================================
// clang-format on

class Solution {
    public int latestTimeCatchTheBus(int[] buses, int[] passengers, int capacity) {
        Arrays.sort(buses);
        Arrays.sort(passengers);
        int j = 0, c = 0;
        for (int t : buses) {
            c = capacity;
            // 依次让到达时间不超过发车时间且车未满的乘客上车
            while (c > 0 && j < passengers.length && passengers[j] <= t) {
                --c;
                ++j;
            }
        }
        --j;
        // 根据末班车是否仍有空位确定初始候选到达时刻
        int ans = c > 0 ? buses[buses.length - 1] : passengers[j];
        // 向前跳过与已有乘客重合的时刻
        while (j >= 0 && ans == passengers[j]) {
            --ans;
            --j;
        }
        return ans;
    }
}