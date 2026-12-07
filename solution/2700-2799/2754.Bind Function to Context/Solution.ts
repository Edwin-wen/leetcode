// ============================================================================
// 2754. 将函数绑定到上下文 - 方法一：箭头函数 + Function.prototype.call
// 【算法思路】
// 1. 在 Function.prototype 上挂载 bindPolyfill(obj)，调用时 this 指向原函数。
// 2. 返回一个箭头函数以捕获外层的 this（即原函数），并在内部通过 this.call(obj, ...args) 显式指定执行上下文为 obj。
// 【图示推演】
// f.bindPolyfill(obj) -> 外层 this = f
// 返回箭头函数 (...args) => f.call(obj, ...args)
// 调用 boundFunc(5) -> 以 obj 作为 this 执行 f(5)
// 【复杂度分析】
// 时间复杂度：O(k)，k 为传入参数个数；空间复杂度：O(k)。
// ============================================================================

type Fn = (...args) => any;

declare global {
    interface Function {
        bindPolyfill(obj: Record<any, any>): Fn;
    }
}

Function.prototype.bindPolyfill = function (obj) {
    // 返回箭头函数，词法捕获原函数 this 并接收调用参数
    return (...args) => {
        // 使用 call 将原函数的执行上下文显式绑定为 obj
        return this.call(obj, ...args);
    };
};
