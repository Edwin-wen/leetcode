// ============================================================================
// 2821. 延迟每个 Promise 对象的解析 - 方法一：高阶异步函数封装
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
