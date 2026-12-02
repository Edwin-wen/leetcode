// ============================================================================
// 933. 最近的请求次数 - 方法一：队列
//
// 【算法思路】
// 题目保证每次调用 ping(t) 传入的时间戳 t 严格递增，因此早于 t - 3000 的请求在未来的查询中也一定过期。
// 维护一个先进先出队列 q 存储当前仍处于有效时间窗口内的请求时间戳。
// 每次调用 ping(t) 时，将新时间戳 t 入队，并不断弹出队头所有严格小于 t - 3000 的过期元素；操作结束后队列的当前长度即为 [t - 3000, t] 内的请求数。
//
// 【图示推演】
// 依次执行 ping(1), ping(100), ping(3001), ping(3002)：
//   ping(1)    : 窗口 [-2999, 1],    入队 1    ──> q = [1],           返回 1
//   ping(100)  : 窗口 [-2900, 100],  入队 100  ──> q = [1, 100],      返回 2
//   ping(3001) : 窗口 [1, 3001],     入队 3001 ──> q = [1, 100, 3001],返回 3
//   ping(3002) : 窗口 [2, 3002],     入队 3002, 队头 1 < 2 出队 ──> q = [100, 3001, 3002], 返回 3
//
// 【复杂度分析】
// 时间复杂度：均摊 O(1)，每个时间戳最多入队和出队各一次；空间复杂度：O(W)，W 为最多同时在 3000 毫秒窗口内的请求个数。
// ============================================================================

use std::collections::VecDeque;
struct RecentCounter {
    queue: VecDeque<i32>,
}

/**
 * `&self` means the method takes an immutable reference.
 * If you need a mutable reference, change it to `&mut self` instead.
 */
impl RecentCounter {
    fn new() -> Self {
        Self {
            queue: VecDeque::new(),
        }
    }

    fn ping(&mut self, t: i32) -> i32 {
        // 将新时间戳 t 推入双端队列尾部
        self.queue.push_back(t);
        // 检查队头元素，若严格早于 t - 3000 则弹出
        while let Some(&v) = self.queue.front() {
            if v >= t - 3000 {
                break;
            }
            self.queue.pop_front();
        }
        // 返回队列中保留的请求数量
        self.queue.len() as i32
    }
}
