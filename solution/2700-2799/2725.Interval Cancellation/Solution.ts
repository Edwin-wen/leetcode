// ============================================================================
// 2725. 间隔取消 - 方法一：立即执行 + 周期定时器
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
