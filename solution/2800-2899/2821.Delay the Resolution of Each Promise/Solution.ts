// ============================================================================
// 2821. 延迟每个 Promise 对象的解析 - 方法一：高阶异步函数封装
//
// 【题目描述】
// 给定一个函数数组 functions 和一个数字 ms，返回一个新的函数数组。
//
// - functions 是一个返回 Promise 对象的函数数组。
//
// - ms 表示延迟的时间，以毫秒为单位。它决定了在新数组中的每个函数返回的 Promise 在解析之前等待的时间。
//
// 新数组中的每个函数应该返回一个 Promise 对象，在延迟了 ms 毫秒后解析，保持原始 functions 数组中的顺序。delayAll 函数应确保从 functions 中的每个 Promise 都被延迟执行，形成返回延迟的 Promise 的函数的新数组。
//
// 示例 1：
//
// 输入：
// functions = [
// () => new Promise((resolve) => setTimeout(resolve, 30))
// ],
// ms = 50
// 输出：[80]
// 解释：数组中的 Promise 在 30 毫秒后解析，但被延迟了 50 毫秒，所以总共延迟了 30 毫秒 + 50 毫秒 = 80 毫秒。
//
// 示例 2：
//
// 输入：
// functions = [
// () => new Promise((resolve) => setTimeout(resolve, 50)),
// () => new Promise((resolve) => setTimeout(resolve, 80))
// ],
// ms = 70
// 输出：[120,150]
// 解释：数组中的 Promise 在 50 毫秒和 80 毫秒后解析，但它们被延迟了 70 毫秒，所以总共延迟了 50 毫秒 + 70 毫秒 = 120 毫秒 和 80 毫秒 + 70 毫秒 = 150 毫秒。
//
// 提示：
//
// - functions 是一个返回 Promise 对象的函数数组
//
// - 10 <= ms <= 500
//
// - 1 <= functions.length <= 10
//
// 【算法思路】
// 使用数组的 map 方法遍历 functions，为每个原函数 fn 返回一个新的 async 包装函数。
// 在包装函数内部，先 await 一个在 ms 毫秒后 resolve 的 Promise（通过 setTimeout 实现延迟）。
// 等待结束后再调用并返回 fn() 的执行结果，从而将每个 Promise 的解析统一延后 ms 毫秒且保持原数组顺序。
//
// 【图示推演】
// fn = () => Promise(30ms), ms = 50
// 调用包装函数 -> t=0ms 启动 setTimeout(50ms)
// t=50ms 等待结束 -> 调用原 fn() 启动 30ms 定时器
// t=80ms 原 Promise 解析，总耗时 50 + 30 = 80ms
//
// 【复杂度分析】
// 时间复杂度 O(n)（构造新函数数组开销），空间复杂度 O(n)，其中 n 为 functions 长度。
// ============================================================================

function delayAll(functions: Function[], ms: number): Function[] {
    return functions.map(fn => {
        return async function () {
            // 先异步等待 ms 毫秒
            await new Promise(resolve => setTimeout(resolve, ms));
            // 延迟结束后再调用原函数并返回其 Promise
            return fn();
        };
    });
}
