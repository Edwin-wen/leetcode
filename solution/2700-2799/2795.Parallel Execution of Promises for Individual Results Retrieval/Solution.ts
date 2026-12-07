// ============================================================================
// 2795. 并行执行 Promise 以获取独有的结果 - 方法一：并行调度 + 计数汇总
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
