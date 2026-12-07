// ============================================================================
// 2666. 只允许一次函数调用 - 方法一：闭包标志位
//
// 【题目描述】
// 给定一个函数 fn ，它返回一个新的函数，返回的函数与原始函数完全相同，只不过它确保 fn 最多被调用一次。
//
// - 第一次调用返回的函数时，它应该返回与 fn 相同的结果。
//
// - 第一次后的每次调用，它应该返回 undefined 。
//
// 示例 1：
//
// 输入：fn = (a,b,c) => (a + b + c), calls = [[1,2,3],[2,3,6]]
// 输出：[{"calls":1,"value":6}]
// 解释：
// const onceFn = once(fn);
// onceFn(1, 2, 3); // 6
// onceFn(2, 3, 6); // undefined, fn 没有被调用
//
// 示例 2：
//
// 输入：fn = (a,b,c) => (a * b * c), calls = [[5,7,4],[2,3,6],[4,6,8]]
// 输出：[{"calls":1,"value":140}]
// 解释：
// const onceFn = once(fn);
// onceFn(5, 7, 4); // 140
// onceFn(2, 3, 6); // undefined, fn 没有被调用
// onceFn(4, 6, 8); // undefined, fn 没有被调用
//
// 提示：
//
// - calls 是一个有效的 JSON 数组
//
// - 1 <= calls.length <= 10
//
// - 1 <= calls[i].length <= 100
//
// - 2 <= JSON.stringify(calls).length <= 1000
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

type JSONValue = null | boolean | number | string | JSONValue[] | { [key: string]: JSONValue };
type OnceFn = (...args: JSONValue[]) => JSONValue | undefined;

function once(fn: Function): OnceFn {
    // 闭包布尔标志位，记录 fn 是否已被调用
    let called = false;
    return function (...args) {
        // 若尚未调用则执行 fn，否则直接返回 undefined
        if (!called) {
            called = true;
            // 置位后展开剩余参数调用原函数 fn
            return fn(...args);
        }
    };
}

/**
 * let fn = (a,b,c) => (a + b + c)
 * let onceFn = once(fn)
 *
 * onceFn(1,2,3); // 6
 * onceFn(2,3,6); // returns undefined without calling fn
 */
