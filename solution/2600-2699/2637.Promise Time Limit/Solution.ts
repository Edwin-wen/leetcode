// ============================================================================
// 2637. 有时间限制的 Promise 对象 - 方法一：Promise.race 竞态超时
// 【算法思路】
// 将原异步函数调用 fn(...args) 与一个延迟 t 毫秒后自动 reject(「Time Limit Exceeded」) 的定时器 Promise 放入 Promise.race 中竞争。
// 若原函数在 t 毫秒内完成（无论 resolve 还是 reject），Promise.race 立刻采纳其结果；若超过 t 毫秒仍未完成，则超时 Promise 率先 reject。
// 【图示推演】
// 设 t = 50ms，原函数耗时 100ms：
//   t=0ms : Promise.race 同时启动 P_fn（100ms 后 resolve）与 P_timer（50ms 后 reject）
//   t=50ms: P_timer 率先触发 reject(「Time Limit Exceeded」)
//   结果  : Promise.race 立即以超时原因拒绝
// 【复杂度分析】
// 时间复杂度：O(1)，包装与启动竞态本身为常数时间。
// 空间复杂度：O(1)，仅创建一个超时 Promise 与定时器。
// ============================================================================

type Fn = (...params: any[]) => Promise<any>;

function timeLimit(fn: Fn, t: number): Fn {
    return async function (...args) {
        // 使用 Promise.race 让原异步函数与超时拒绝 Promise 竞争
        return Promise.race([
            fn(...args),
            // 构造定时 t 毫秒后以固定文案拒绝的超时 Promise
            new Promise((_, reject) => setTimeout(() => reject('Time Limit Exceeded'), t)),
        ]);
    };
}

/**
 * const limited = timeLimit((t) => new Promise(res => setTimeout(res, t)), 100);
 * limited(150).catch(console.log) // "Time Limit Exceeded" at t=100ms
 */
