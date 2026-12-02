// ============================================================================
// 1606. 找到处理最多请求的服务器 - 方法一：有序集合 + 优先队列
//
// 【算法思路】
// 使用有序集合 free 维护当前所有空闲服务器的编号，使用小根堆（优先队列）busy 维护正在处理任务的 (结束时间, 服务器编号)，使用数组 cnt 统计每台服务器处理的请求数。
// 当第 i 个请求在时刻 start = arrival[i] 到达时，先将 busy 中所有结束时间 <= start 的任务弹出，把对应服务器重新放回 free 中。
// 若 free 为空则丢弃该请求；否则在 free 中二分查找 >= (i % k) 的最小编号，若不存在则环绕取 free 中最小编号。分配后更新 cnt、busy 与 free，最终返回 cnt 达到最大值的所有服务器编号。
//
// 【图示推演】
// 以 k = 3, arrival = [1, 2, 3, 4, 5], load = [5, 2, 3, 3, 3] 为例：
//   i=0 (t=1): free={0,1,2} -> 选 0 (end=6), busy=[(6,0)], cnt=[1,0,0]
//   i=1 (t=2): free={1,2}   -> 选 1 (end=4), busy=[(4,1),(6,0)], cnt=[1,1,0]
//   i=2 (t=3): free={2}     -> 选 2 (end=6), busy=[(4,1),(6,0),(6,2)], cnt=[1,1,1]
//   i=3 (t=4): 释放 1 -> free={1} -> 选 1 (end=7), cnt=[1,2,1]
//   i=4 (t=5): free={} 丢弃。最终最大次数为 2，返回 [1]。
//
// 【复杂度分析】
// 时间复杂度：O((n + k) log k)，每个请求至多入堆出堆及在有序集合中增删查各一次。
// 空间复杂度：O(k)，有序集合、优先队列和计数数组大小均不超过 k。
// ============================================================================

use std::cmp::Reverse;
use std::collections::{BTreeSet, BinaryHeap};

impl Solution {
    pub fn busiest_servers(k: i32, arrival: Vec<i32>, load: Vec<i32>) -> Vec<i32> {
        let mut free: BTreeSet<i32> = (0..k).collect();
        let mut busy = BinaryHeap::new();
        let mut cnt = vec![0; k as usize];
        for i in 0..arrival.len() {
            let start = arrival[i];
            let end = start + load[i];
            loop {
                match busy.peek() {
                    // 将结束时间 <= start 的忙碌服务器释放回 BTreeSet
                    Some(&Reverse((t, server))) if t <= start => {
                        busy.pop();
                        free.insert(server);
                    }
                    _ => break,
                }
            }
            if free.is_empty() {
                continue;
            }
            let j = i as i32 % k;
            // 在 BTreeSet 中查找 >= i%k 的最小编号，不存在则环绕取最小元素
            let server = match free.range(j..).next() {
                Some(&server) => server,
                None => *free.iter().next().unwrap(),
            };
            cnt[server as usize] += 1;
            // 将新任务以 Reverse 包装压入 BinaryHeap 模拟小根堆
            busy.push(Reverse((end, server)));
            free.remove(&server);
        }
        let mx = *cnt.iter().max().unwrap();
        (0..k).filter(|&i| cnt[i as usize] == mx).collect()
    }
}
