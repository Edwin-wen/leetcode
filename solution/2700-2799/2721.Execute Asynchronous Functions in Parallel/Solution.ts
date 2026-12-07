// ============================================================================
// 2721. 并行执行异步函数 - 方法一：手动实现 Promise.all
//
// 【题目描述】
// 给定一个异步函数数组 functions，返回一个新的 promise 对象 promise。数组中的每个函数都不接受参数并返回一个 promise。所有的 promise 都应该并行执行。
//
// promise resolve 条件：
//
// - 当所有从 functions 返回的 promise 都成功的并行解析时。promise 的解析值应该是一个按照它们在 functions 中的顺序排列的 promise 的解析值数组。promise 应该在数组中的所有异步函数并行执行完成时解析。
//
// promise reject 条件：
//
// - 当任何从 functions 返回的 promise 被拒绝时。promise 也会被拒绝，并返回第一个拒绝的原因。
//
// 请在不使用内置的 Promise.all 函数的情况下解决。
//
// 示例 1：
//
// 输入：functions = [
// () => new Promise(resolve => setTimeout(() => resolve(5), 200))
// ]
// 输出：{"t": 200, "resolved": [5]}
// 解释：
// promiseAll(functions).then(console.log); // [5]
//
// 单个函数在 200 毫秒后以值 5 成功解析。
//
// 示例 2：
//
// 输入：functions = [
// () => new Promise(resolve => setTimeout(() => resolve(1), 200)),
// () => new Promise((resolve, reject) => setTimeout(() => reject("Error"), 100))
// ]
// 输出：{"t": 100, "rejected": "Error"}
// 解释：由于其中一个 promise 被拒绝，返回的 promise 也在同一时间被拒绝并返回相同的错误。
//
// 示例 3：
//
// 输入：functions = [
// () => new Promise(resolve => setTimeout(() => resolve(4), 50)),
// () => new Promise(resolve => setTimeout(() => resolve(10), 150)),
// () => new Promise(resolve => setTimeout(() => resolve(16), 100))
// ]
// 输出：{"t": 150, "resolved": [4, 10, 16]}
// 解释：所有的 promise 都成功执行。当最后一个 promise 被解析时，返回的 promise 也被解析了。
//
// 提示：
//
// - 函数 functions 是一个返回 promise 的函数数组
//
// - 1 <= functions.length <= 10
//
// 【算法思路】
// 返回新的 Promise，在循环中同步触发所有异步工厂函数 f()，使其并行执行。
// 每个 Promise 成功时将其结果写入结果数组的对应下标 ans[i] 以保持原顺序，同时递增计数器 cnt，当 cnt === functions.length 时调用 resolve(ans)；任意一个失败则立即调用 reject(err)。
//
// 【图示推演】
// 以 functions = [f0(200ms->1), f1(100ms->2)] 为例：
//   t=0ms:   同时启动 f0() 与 f1()
//   t=100ms: f1 先完成 -> ans[1]=2, cnt=1
//   t=200ms: f0 后完成 -> ans[0]=1, cnt=2 === 2 -> resolve([1, 2])
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为异步函数个数（发起阶段为线性，总耗时取决于最慢的 Promise）。
// 空间复杂度：O(n)，保存各异步函数解析结果的数组。
// ============================================================================

async function promiseAll<T>(functions: (() => Promise<T>)[]): Promise<T[]> {
    return new Promise<T[]>((resolve, reject) => {
        let cnt = 0;
        const ans = new Array(functions.length);
        for (let i = 0; i < functions.length; ++i) {
            const f = functions[i];
            // 立即调用每个异步工厂函数以实现并行执行
            f()
                .then(res => {
                    // 按原数组下标写入结果，保证返回顺序与输入一致
                    ans[i] = res;
                    cnt++;
                    // 所有异步函数均成功解析后 resolve 整个结果数组
                    if (cnt === functions.length) {
                        resolve(ans);
                    }
                })
                .catch(err => {
                    reject(err);
                });
        }
    });
}

/**
 * const promise = promiseAll([() => new Promise(res => res(42))])
 * promise.then(console.log); // [42]
 */
