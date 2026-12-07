// ============================================================================
// 2637. 有时间限制的 Promise 对象 - 方法一：Promise.race 竞态超时
// 【题目描述】
// 请你编写一个函数，它接受一个异步函数 fn 和一个以毫秒为单位的时间 t。它应根据限时函数返回一个有 限时 效果的函数。函数 fn 接受提供给 限时 函数的参数。
//
// 限时 函数应遵循以下规则：
//
// - 如果 fn 在 t 毫秒的时间限制内完成，限时 函数应返回结果。
//
// - 如果 fn 的执行超过时间限制，限时 函数应拒绝并返回字符串 "Time Limit Exceeded" 。
//
// 示例 1：
//
// 输入：
// fn = async (n) => {
// await new Promise(res => setTimeout(res, 100));
// return n * n;
// }
// inputs = [5]
// t = 50
// 输出：{"rejected":"Time Limit Exceeded","time":50}
// 解释：
// const limited = timeLimit(fn, t)
// const start = performance.now()
// let result;
// try {
// const res = await limited(...inputs)
// result = {"resolved": res, "time": Math.floor(performance.now() - start)};
// } catch (err) {
// result = {"rejected": err, "time": Math.floor(performance.now() - start)};
// }
// console.log(result) // 输出结果
//
// 提供的函数设置在 100ms 后执行完成，但是设置的超时时间为 50ms，所以在 t=50ms 时拒绝因为达到了超时时间。
//
// 示例 2：
//
// 输入：
// fn = async (n) => {
// await new Promise(res => setTimeout(res, 100));
// return n * n;
// }
// inputs = [5]
// t = 150
// 输出：{"resolved":25,"time":100}
// 解释：
// 在 t=100ms 时执行 5*5=25 ，没有达到超时时间。
//
// 示例 3：
//
// 输入：
// fn = async (a, b) => {
// await new Promise(res => setTimeout(res, 120));
// return a + b;
// }
// inputs = [5,10]
// t = 150
// 输出：{"resolved":15,"time":120}
// 解释：
// 在 t=120ms 时执行 5+10=15，没有达到超时时间。
//
// 示例 4：
//
// 输入：
// fn = async () => {
// throw "Error";
// }
// inputs = []
// t = 1000
// 输出：{"rejected":"Error","time":0}
// 解释：
// 此函数始终丢出 Error
//
// 提示：
//
// - 0 <= inputs.length <= 10
//
// - 0 <= t <= 1000
//
// - fn 返回一个 Promise 对象
//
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
