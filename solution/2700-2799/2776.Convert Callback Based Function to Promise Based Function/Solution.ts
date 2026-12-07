// ============================================================================
// 2776. 转换回调函数为 Promise 函数 - 方法一：Promise 包装
// 【算法思路】
// 1. 返回一个接收可变参数 ...args 的异步函数，内部构造并返回一个新的 Promise。
// 2. 调用原函数 fn，将自定义回调 (data, error) 作为首参传入，其余参数 ...args 原样透传。
// 3. 回调触发时：若存在 error 则调用 reject(error) 拒绝 Promise，否则调用 resolve(data) 兑现结果。
// 【图示推演】
// 例: fn = (cb, a, b) => cb(a + b), args = [2, 3]
// promisify(fn)(2, 3) -> new Promise((resolve, reject) => ...)
// fn 内部调用 cb(5, undefined) -> error 为空 -> resolve(5)
// 【复杂度分析】
// 时间复杂度：O(1)（不含原函数 fn 本身开销）；空间复杂度：O(1)。
// ============================================================================

type CallbackFn = (next: (data: number, error: string) => void, ...args: number[]) => void;
type Promisified = (...args: number[]) => Promise<number>;

function promisify(fn: CallbackFn): Promisified {
    return async function (...args) {
        // 构造 Promise 并将 resolve/reject 封装进原函数的回调参数中
        return new Promise((resolve, reject) => {
            fn(
                (data, error) => {
                    // 若回调携带错误信息则拒绝 Promise
                    if (error) {
                        reject(error);
                    } else {
                        // 否则以回调结果 data 兑现 Promise
                        resolve(data);
                    }
                },
                ...args,
            );
        });
    };
}

/**
 * const asyncFunc = promisify(callback => callback(42));
 * asyncFunc().then(console.log); // 42
 */
