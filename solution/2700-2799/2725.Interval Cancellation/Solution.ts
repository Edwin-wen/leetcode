// ============================================================================
// 2725. 间隔取消 - 方法一：立即执行 + 周期定时器
//
// 【题目描述】
// 现给定一个函数 fn，一个参数数组 args 和一个时间间隔 t，返回一个取消函数 cancelFn。
//
// 在经过 cancelTimeMs 毫秒的延迟后，将调用返回的取消函数 cancelFn。
//
// setTimeout(cancelFn, cancelTimeMs)
//
// 函数 fn 应立即使用参数 args 调用，然后每隔 t 毫秒调用一次，直到在 cancelTimeMs 毫秒时调用 cancelFn。
//
// 示例 1：
//
// 输入：fn = (x) => x * 2, args = [4], t = 35, cancelT = 190
// 输出：
// [
// {"time": 0, "returned": 8},
// {"time": 35, "returned": 8},
// {"time": 70, "returned": 8},
// {"time": 105, "returned": 8},
// {"time": 140, "returned": 8},
// {"time": 175, "returned": 8}
// ]
// 解释：
// const cancelTimeMs = 190;
// const cancelFn = cancellable((x) => x * 2, [4], 35);
// setTimeout(cancelFn, cancelTimeMs);
//
// 每隔 35ms，调用 fn(4)。直到 t=190ms，然后取消。
// 第一次调用 fn 是在 0ms。fn(4) 返回 8。
// 第二次调用 fn 是在 35ms。fn(4) 返回 8。
// 第三次调用 fn 是在 70ms。fn(4) 返回 8。
// 第四次调用 fn 是在 105ms。fn(4) 返回 8。
// 第五次调用 fn 是在 140ms。fn(4) 返回 8。
// 第六次调用 fn 是在 175ms。fn(4) 返回 8。
// 在 t=190ms 时取消
//
// 示例 2：
//
// 输入：fn = (x1, x2) => (x1 * x2), args = [2, 5], t = 30, cancelT = 165
// 输出：
// [
// {"time": 0, "returned": 10},
// {"time": 30, "returned": 10},
// {"time": 60, "returned": 10},
// {"time": 90, "returned": 10},
// {"time": 120, "returned": 10},
// {"time": 150, "returned": 10}
// ]
// 解释：
// const cancelTimeMs = 165;
// const cancelFn = cancellable((x1, x2) => (x1 * x2), [2, 5], 30)
// setTimeout(cancelFn, cancelTimeMs)
//
// 每隔 30ms，调用 fn(2, 5)。直到 t=165ms，然后取消。
// 第一次调用 fn 是在 0ms
// 第二次调用 fn 是在 30ms
// 第三次调用 fn 是在 60ms
// 第四次调用 fn 是在 90ms
// 第五次调用 fn 是在 120ms
// 第六次调用 fn 是在 150ms
// 在 165ms 取消
//
// 示例 3：
//
// 输入：fn = (x1, x2, x3) => (x1 + x2 + x3), args = [5, 1, 3], t = 50, cancelT = 180
// 输出：
// [
// {"time": 0, "returned": 9},
// {"time": 50, "returned": 9},
// {"time": 100, "returned": 9},
// {"time": 150, "returned": 9}
// ]
// 解释：
// const cancelTimeMs = 180;
// const cancelFn = cancellable((x1, x2, x3) => (x1 + x2 + x3), [5, 1, 3], 50)
// setTimeout(cancelFn, cancelTimeMs)
//
// 每隔 50ms，调用 fn(5, 1, 3)。直到 t=180ms，然后取消。
// 第一次调用 fn 是在 0ms
// 第二次调用 fn 是在 50ms
// 第三次调用 fn 是在 100ms
// 第四次调用 fn 是在 150ms
// 在 180ms 取消
//
// 提示：
//
// - fn 是一个函数
//
// - args 是一个有效的 JSON 数组
//
// - 1 <= args.length <= 10
//
// - 30 <= t <= 100
//
// - 10 <= cancelT <= 500
//
// 【算法思路】
// 题目要求先立即以 args 调用一次 fn，此后每隔 t 毫秒重复调用，并返回一个用于停止后续调用的取消函数。
// 先同步调用 fn(...args)，再用 setInterval 预约每 t 毫秒执行一次并保存句柄；返回闭包调用 clearInterval 清除该定时器。
//
// 【图示推演】
// 以 t = 35ms, cancelTime = 110ms 为例：
//   0ms:   立即同步执行 fn(...args)
//   35ms:  setInterval 触发第 2 次执行
//   70ms:  setInterval 触发第 3 次执行
//   105ms: setInterval 触发第 4 次执行
//   110ms: cancelFn 调用 clearInterval，停止后续触发
//
// 【复杂度分析】
// 时间复杂度：O(1)，单次预约与取消均为常数时间。
// 空间复杂度：O(1)，仅保存一个定时器句柄。
// ============================================================================

function cancellable(fn: Function, args: any[], t: number): Function {
    // 在 0ms 立即同步执行一次 fn(...args)
    fn(...args);
    // 启动周期定时器，每隔 t 毫秒重复调用 fn(...args)
    const time = setInterval(() => fn(...args), t);
    // 返回取消函数，调用后清除周期定时器
    return () => clearInterval(time);
}

/**
 *  const result = []
 *
 *  const fn = (x) => x * 2
 *  const args = [4], t = 20, cancelT = 110
 *
 *  const log = (...argsArr) => {
 *      result.push(fn(...argsArr))
 *  }
 *
 *  const cancel = cancellable(fn, args, t);
 *
 *  setTimeout(() => {
 *     cancel()
 *     console.log(result) // [
 *                         //      {"time":0,"returned":8},
 *                         //      {"time":20,"returned":8},
 *                         //      {"time":40,"returned":8},
 *                         //      {"time":60,"returned":8},
 *                         //      {"time":80,"returned":8},
 *                         //      {"time":100,"returned":8}
 *                         //  ]
 *  }, cancelT)
 */
