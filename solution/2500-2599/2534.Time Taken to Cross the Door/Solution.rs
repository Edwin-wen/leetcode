// ============================================================================
// 2534. 通过门的时间 - 方法一：双队列 + 模拟
// 【算法思路】
// 使用两个先进先出队列 q[0]（等待进入）和 q[1]（等待离开）分别按编号升序存放当前已到达门前的人，并用 st 记录门上一秒的状态（1 表示闲置或离开，0 表示进入，初始 st = 1）。
// 按秒递增时钟 t，每轮先把所有 arrival[i] <= t 的人按 state[i] 入队：
// 1. 两队均非空：沿用上一秒方向 st，弹出 q[st] 队首并记录其通过时间为 t；
// 2. 仅一队非空：将 st 切换为该非空队列方向，弹出队首并记录时间 t；
// 3. 两队均空：门闲置，重置 st = 1。
// 【图示推演】
// 以 arrival = [0,1,1,2,4], state = [0,1,0,0,1] 为例：
//   t=0: q[0]=[0], q[1]=[]   -> 仅 q[0] 非空 -> 0 进入 (ans[0]=0), st=0
//   t=1: q[0]=[2], q[1]=[1]  -> 均非空，沿用 st=0 -> 2 进入 (ans[2]=1)
//   t=2: q[0]=[3], q[1]=[1]  -> 均非空，沿用 st=0 -> 3 进入 (ans[3]=2)
//   t=3: q[0]=[],  q[1]=[1]  -> 仅 q[1] 非空 -> 1 离开 (ans[1]=3), st=1
//   t=4: q[0]=[],  q[1]=[4]  -> 4 离开 (ans[4]=4) -> 返回 [0,3,1,2,4]。
// 【复杂度分析】
// 时间复杂度：O(n + max(arrival))；空间复杂度：O(n)。
// ============================================================================

use std::collections::VecDeque;

impl Solution {
    pub fn time_taken(arrival: Vec<i32>, state: Vec<i32>) -> Vec<i32> {
        let n = arrival.len();
        let mut q = vec![VecDeque::new(), VecDeque::new()];
        let mut t = 0;
        let mut i = 0;
        let mut st = 1;
        let mut ans = vec![-1; n];

        while i < n || !q[0].is_empty() || !q[1].is_empty() {
            // 将当前时刻 t 及之前到达的人加入对应方向队列
            while i < n && arrival[i] <= t {
                q[state[i] as usize].push_back(i);
                i += 1;
            }

            // 进出队列均有人等待时，沿用上一秒方向 st
            if !q[0].is_empty() && !q[1].is_empty() {
                ans[*q[st].front().unwrap()] = t;
                q[st].pop_front();
            // 仅单一方向有人等待时，切换门方向 st 并放行队首
            } else if !q[0].is_empty() || !q[1].is_empty() {
                st = if q[0].is_empty() { 1 } else { 0 };
                ans[*q[st].front().unwrap()] = t;
                q[st].pop_front();
            } else {
                // 两队均为空时，门闲置并重置默认方向为离开（st = 1）
                st = 1;
            }

            t += 1;
        }

        ans
    }
}
