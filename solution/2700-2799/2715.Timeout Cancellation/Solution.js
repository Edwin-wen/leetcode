// ============================================================================
// 2715. 执行可取消的延迟函数 - 方法一：定时器与取消句柄
//
// 【题目描述】
// 给定一个函数 fn ，一个参数数组 args 和一个以毫秒为单位的超时时间 t ，返回一个取消函数 cancelFn 。
//
// 在 cancelTimeMs 的延迟后，返回的取消函数 cancelFn 将被调用。
//
// setTimeout(cancelFn, cancelTimeMs)
//
// 最初，函数 fn 的执行应该延迟 t 毫秒。
//
// 如果在 t 毫秒的延迟之前调用了函数 cancelFn，它应该取消 fn 的延迟执行。否则，如果在指定的延迟 t 内没有调用 cancelFn，则应执行 fn，并使用提供的 args 作为参数。
//
// 示例 1:
//
// 输入：fn = (x) => x * 5, args = [2], t = 20
// 输出：[{"time": 20, "returned": 10}]
// 解释：
// const cancelTimeMs = 50;
// const cancelFn = cancellable((x) => x * 5, [2], 20);
// setTimeout(cancelFn, cancelTimeMs);
//
// 取消操作被安排在延迟了 cancelTimeMs（50毫秒）后进行，这发生在 fn(2) 在20毫秒时执行之后。
//
// 示例 2：
//
// 输入：fn = (x) => x**2, args = [2], t = 100
// 输出：[]
// 解释：
// const cancelTimeMs = 50;
// const cancelFn = cancellable((x) => x**2, [2], 100);
// setTimeout(cancelFn, cancelTimeMs);
//
// 取消操作被安排在延迟了 cancelTimeMs（50毫秒）后进行，这发生在 fn(2) 在100毫秒时执行之前，导致 fn(2) 从未被调用。
//
// 示例 3：
//
// 输入：fn = (x1, x2) => x1 * x2, args = [2,4], t = 30
// 输出：[{"time": 30, "returned": 8}]
// 解释：
// const cancelTimeMs = 100;
// const cancelFn = cancellable((x1, x2) => x1 * x2, [2,4], 30);
// setTimeout(cancelFn, cancelTimeMs);
//
// 取消操作被安排在延迟了 cancelTimeMs（100毫秒）后进行，这发生在 fn(2,4) 在30毫秒时执行之后。
//
// 提示：
//
// - fn 是一个函数
//
// - args 是一个有效的 JSON 数组
//
// - 1 <= args.length <= 10
//
// - 20 <= t <= 1000
//
// - 10 <= cancelTimeMs <= 1000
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
