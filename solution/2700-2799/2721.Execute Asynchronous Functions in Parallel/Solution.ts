// ============================================================================
// 2721. 并行执行异步函数 - 方法一：手动实现 Promise.all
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
