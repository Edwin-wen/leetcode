// ============================================================================
// 2636. Promise 对象池 - 方法一：并发槽位链式调度
// 【算法思路】
// 将每个异步函数包装成一个自衔接任务：先 await 当前任务完成，随后从等待队列 waiting 队首取出下一个任务继续 await 执行。
// 初始时将前 n 个包装任务放入 running 并通过 Promise.all 并发启动，其余放入 waiting；每个并发槽位在完成一个任务后自动接管下一个等待任务，直到全部任务执行完毕。
// 【图示推演】
// 设 3 个任务耗时 [300ms, 400ms, 200ms]，并发上限 n = 2：
//   t=0ms  : running 启动 T0(300ms)、T1(400ms)，waiting = [T2(200ms)]
//   t=300ms: T0 完成 → 从 waiting 取出 T2 启动（预计 500ms 完成）
//   t=400ms: T1 完成 → waiting 为空，槽位结束
//   t=500ms: T2 完成 → Promise.all 全部 resolve，对象池结束
// 【复杂度分析】
// 时间复杂度：O(m)，m 为任务总数，每个任务被包装、调度并执行一次。
// 空间复杂度：O(m)，用于存储包装任务列表与等待队列。
// ============================================================================

type F = () => Promise<any>;

function promisePool(functions: F[], n: number): Promise<any> {
    // 将每个异步任务包装为「执行自身 + 从等待队列拉取下一个任务」的链式任务
    const wrappers = functions.map(fn => async () => {
        await fn();
        // 当前任务完成后从等待队列队首取出下一个待执行任务并继续等待
        const nxt = waiting.shift();
        nxt && (await nxt());
    });

    // 切分出首批并发执行的 n 个任务与剩余等待队列，并用 Promise.all 等待全部槽位完成
    const running = wrappers.slice(0, n);
    const waiting = wrappers.slice(n);
    return Promise.all(running.map(fn => fn()));
}
