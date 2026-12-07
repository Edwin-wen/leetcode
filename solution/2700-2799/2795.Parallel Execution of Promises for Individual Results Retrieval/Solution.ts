// ============================================================================
// 2795. 并行执行 Promise 以获取独有的结果 - 方法一：并行调度 + 计数汇总
//
// 【题目描述】
// 给定一个数组 functions，返回一个 promise 对象 promise。functions 是一个返回多个 promise 对象 fnPromise 的函数数组。每个 fnPromise 可以被解析（resolved）或拒绝（rejected）。
//
// 如果 fnPromise 被解析：
//
// obj = { status: "fulfilled", value: resolved value}
//
// 如果 fnPromise 被拒绝：
//
// obj = { status: "rejected", reason: 拒绝的原因（捕获的错误消息）}
//
// 该 promise 应该返回一个包含这些对象 obj 的数组。数组中的每个 obj 应该对应原始函数数组中的多个 promise 对象，并保持相同的顺序。
//
// 请在不使用内置方法 Promise.allSettled() 的情况下实现它。
//
// 示例 1：
//
// 输入：functions = [
// () => new Promise(resolve => setTimeout(() => resolve(15), 100))
// ]
// 输出：{"t":100,"values":[{"status":"fulfilled","value":15}]}
// 解释：
// const time = performance.now()
// const promise = promiseAllSettled(functions);
//
// promise.then(res => {
// const out = {t: Math.floor(performance.now() - time), values: res}
// console.log(out) // {"t":100,"values":[{"status":"fulfilled","value":15}]}
// })
//
// 返回的 promise 在 100 毫秒内解析。由于函数数组中的 promise 被解析，返回的 promise 的解析值设置为[{"status":"fulfilled","value":15}]。
//
// 示例 2：
//
// 输入：functions = [
// () => new Promise(resolve => setTimeout(() => resolve(20), 100)),
// () => new Promise(resolve => setTimeout(() => resolve(15), 100))
// ]
// 输出：
// {
// "t":100,
// "values": [
// {"status":"fulfilled","value":20},
// {"status":"fulfilled","value":15}
// ]
// }
// 解释：返回的 promise 在 100 毫秒内解析，因为解析时间取决于需要最长时间来解析的 promise。由于函数数组中的 promises 被解析，返回的 promise 的解析值设置为[{"status":"fulfilled","value":20},{"status":"fulfilled","value":15}]。
//
// 示例 3：
//
// 输入：functions = [
// () => new Promise(resolve => setTimeout(() => resolve(30), 200)),
// () => new Promise((resolve, reject) => setTimeout(() => reject("Error"), 100))
// ]
// 输出：
// {
// "t":200,
// "values": [
// {"status":"fulfilled","value":30},
// {"status":"rejected","reason":"Error"}
// ]
// }
// 解释：返回的 promise 在 200 毫秒内解析，因为解析时间取决于需要最长时间来解析的 promise。由于函数数组中的一个 promise 被解析，另一个被拒绝，返回的 promise 的解析值设置为[{"status":"fulfilled","value":30},{"status":"rejected","reason":"Error"}]。数组中的每个对象对应原始函数数组中的 promise，并保持相同的顺序。
//
// 提示：
//
// - 1 <= functions.length <= 10
//
// 【算法思路】
// 创建一个新的 Promise，遍历 functions 数组并行调用所有返回 Promise 的函数。
// 对每个 Promise 分别挂载 then 与 catch，将其成功值封装为 { status: 'fulfilled', value }，失败原因封装为 { status: 'rejected', reason }。
// 在后续 then 中按原下标 i 写入结果数组 res[i]，并递增已完成计数器 count；当 count 等于 functions.length 时 resolve(res)。
//
// 【图示推演】
// functions = [fn0(resolve 15, 100ms), fn1(reject 'err', 50ms)]
// t=0ms  : 并行启动 fn0() 与 fn1()
// t=50ms : fn1 拒绝 -> res[1] = {status: 'rejected', reason: 'err'}, count = 1
// t=100ms: fn0 兑现 -> res[0] = {status: 'fulfilled', value: 15}, count = 2 == 2
// 全部完成 -> resolve(res)，保持与原数组一致的顺序
//
// 【复杂度分析】
// 时间复杂度 O(n)（调度开销，实际耗时取决于最慢的 Promise），空间复杂度 O(n)，其中 n 为函数个数。
// ============================================================================

type FulfilledObj = {
    status: 'fulfilled';
    value: string;
};
type RejectedObj = {
    status: 'rejected';
    reason: string;
};
type Obj = FulfilledObj | RejectedObj;

function promiseAllSettled(functions: Function[]): Promise<Obj[]> {
    return new Promise(resolve => {
        const res: Obj[] = [];
        let count = 0;
        for (let i in functions) {
            // 捕获兑现值并封装为 fulfilled 状态对象
            functions[i]()
                // 捕获拒绝原因并封装为 rejected 状态对象
                .then(value => ({ status: 'fulfilled', value }))
                .catch(reason => ({ status: 'rejected', reason }))
                // 按原下标写入结果数组，保证输出顺序与输入一致
                .then(obj => {
                    // 所有 Promise 均已结算后兑现结果数组
                    res[i] = obj;
                    if (++count === functions.length) {
                        resolve(res);
                    }
                });
        }
    });
}

/**
 * const functions = [
 *    () => new Promise(resolve => setTimeout(() => resolve(15), 100))
 * ]
 * const time = performance.now()
 *
 * const promise = promiseAllSettled(functions);
 *
 * promise.then(res => {
 *     const out = {t: Math.floor(performance.now() - time), values: res}
 *     console.log(out) // {"t":100,"values":[{"status":"fulfilled","value":15}]}
 * })
 */
