// ============================================================================
// 2754. 将函数绑定到上下文 - 方法一：箭头函数 + Function.prototype.call
// 【题目描述】
// 编写一个所有函数都支持的方法 bindPolyfill 。当 bindPolyfill 方法被调用并传递了一个对象 obj 时，该对象将成为函数的 this 上下文。
//
// 例如，如果你有以下代码：
//
// function f() {
// console.log('My context is ' + this.ctx);
// }
// f();
//
// 它的输出是 "My context is undefined" 。然而，如果你绑定了该函数：
//
// function f() {
// console.log('My context is ' + this.ctx);
// }
// const boundFunc = f.boundPolyfill({ "ctx": "My Object" })
// boundFunc();
//
// 它的输出应为 "My context is My Object" 。
//
// 你可以假设传递给 bindPolyfill 方法的是一个非空对象。
//
// 请在不使用内置的 Function.bind 方法的情况下解决该问题。
//
// 示例 1：
//
// 输入：
// fn = function f(multiplier) {
// return this.x * multiplier;
// }
// obj = {"x": 10}
// inputs = [5]
// 输出：50
// 解释：
// const boundFunc = f.bindPolyfill({"x": 10});
// boundFunc(5); // 50
// 传递了一个乘数 5 作为参数。
// 上下文设置为 {"x": 10}。
// 将这两个数字相乘得到 50。
//
// 示例 2：
//
// 输入：
// fn = function speak() {
// return "My name is " + this.name;
// }
// obj = {"name": "Kathy"}
// inputs = []
// 输出："My name is Kathy"
// 解释：
// const boundFunc = f.bindPolyfill({"name": "Kathy"});
// boundFunc(); // "My name is Kathy"
//
// 提示：
//
// - obj 是一个非空对象
//
// - 0 <= inputs.length <= 100
//
// 你能在不使用任何内置方法的情况下解决这个问题吗？
//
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
