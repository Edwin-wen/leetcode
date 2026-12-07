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

impl Solution {
    pub fn min_number_of_seconds(mountain_height: i32, worker_times: Vec<i32>) -> i64 {
        let mut l: i64 = 1;
        let mut r: i64 = 10_i64.pow(16);

        let check = |t: i64| -> bool {
            let mut h: i64 = 0;
            for &wt in &worker_times {
                let wt = wt as f64;
                let t_f = t as f64;
                // 解二次不等式得到当前工人在 t 秒内最多能降低的高度
                let val = ((t_f * 2.0 / wt + 0.25).sqrt() - 0.5).floor() as i64;
                h += val;
                // 累计高度已满足目标时提前返回 true
                if h >= mountain_height as i64 {
                    return true;
                }
            }
            h >= mountain_height as i64
        };

        while l < r {
            // 二分时间中点，收敛到最小可行秒数
            let mid = (l + r) >> 1;
            if check(mid) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }

        l
    }
}
