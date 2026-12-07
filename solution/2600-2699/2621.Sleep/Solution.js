// ============================================================================
// 2621. 睡眠函数 - 方法一：Promise + setTimeout
// 【算法思路】
// JavaScript 的 setTimeout 是基于回调的异步定时器，不直接返回 Promise。
// 在 async 函数 sleep(millis) 中构造并返回一个 Promise，将 resolve 回调直接交给 setTimeout(r, millis)，
// 到期后 Promise 状态变为 fulfilled，调用方即可通过 await 或 .then 继续执行而不阻塞事件循环。
// 【图示推演】
// sleep(100).then(cb)：
//   t = 0ms:   创建 Promise 并注册 100ms 定时器，立即返回挂起态 Promise
//   t = 100ms: 定时器触发调用 resolve()，Promise 变为 fulfilled
//   微任务队列执行后续 .then(cb) 或恢复 await 协程
// 【复杂度分析】
// 时间复杂度：O(1)。
// 空间复杂度：O(1)。
// ============================================================================

/**
 * @param {number} millis
 * @return {Promise}
 */
// 声明异步睡眠函数，返回延时兑现的 Promise
async function sleep(millis) {
    // 用 Promise 封装 setTimeout，经过 millis 毫秒后触发 resolve
    return new Promise(r => setTimeout(r, millis));
}

/**
 * let t = Date.now()
 * sleep(100).then(() => console.log(Date.now() - t)) // 100
 */
