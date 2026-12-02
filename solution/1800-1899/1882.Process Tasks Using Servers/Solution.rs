// ============================================================================
// 1882. 使用服务器处理任务 - 方法一：双优先队列（小根堆）模拟
//
// 【算法思路】
// 维护两个小根堆：空闲堆 idle 按 (权重, 下标) 排序，忙碌堆 busy 按 (恢复空闲时刻, 权重, 下标) 排序。初始时所有服务器均在 idle 中。
// 按时间 j = 0, 1, ..., m-1 依次处理第 j 项任务：先把 busy 中所有恢复时刻 <= j 的服务器弹出并放回 idle。
// 若 idle 非空，取出最优空闲服务器处理任务，其新恢复时刻为 j + tasks[j]；若 idle 为空，则从 busy 取出最早恢复的服务器，紧接着处理该任务，其新恢复时刻为原恢复时刻 + tasks[j]。
//
// 【图示推演】
// 示例: servers = [3, 3, 2], tasks = [1, 2, 3]
// 初始 idle = [(2,2), (3,0), (3,1)], busy = []
// j=0 (t=1): 选 idle 堆顶 (2,2) -> ans[0]=2, busy=[(1,2,2)]
// j=1 (t=2): busy 堆顶 1<=1 归还 idle -> 选 (2,2) -> ans[1]=2, busy=[(3,2,2)]
// j=2 (t=3): busy 堆顶 3>2 无归还 -> 选 idle 堆顶 (3,0) -> ans[2]=0, busy=[(3,2,2),(5,3,0)]
//
// 【复杂度分析】
// - 时间复杂度：O((n + m) log n)，其中 n 为服务器数，m 为任务数。
// - 空间复杂度：O(n)，两个堆中总共始终保存 n 台服务器。
//
// 【语言实现说明】
// Rust 使用 BinaryHeap 配合 Reverse 实现小根堆，空闲时刻采用 i64 防止累加溢出。
// ============================================================================

impl Solution {
    pub fn assign_tasks(servers: Vec<i32>, tasks: Vec<i32>) -> Vec<i32> {
        use std::cmp::Reverse;
        use std::collections::BinaryHeap;

        let mut idle: BinaryHeap<Reverse<(i32, usize)>> = BinaryHeap::new();
        for (i, &x) in servers.iter().enumerate() {
            idle.push(Reverse((x, i)));
        }
        let mut busy: BinaryHeap<Reverse<(i64, i32, usize)>> = BinaryHeap::new();
        let mut ans = vec![0; tasks.len()];
        for (j, &t) in tasks.iter().enumerate() {
            let t = i64::from(t);
            // 将所有恢复时刻 <= j 的忙碌服务器弹出并放回空闲堆
            while let Some(&Reverse((w, s, i))) = busy.peek() {
                if w > j as i64 {
                    break;
                }
                busy.pop();
                idle.push(Reverse((s, i)));
            }
            // 空闲堆非空时分配最优空闲服务器
            if let Some(Reverse((s, i))) = idle.pop() {
                ans[j] = i as i32;
                busy.push(Reverse((j as i64 + t, s, i)));
            } else {
                // 无空闲服务器时取出最早恢复的服务器并累加任务时长
                let Reverse((w, s, i)) = busy.pop().unwrap();
                ans[j] = i as i32;
                busy.push(Reverse((w + t, s, i)));
            }
        }
        ans
    }
}
