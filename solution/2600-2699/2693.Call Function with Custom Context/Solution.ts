// ============================================================================
// 2693. 使用自定义上下文调用函数 - 方法一：利用 bind 绑定上下文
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
