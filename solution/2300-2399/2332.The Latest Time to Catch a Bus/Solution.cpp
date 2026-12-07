// clang-format off
// ============================================================================
// 2332. 坐上公交的最晚时间 - 方法一：排序 + 双指针模拟
// 【题目描述】
// 给你一个下标从 0 开始长度为 n 的整数数组 buses ，其中 buses[i] 表示第 i 辆公交车的出发时间。同时给你一个下标从 0 开始长度为 m 的整数数组 passengers ，其中 passengers[j] 表示第 j 位乘客的到达时间。所有公交车出发的时间互不相同，所有乘客到达的时间也互不相同。
//
// 给你一个整数 capacity ，表示每辆公交车 最多 能容纳的乘客数目。
//
// 每位乘客都会排队搭乘下一辆有座位的公交车。如果你在 y 时刻到达，公交在 x 时刻出发，满足 y <= x 且公交没有满，那么你可以搭乘这一辆公交。最早 到达的乘客优先上车。
//
// 返回你可以搭乘公交车的最晚到达公交站时间。你 不能 跟别的乘客同时刻到达。
//
// 注意：数组 buses 和 passengers 不一定是有序的。
//
// 示例 1：
//
// 输入：buses = [10,20], passengers = [2,17,18,19], capacity = 2
// 输出：16
// 解释：
// 第 1 辆公交车载着第 1 位乘客。
// 第 2 辆公交车载着你和第 2 位乘客。
// 注意你不能跟其他乘客同一时间到达，所以你必须在第二位乘客之前到达。
//
// 示例 2：
//
// 输入：buses = [20,30,10], passengers = [19,13,26,4,25,11,21], capacity = 2
// 输出：20
// 解释：
// 第 1 辆公交车载着第 4 位乘客。
// 第 2 辆公交车载着第 6 位和第 2 位乘客。
// 第 3 辆公交车载着第 1 位乘客和你。
//
// 提示：
//
// - n == buses.length
//
// - m == passengers.length
//
// - 1 <= n, m, capacity <= 10^5
//
// - 2 <= buses[i], passengers[i] <= 10^9
//
// - buses 中的元素 互不相同 。
//
// - passengers 中的元素 互不相同 。
//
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
public:
    int latestTimeCatchTheBus(vector<int>& buses, vector<int>& passengers, int capacity) {
        sort(buses.begin(), buses.end());
        sort(passengers.begin(), passengers.end());
        int j = 0, c = 0;
        for (int t : buses) {
            c = capacity;
            // 模拟当前班次在容量内尽量装载已到达的乘客
            while (c && j < passengers.size() && passengers[j] <= t) --c, ++j;
        }
        --j;
        // 末班有空位则从末班发车时刻起找，否则从最后上车乘客时刻起找
        int ans = c ? buses[buses.size() - 1] : passengers[j];
        // 向前避开与已有乘客冲突的到达时刻
        while (~j && ans == passengers[j]) --j, --ans;
        return ans;
    }
};