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
// ============================================================================

function assignTasks(servers: number[], tasks: number[]): number[] {
    const idle = new PriorityQueue<[number, number]>((a, b) =>
        a[0] === b[0] ? a[1] - b[1] : a[0] - b[0],
    );
    const busy = new PriorityQueue<[number, number, number]>((a, b) =>
        a[0] === b[0] ? (a[1] === b[1] ? a[2] - b[2] : a[1] - b[1]) : a[0] - b[0],
    );
    for (let i = 0; i < servers.length; ++i) {
        idle.enqueue([servers[i], i]);
    }
    const ans: number[] = [];
    for (let j = 0; j < tasks.length; ++j) {
        const t = tasks[j];
        // 将第 j 秒及之前恢复空闲的服务器移回空闲堆
        while (!busy.isEmpty() && busy.front()![0] <= j) {
            const [_, s, i] = busy.dequeue()!;
            idle.enqueue([s, i]);
        }
        // 有空闲服务器时分配权重最小、下标最小的服务器
        if (!idle.isEmpty()) {
            const [s, i] = idle.dequeue()!;
            busy.enqueue([j + t, s, i]);
            ans.push(i);
        } else {
            // 无空闲服务器时复用最早恢复的服务器并顺延结束时间
            const [w, s, i] = busy.dequeue()!;
            busy.enqueue([w + t, s, i]);
            ans.push(i);
        }
    }
    return ans;
}
