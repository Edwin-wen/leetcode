// ============================================================================
// 1353. 最多可以参加的会议数目 - 方法一：哈希表 + 贪心 + 优先队列
// 【算法思路】
// 用哈希表 g 按开始时间分组记录所有会议的结束时间，并统计最小开始日 l 与最大结束日 r。
// 按天 s 从 l 扫描到 r：先将小根堆中已过期（结束时间 < s）的会议弹出，再将第 s 天开始的会议结束时间入堆，最后贪心选择结束最早的会议参加。
// 【图示推演】
// events = [[1,2],[2,3],[3,4],[1,2]] -> g={1:[2,2], 2:[3], 3:[4]}
// s=1: 入堆 [2,2] -> 弹出 2, ans=1, 堆=[2]
// s=2: 入堆 [3]   -> 弹出 2, ans=2, 堆=[3]
// s=3: 入堆 [4]   -> 弹出 3, ans=3, 堆=[4]; s=4 -> 弹出 4, ans=4
// 【复杂度分析】
// 时间复杂度：O((M + n) log n)，空间复杂度：O(n)，其中 M 为最大结束时间，n 为会议数。
// ============================================================================

use std::cmp::Reverse;
use std::collections::{BinaryHeap, HashMap};

impl Solution {
    pub fn max_events(events: Vec<Vec<i32>>) -> i32 {
        let mut g: HashMap<i32, Vec<i32>> = HashMap::new();
        let mut l = i32::MAX;
        let mut r = 0;

        for event in events {
            let s = event[0];
            let e = event[1];
            // 按开始时间将结束时间存入哈希表
            g.entry(s).or_default().push(e);
            l = l.min(s);
            r = r.max(e);
        }

        let mut pq = BinaryHeap::new();
        let mut ans = 0;

        for s in l..=r {
            // 用 Reverse 构造小根堆，弹出已过期的会议
            while let Some(&Reverse(top)) = pq.peek() {
                if top < s {
                    pq.pop();
                } else {
                    break;
                }
            }
            if let Some(ends) = g.get(&s) {
                for &e in ends {
                    pq.push(Reverse(e));
                }
            }
            // 贪心参加结束最早的会议
            if pq.pop().is_some() {
                ans += 1;
            }
        }

        ans
    }
}
