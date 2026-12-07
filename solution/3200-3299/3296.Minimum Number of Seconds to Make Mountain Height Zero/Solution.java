// clang-format off
// ============================================================================
// 3296. 移山所需的最少秒数 - 方法一：二分查找
// 【算法思路】
// 工人并行工作，在给定时间 t 内，工人 i 降低高度 h 所需时间为 wt * h * (h + 1) / 2 <= t，解一元二次不等式可得该工人最多能降低的高度为 floor(sqrt(2*t/wt + 0.25) - 0.5)。
// 总降低高度随时间 t 单调递增，因此可以对时间 t 在 [1, 10^16] 范围内二分查找，找到使所有工人降低高度之和不少于 mountainHeight 的最小时间 t。
// 【图示推演】
// mountainHeight = 4, workerTimes = [2, 1, 1]
// check(t=2): wt=2 -> h=1, wt=1 -> h=1, wt=1 -> h=1, 总和 3 < 4 (不可行)
// check(t=3): wt=2 -> h=1, wt=1 -> h=2, wt=1 -> h=2, 总和 5 >= 4 (可行)
// 二分收敛得到最小可行秒数 t = 3
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为工人数，M = 10^16 为二分上界。
// 空间复杂度：O(1)，仅使用常数级额外空间。
// ============================================================================
// clang-format on

class Solution {
    private int mountainHeight;
    private int[] workerTimes;

    public long minNumberOfSeconds(int mountainHeight, int[] workerTimes) {
        this.mountainHeight = mountainHeight;
        this.workerTimes = workerTimes;
        // 二分答案区间 [1, 1e16]
        long l = 1, r = (long) 1e16;
        while (l < r) {
            long mid = (l + r) >> 1;
            // 判断 mid 秒内所有工人能否将山高降至 0
            if (check(mid)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

    private boolean check(long t) {
        long h = 0;
        for (int wt : workerTimes) {
            // 根据二次不等式求根公式计算单个工人最多降低的高度
            h += (long) (Math.sqrt(t * 2.0 / wt + 0.25) - 0.5);
        }
        return h >= mountainHeight;
    }
}
