// clang-format off
// ============================================================================
// 1094. 拼车 - 方法一：差分数组
//
// 【算法思路】
// 每段行程 [numPassengers, from, to] 相当于在区间 [from, to) 上将车内人数整体增加 numPassengers（to 站点先下车后上车，故不包含 to）。
// 利用差分数组记录各站点人数的净变化量：起点 d[from] += x，终点 d[to] -= x，最后对差分数组求前缀和并检查全程是否都不超过 capacity。
//
// 【图示推演】
// trips = [[2, 1, 5], [3, 3, 7]], capacity = 4
// 差分标记：d[1] += 2, d[5] -= 2, d[3] += 3, d[7] -= 3
// 站点 0..7 的差分 d：[0, +2, 0, +3, 0, -2, 0, -3]
// 前缀和（车上人数）：[0,  2, 2,  5, 5,  3, 3,  0]
// 在站点 3 处人数 5 > capacity(4)，返回 false
//
// 【复杂度分析】
// 时间复杂度 O(n + M)，空间复杂度 O(M)，其中 n 为行程数，M 为最大下车站点坐标（不超过 1000）。
// ============================================================================
// clang-format on

class Solution {
public:
    bool carPooling(vector<vector<int>>& trips, int capacity) {
        // 题目坐标范围不超过 1000，开固定长度 1001 的差分数组
        int d[1001]{};
        for (auto& trip : trips) {
            int x = trip[0], f = trip[1], t = trip[2];
            // 上车点增加乘客数，下车点（先下后上）减去乘客数
            d[f] += x;
            d[t] -= x;
        }
        int s = 0;
        // 从西向东累求前缀和还原各点实时载客量，超载即返回 false
        for (int x : d) {
            s += x;
            if (s > capacity) {
                return false;
            }
        }
        return true;
    }
};