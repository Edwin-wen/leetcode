// ============================================================================
// 2693. 使用自定义上下文调用函数 - 方法一：利用 bind 绑定上下文
//
// 【题目描述】
// 增强所有函数，使其具有 callPolyfill 方法。该方法接受一个对象 obj 作为第一个参数，以及任意数量的附加参数。obj 成为函数的 this 上下文。附加参数将传递给该函数（即 callPolyfill 方法所属的函数）。
//
// 例如，如果有以下函数：
//
// function tax(price, taxRate) {
// const totalCost = price * (1 + taxRate);
// console.log(`The cost of ${this.item} is ${totalCost}`);
// }
//
// 调用 tax(10, 0.1) 将输出 "The cost of undefined is 11" 。这是因为 this 上下文未定义。
//
// 然而，调用 tax.callPolyfill({item: "salad"}, 10, 0.1) 将输出 "The cost of salad is 11" 。this 上下文被正确设置，函数输出了适当的结果。
//
// 请在不使用内置的 Function.call 方法的情况下解决这个问题。
//
// 示例 1：
//
// 输入：
// fn = function add(b) {
// return this.a + b;
// }
// args = [{"a": 5}, 7]
// 输出：12
// 解释：
// fn.callPolyfill({"a": 5}, 7); // 12
// callPolyfill 将 "this" 上下文设置为 {"a": 5} ，并将 7 作为参数传递。
//
// 示例 2：
//
// 输入：
// fn = function tax(price, taxRate) {
// return `The cost of the ${this.item} is ${price * taxRate}`;
// }
// args = [{"item": "burger"}, 10, 1,1]
// 输出："The cost of the burger is 11"
// 解释：callPolyfill 将 "this" 上下文设置为 {"item": "burger"} ，并将 10 和 1.1 作为附加参数传递。
//
// 提示：
//
// - typeof args[0] == 'object' and args[0] != null
//
// - 1 <= args.length <= 100
//
// - 2 <= JSON.stringify(args[0]).length <= 10^5
//
// 【算法思路】
// 在 Function.prototype 上扩展 callPolyfill(context, ...args)，不直接修改 context 对象以避免属性污染或只读对象报错。
// 借助内置的 this.bind(context) 创建一个 this 永久绑定为 context 的新函数 fn，再将剩余参数 ...args 传入 fn(...args) 执行并返回结果。
//
// 【图示推演】
// 示例：fn = function add(b) { return this.a + b; }
// 1. fn.callPolyfill({a: 5}, 7) 进入原型方法，此时 this 指向 add
// 2. this.bind({a: 5}) 生成绑定上下文 {a: 5} 的新函数
// 3. 传入参数 7 执行新函数 -> 返回 5 + 7 = 12
//
// 【复杂度分析】
// - 时间复杂度：O(1)（不含原函数本身的执行时间）。
// - 空间复杂度：O(k)，k 为传入的附加参数个数。
// ============================================================================

declare global {
    interface Function {
        callPolyfill(context: Record<any, any>, ...args: any[]): any;
    }
}

Function.prototype.callPolyfill = function (context, ...args): any {
    // 使用 bind 将当前函数的 this 上下文绑定为传入的 context
    const fn = this.bind(context);
    // 展开剩余参数调用绑定后的函数并返回执行结果
    return fn(...args);
};

/**
 * function increment() { this.count++; return this.count; }
 * increment.callPolyfill({count: 1}); // 2
 */
