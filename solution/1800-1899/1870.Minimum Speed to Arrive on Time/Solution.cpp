// clang-format off
// ============================================================================
// 1870. 准时到达的列车最小时速 - 方法一：二分查找答案
//
// 【算法思路】
// 1. 前 n - 1 趟列车每趟至少耗费 1 小时（向上取整），最后一趟耗时 > 0，故若 n > ceil(hour) 必然无法准时到达，直接返回 -1。
// 2. 时速 v 越大总用时越短，满足单调性；在区间 [1, 10^7 + 1] 上二分查找最小可行时速。
// 3. 判定函数 check(v)：前 n - 1 趟累加 ceil(dist[i] / v)，最后一趟累加 dist[n-1] / v，判断总用时 <= hour。
//
// 【图示推演】
// 以 dist = [1, 3, 2], hour = 2.7 为例：
//   n=3 <= ceil(2.7)=3，可能到达
//   check(2): ceil(0.5) + ceil(1.5) + 1.0 = 1 + 2 + 1 = 4.0 > 2.7 (不可行)
//   check(3): ceil(0.33) + ceil(1.0) + 0.67 = 1 + 1 + 0.67 = 2.67 <= 2.7 (可行)
//   二分收敛到最小可行时速 3
//
// 【复杂度分析】
// - 时间复杂度：O(n log M)，其中 n 为列车趟数，M = 10^7 为时速上界。
// - 空间复杂度：O(1)，仅使用常数级额外变量。
// ============================================================================
// clang-format on

class Solution {
public:
    int minSpeedOnTime(vector<int>& dist, double hour) {
        // 列车数超过 ceil(hour) 时绝不可能准时到达
        if (dist.size() > ceil(hour)) {
            return -1;
        }
        const int m = 1e7;
        int l = 1, r = m + 1;
        int n = dist.size();
        auto check = [&](int v) {
            double s = 0;
            for (int i = 0; i < n; ++i) {
                double t = dist[i] * 1.0 / v;
                // 除最后一趟外，每趟耗时需向上取整至整点发车
                s += i == n - 1 ? t : ceil(t);
            }
            return s <= hour;
        };
        while (l < r) {
            // 在 [1, 10^7 + 1] 上二分查找最小可行时速
            int mid = (l + r) >> 1;
            if (check(mid)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l > m ? -1 : l;
    }
};
