// ============================================================================
// 3851. 不违反限制的最大请求数 - 方法一：滑动窗口 + 双端队列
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
