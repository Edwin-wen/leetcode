// clang-format off
// ============================================================================
// 3296. 移山所需的最少秒数 - 方法一：二分查找
// 【题目描述】
// 给你一个整数 mountainHeight 表示山的高度。
//
// 同时给你一个整数数组 workerTimes，表示工人们的工作时间（单位：秒）。
//
// 工人们需要 同时 进行工作以 降低 山的高度。对于工人 i :
//
// - 山的高度降低 1，需要 workerTimes[i] 秒。
//
// - 山的高度降低 2，需要 workerTimes[i] * 2 秒。
//
// - ...
//
// - 山的高度降低 x，需要 workerTimes[i] * x 秒。
//
// 工人 i 所花费的总时间是所有 x 单位所需时间的总和。由于所有工人同时操作，所需的总时间是任何工人花费的 最大 时间。
//
// 返回一个整数，表示工人们使山的高度降低到 0 所需的 最少 秒数。
//
// 示例 1：
//
// 输入： mountainHeight = 4, workerTimes = [2,1,1]
//
// 输出： 3
//
// 解释：
//
// 将山的高度降低到 0 的一种方式是：
//
// - 工人 0 将高度降低 1，花费 workerTimes[0] = 2 秒。
//
// - 工人 1 将高度降低 2，花费 workerTimes[1] + workerTimes[1] * 2 = 3 秒。
//
// - 工人 2 将高度降低 1，花费 workerTimes[2] = 1 秒。
//
// 因为工人同时工作，所需的最少时间为 max(2, 3, 1) = 3 秒。
//
// 示例 2：
//
// 输入： mountainHeight = 10, workerTimes = [3,2,2,4]
//
// 输出： 12
//
// 解释：
//
// - 工人 0 将高度降低 2，花费 workerTimes[0] + workerTimes[0] * 2 = 9 秒。
//
// - 工人 1 将高度降低 3，花费 workerTimes[1] + workerTimes[1] * 2 + workerTimes[1] * 3 = 12 秒。
//
// - 工人 2 将高度降低 3，花费 workerTimes[2] + workerTimes[2] * 2 + workerTimes[2] * 3 = 12 秒。
//
// - 工人 3 将高度降低 2，花费 workerTimes[3] + workerTimes[3] * 2 = 12 秒。
//
// 所需的最少时间为 max(9, 12, 12, 12) = 12 秒。
//
// 示例 3：
//
// 输入： mountainHeight = 5, workerTimes = [1]
//
// 输出： 15
//
// 解释：
//
// 这个示例中只有一个工人，所以答案是 workerTimes[0] + workerTimes[0] * 2 + workerTimes[0] * 3 + workerTimes[0] * 4 + workerTimes[0] * 5 = 15 秒。
//
// 提示：
//
// - 1 <= mountainHeight <= 10^5
//
// - 1 <= workerTimes.length <= 10^4
//
// - 1 <= workerTimes[i] <= 10^6
//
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
