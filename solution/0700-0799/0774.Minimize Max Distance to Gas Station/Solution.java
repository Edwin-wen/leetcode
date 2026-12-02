// clang-format off
// ============================================================================
// 774. 最小化去加油站的最大距离 - 方法一：二分查找（浮点数二分）
//
// 【算法思路】
// 题目要求最小化相邻加油站之间的最大距离。对于任意候选最大距离 x，间距越大所需增设的新加油站越少，具有单调性，因此可对 x 在 [0, 1e8] 上进行浮点数二分查找。
// 判定函数 check(x)：对于每段相邻已有加油站间距 d = stations[i+1] - stations[i]，为使该段内所有相邻间距都不超过 x，至少需要增设 floor(d / x) 个加油站；将所有分段所需数量累加，判断是否 <= k。
// 持续二分直到区间长度 right - left <= 1e-6（满足题目精度要求），最终返回 left。
//
// 【图示推演】
// 示例：stations = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10], k = 9
// 共 9 段间距，每段长 d = 1
// 取 x = 0.50: 每段需 int(1 / 0.50) = 2? 注：若 x=0.5 略大如 0.500001 则 int(1/x)=1，总需 9 <= 9 成立
// 取 x = 0.49: 每段需 int(1 / 0.49) = 2，总需 18 > 9 不成立 -> 收缩下界 left = 0.49
// 最终区间收敛到 0.500000 附近，满足 1e-6 精度返回
//
// 【复杂度分析】
// - 时间复杂度：O(n log M)，其中 n 为加油站数量，M = 10^8 / 10^-6 = 10^14（约 47 次二分迭代）。
// - 空间复杂度：O(1)，仅使用常数级额外空间。
// ============================================================================
// clang-format on

class Solution {
    public double minmaxGasDist(int[] stations, int k) {
        double left = 0, right = 1e8;
        // 在 [0, 1e8] 上进行实数二分，收敛条件为区间宽度 <= 1e-6
        while (right - left > 1e-6) {
            double mid = (left + right) / 2.0;
            // 可行则向左半区间寻找更小最大距离，不可行则向右半区间调整
            if (check(mid, stations, k)) {
                right = mid;
            } else {
                left = mid;
            }
        }
        return left;
    }

    // 累加各相邻站点之间至少需插入的站数 (int)((d) / x)
    private boolean check(double x, int[] stations, int k) {
        int s = 0;
        for (int i = 0; i < stations.length - 1; ++i) {
            s += (int) ((stations[i + 1] - stations[i]) / x);
        }
        return s <= k;
    }
}