// ============================================================================
// 2676. 节流 - 方法一：冷却标志位 + 定时器递归调度
//
// 【算法思路】
// 用闭包变量 pending 标记当前是否处于 t 毫秒的冷却窗口内，用 nextArgs 缓存冷却期间最新一次调用传入的参数。
// 若未在冷却中，立即执行 fn 并开启 t 毫秒定时器；冷却期间的新调用只覆盖 nextArgs。定时器到期后解除冷却，若期间缓存了 nextArgs，则递归调用 wrapper 立即执行并开启下一轮冷却窗口。
//
// 【图示推演】
// 示例：t = 50ms，在 30ms(a), 40ms(b), 60ms(c) 依次调用：
// 1. 30ms: pending=false -> 立即执行 fn(a)，置 pending=true，定时 80ms 触发
// 2. 40ms: pending=true  -> 仅更新 nextArgs=[b]
// 3. 60ms: pending=true  -> 覆盖 nextArgs=[c]
// 4. 80ms: 定时到期，pending=false，发现 nextArgs=[c] -> 递归执行 fn(c) 并开启 80~130ms 新窗口
//
// 【复杂度分析】
// - 时间复杂度：O(1)，每次触发包装函数仅做常数时间状态更新。
// - 空间复杂度：O(k)，k 为单次调用缓存的参数列表长度。
// ============================================================================

type F = (...args: any[]) => void;

const throttle = (fn: F, t: number): F => {
    let pending = false;
    let nextArgs;
    const wrapper = (...args) => {
        // 始终用最新一次调用的参数覆盖缓存 nextArgs
        nextArgs = args;
        // 未处于冷却期时立即执行 fn，并清空已消费的缓存参数
        if (!pending) {
            fn(...args);
            pending = true;
            nextArgs = undefined;
            setTimeout(() => {
                pending = false;
                // 冷却结束若期间收到过新调用，用最新参数递归开启下一轮执行与冷却
                if (nextArgs) wrapper(...nextArgs);
            }, t);
        }
    };
    return wrapper;
};

/**
 * const throttled = throttle(console.log, 100);
 * throttled("log"); // logged immediately.
 * throttled("log"); // logged at t=100ms.
 */
