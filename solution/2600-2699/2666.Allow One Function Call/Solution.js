// ============================================================================
// 2666. 只允许一次函数调用 - 方法一：闭包标志位
//
// 【算法思路】
// 在 once 函数内部使用闭包布尔变量 called 记录原函数 fn 是否已被调用过。
// 首次调用返回的函数时，将 called 置为 true 并透传参数调用 fn；后续再调用时直接结束并返回 undefined。
//
// 【图示推演】
// 示例：fn = (a, b, c) => a + b + c，初始化 called = false
// 1. onceFn(1, 2, 3) -> called 为 false，置 called = true，执行 fn(1, 2, 3) 返回 6
// 2. onceFn(2, 3, 6) -> called 已为 true，跳过调用，默认返回 undefined
// 3. 后续任意调用均不再触发 fn，始终返回 undefined
//
// 【复杂度分析】
// - 时间复杂度：O(1)（不含原函数 fn 本身的执行耗时）。
// - 空间复杂度：O(1)，仅需一个布尔标志位保存调用状态。
// ============================================================================

/**
 * @param {Function} fn
 * @return {Function}
 */
var once = function (fn) {
    // 使用闭包变量标记原函数 fn 是否已经执行过
    let called = false;
    return function (...args) {
        // 仅在首次调用时进入分支，后续调用默认返回 undefined
        if (!called) {
            called = true;
            // 标记为已调用后透传全部参数执行 fn 并返回结果
            return fn(...args);
        }
    };
};

/**
 * let fn = (a,b,c) => (a + b + c)
 * let onceFn = once(fn)
 *
 * onceFn(1,2,3); // 6
 * onceFn(2,3,6); // returns undefined without calling fn
 */
