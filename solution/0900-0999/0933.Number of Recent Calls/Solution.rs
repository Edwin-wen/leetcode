// ============================================================================
// 933. 最近的请求次数 - 方法一：队列
//
// 【题目描述】
// 写一个 RecentCounter 类来计算特定时间范围内最近的请求。
//
// 请你实现 RecentCounter 类：
//
// - RecentCounter() 初始化计数器，请求数为 0 。
//
// - int ping(int t) 在时间 t 添加一个新请求，其中 t 表示以毫秒为单位的某个时间，然后返回在包含范围 [t - 3000, t] 内发生的请求数量，即新请求加上所有早于或等于 3000 毫秒前的请求。
//
// 保证 每次对 ping 的调用都使用比之前更大的 t 值。
//
// 示例 1：
//
// 输入：
// ["RecentCounter", "ping", "ping", "ping", "ping"]
// [[], [1], [100], [3001], [3002]]
// 输出：
// [null, 1, 2, 3, 3]
//
// 解释：
// RecentCounter recentCounter = new RecentCounter();
// recentCounter.ping(1); // requests = [1]，范围是 [-2999,1]，返回 1
// recentCounter.ping(100); // requests = [1, 100]，范围是 [-2900,100]，返回 2
// recentCounter.ping(3001); // requests = [1, 100, 3001]，范围是 [1,3001]，返回 3
// recentCounter.ping(3002); // requests = [1, 100, 3001, 3002]，范围是 [2,3002]，返回 3
//
// 提示：
//
// - 1 <= t <= 10^9
//
// - 保证每次对 ping 调用所使用的 t 值都 严格递增
//
// - 至多调用 ping 方法 10^4 次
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
