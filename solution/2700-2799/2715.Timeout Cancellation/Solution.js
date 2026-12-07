// ============================================================================
// 2715. 执行可取消的延迟函数 - 方法一：定时器与取消句柄
//
// 【算法思路】
// 需要在 t 毫秒后以 args 为参数调用 fn，并返回一个在 t 毫秒前调用可取消执行的取消函数。
// 使用 setTimeout 预约延迟执行并保存返回的定时器句柄 timer；返回闭包函数，内部调用 clearTimeout(timer) 即可在触发前取消定时器（若已触发则 clearTimeout 无副作用）。
//
// 【图示推演】
// 场景一 (t = 20ms, cancelTime = 50ms)：
//   0ms:  setTimeout 预约 fn(...args) 于 20ms 后执行
//   20ms: 定时器到期，执行 fn(...args)
//   50ms: 调用 cancelFn -> clearTimeout(timer)（已执行，无影响）
// 场景二 (t = 100ms, cancelTime = 50ms)：
//   50ms: 调用 cancelFn -> clearTimeout(timer)，fn 被取消不会执行
//
// 【复杂度分析】
// 时间复杂度：O(1)，创建与清除定时器均为常数时间。
// 空间复杂度：O(1)，仅保存一个定时器句柄。
// ============================================================================

/**
 * @param {Function} fn
 * @param {Array} args
 * @param {number} t
 * @return {Function}
 */
var cancellable = function (fn, args, t) {
    // 使用 setTimeout 预约在 t 毫秒后执行 fn(...args)
    const timer = setTimeout(() => fn(...args), t);
    // 返回取消函数闭包
    return () => {
        // 在超时前调用即可清除定时器，取消延迟执行
        clearTimeout(timer);
    };
};

/**
 *  const result = []
 *
 *  const fn = (x) => x * 5
 *  const args = [2], t = 20, cancelT = 50
 *
 *  const start = performance.now()
 *
 *  const log = (...argsArr) => {
 *      const diff = Math.floor(performance.now() - start);
 *      result.push({"time": diff, "returned": fn(...argsArr))
 *  }
 *
 *  const cancel = cancellable(log, args, t);
 *
 *  const maxT = Math.max(t, cancelT)
 *
 *  setTimeout(() => {
 *     cancel()
 *  }, cancelT)
 *
 *  setTimeout(() => {
 *     console.log(result) // [{"time":20,"returned":10}]
 *  }, maxT + 15)
 */
