// ============================================================================
// 3851. 不违反限制的最大请求数 - 方法一：滑动窗口 + 双端队列
// 【题目描述】
// 给定一个二维整数数组 requests，其中 requests[i] = [user_i, time_i] 表示 user_i 在 time_i 进行了一次请求。
//
// 同时给定两个整数 k 和 window。
//
// 如果存在一个整数 t，使得某个用户在闭区间 [t, t + window] 内的请求次数严格大于 k，则用户违反了限制。
//
// 可以丢弃任意数量的请求。
//
// 返回一个整数，表示没有用户违反限制的可 保留 的 最大 请求数。
//
// 示例 1：
//
// 输入：requests = [[1,1],[2,1],[1,7],[2,8]], k = 1, window = 4
//
// 输出：4
//
// 解释：
//
// - 对于用户 1，请求时间是 [1, 7]。它们的差是 6，这大于 window = 4。
//
// - 对于用户 2，请求时间是 [1, 8]。它们的差是 7，这同样大于 window = 4。
//
// - 任何 window 长度的闭区间内，用户发出的请求数不超过 k = 1，因此所有 4 个请求都可以保留。
//
// 示例 2：
//
// 输入：requests = [[1,2],[1,5],[1,2],[1,6]], k = 2, window = 5
//
// 输出：2
//
// 解释：
//
// - 对于用户 1，请求时间是 [2, 2, 5, 6]。长度为 window = 5 的闭区间 [2, 7] 包含所有 4 个请求。
//
// - 由于 4 严格大于 k = 2，必须至少移除 2 个请求。
//
// - 在移除任意 2 个请求后，长度为 window 的每个闭区间包含最多 k = 2 个请求。
//
// - 因此，最多可以保留的请求数是 2。
//
// 示例 3：
//
// 输入：requests = [[1,1],[2,5],[1,2],[3,9]], k = 1, window = 1
//
// 输出：3
//
// 解释：
//
// - 对于用户 1，请求时间是 [1, 2]。差值为 1，这等于 window = 1。
//
// - 闭区间 [1, 2] 同时包含这两个请求，所以计数为 2，超过了 k = 1。必须移除一个请求。
//
// - 用户 2 和用户 3 各自只有一条请求，且均未超出限制。因此，最多可以保留的请求数是 3。
//
// 提示：
//
// - 1 <= requests.length <= 10^5
//
// - requests[i] = [user_i, time_i]
//
// - 1 <= k <= requests.length
//
// - 1 <= user_i, time_i, window <= 10^5
//
// 【算法思路】
// 不同用户的请求互不影响，先按用户分组并对每个用户的请求时间升序排序。
// 对同一用户用队列维护当前窗口 [t - window, t] 内已保留的请求：先弹出过期队首，若队列长度小于 k 则保留当前请求，否则贪心丢弃当前最晚请求（ans 减一）以给后续留出更多空间。
// 【图示推演】
// 以用户 1 的时间 [2, 2, 5, 6]，k = 2, window = 5 为例：
//   t=2: kept=[] -> len<2 保留 -> kept=[2]
//   t=2: kept=[2] -> len<2 保留 -> kept=[2,2]
//   t=5: 5-2<=5 无过期，len==2 满 -> 丢弃 5 (ans--)
//   t=6: 6-2<=5 无过期，len==2 满 -> 丢弃 6 (ans--) ==> 最终保留 2 个
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序占主导；空间复杂度：O(n)，其中 n 为请求总数。
// ============================================================================

use std::collections::{HashMap, VecDeque};

impl Solution {
    pub fn max_requests(requests: Vec<Vec<i32>>, k: i32, window: i32) -> i32 {
        // 按用户 ID 分组汇总请求时间
        let mut g: HashMap<i32, Vec<i32>> = HashMap::new();
        for r in &requests {
            let u: i32 = r[0];
            let t: i32 = r[1];
            g.entry(u).or_insert_with(Vec::new).push(t);
        }

        let mut ans: i32 = requests.len() as i32;
        let mut kept: VecDeque<i32> = VecDeque::new();

        for ts in g.values_mut() {
            // 对当前用户的请求时间升序排序
            ts.sort();
            kept.clear();

            for &t in ts.iter() {
                while let Some(&front) = kept.front() {
                    // 弹出与当前时间差超过 window 的队首元素
                    if t - front > window {
                        kept.pop_front();
                    } else {
                        break;
                    }
                }

                // 窗口内保留数小于 k，加入队尾
                if kept.len() < k as usize {
                    kept.push_back(t);
                } else {
                    // 窗口已满，丢弃当前请求
                    ans -= 1;
                }
            }
        }

        ans
    }
}
