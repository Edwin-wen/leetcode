// ============================================================================
// 2650. 设计可取消函数 - 方法一：Promise.race 竞速取消
// 【算法思路】
// 构造一个专用于取消信号的 cancelPromise，将其 reject 回调封装为 cancel = () => reject('Cancelled')，并附加空 catch 避免未处理的拒绝告警。
// 在异步立即执行函数中驱动生成器：每步用 Promise.race([next.value, cancelPromise]) 让当前 yield 的 Promise 与取消信号竞速。
// 若正常兑现则将值传回 generator.next(val)；若被拒绝或被取消则通过 generator.throw(e) 将错误抛回生成器内部处理，直至 next.done 返回最终值。
// 【图示推演】
// tasks() yield P1(2+2), yield P2(100ms), cancel 在 50ms 触发：
//   step 1: race([P1, cancelPromise]) -> P1 先完成(4) -> generator.next(4)
//   step 2: race([P2(100ms), cancelPromise]) -> 50ms 时 cancel 触发 reject('Cancelled')
//   catch 捕获 'Cancelled' -> generator.throw('Cancelled') -> 外层 promise 以 'Cancelled' 拒绝
// 【复杂度分析】
// 时间复杂度：O(k)，其中 k 为生成器 yield 的步骤数。
// 空间复杂度：O(1)（不计生成器自身状态）。
// ============================================================================

function cancellable<T>(generator: Generator<Promise<any>, T, unknown>): [() => void, Promise<T>] {
    let cancel: () => void = () => {};
    // 创建取消信号 Promise，调用 cancel 时以 「Cancelled」 拒绝
    const cancelPromise = new Promise((resolve, reject) => {
        cancel = () => reject('Cancelled');
    });
    cancelPromise.catch(() => {});

    const promise = (async () => {
        let next = generator.next();
        while (!next.done) {
            try {
                // 让当前 yield 的 Promise 与取消信号竞速，并将结果传回生成器
                next = generator.next(await Promise.race([next.value, cancelPromise]));
            } catch (e) {
                // Promise 拒绝或任务被取消时，将错误抛回生成器内部处理
                next = generator.throw(e);
            }
        }
        return next.value;
    })();

    return [cancel, promise];
}

/**
 * function* tasks() {
 *   const val = yield new Promise(resolve => resolve(2 + 2));
 *   yield new Promise(resolve => setTimeout(resolve, 100));
 *   return val + 1;
 * }
 * const [cancel, promise] = cancellable(tasks());
 * setTimeout(cancel, 50);
 * promise.catch(console.log); // logs "Cancelled" at t=50ms
 */
