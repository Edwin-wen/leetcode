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
//
// 【语言实现说明】
// TypeScript 实现采用双优先队列方案：释放服务器时将其编号映射为 >= i 且同余的 i + ((server - i % k + k) % k) 入队，使最小堆队首始终对应环形中距离 i % k 最近的空闲服务器。
// ============================================================================

function busiestServers(k: number, arrival: number[], load: number[]): number[] {
    const free = new PriorityQueue<number>((a, b) => a - b);
    for (let i = 0; i < k; ++i) {
        free.enqueue(i);
    }
    const busy = new PriorityQueue<[number, number]>((a, b) => a[0] - b[0]);
    const cnt: number[] = Array(k).fill(0);
    for (let i = 0; i < arrival.length; ++i) {
        const start = arrival[i];
        const end = start + load[i];
        // 释放已完成任务的服务器，并通过同余偏移映射压入空闲小根堆
        while (!busy.isEmpty() && busy.front()![0] <= start) {
            const server = busy.dequeue()![1];
            free.enqueue(i + ((server - (i % k) + k) % k));
        }
        if (free.isEmpty()) {
            continue;
        }
        // 堆顶元素对 k 取模即为环形顺时针最近的空闲服务器
        const server = free.dequeue()! % k;
        ++cnt[server];
        // 将新任务的 [结束时间, 服务器编号] 加入忙碌小根堆
        busy.enqueue([end, server]);
    }
    let mx = 0;
    for (const v of cnt) {
        mx = Math.max(mx, v);
    }
    const ans: number[] = [];
    for (let i = 0; i < k; ++i) {
        if (cnt[i] === mx) {
            ans.push(i);
        }
    }
    return ans;
}
