// ============================================================================
// 2665. 计数器 II - 方法一：闭包维护状态
//
// 【算法思路】
// 利用 JavaScript/TypeScript 闭包，在 createCounter 函数作用域内维护当前计数值 val，避免多个计数器实例之间状态冲突。
// 返回包含 increment、decrement 和 reset 三个方法的对象，分别对闭包变量 val 执行自增、自减和重置为 init 并返回最新值。
//
// 【图示推演】
// 示例：init = 5，createCounter(5) 初始化闭包变量 val = 5
// 1. counter.increment() -> ++val 使 val 变为 6，返回 6
// 2. counter.reset()     -> val = init 使 val 恢复为 5，返回 5
// 3. counter.decrement() -> --val 使 val 变为 4，返回 4
//
// 【复杂度分析】
// - 时间复杂度：O(1)，创建计数器及每次调用三个方法均为常数时间。
// - 空间复杂度：O(1)，仅在闭包中维护常数个变量。
// ============================================================================

type ReturnObj = {
    increment: () => number;
    decrement: () => number;
    reset: () => number;
};

function createCounter(init: number): ReturnObj {
    // 在闭包中保存当前计数值，与初始值 init 隔离
    let val = init;
    return {
        increment() {
            // 先将当前值加 1 再返回更新后的结果
            return ++val;
        },
        decrement() {
            // 先将当前值减 1 再返回更新后的结果
            return --val;
        },
        reset() {
            // 将当前值重置为初始值 init 并返回
            return (val = init);
        },
    };
}

/**
 * const counter = createCounter(5)
 * counter.increment(); // 6
 * counter.reset(); // 5
 * counter.decrement(); // 4
 */
