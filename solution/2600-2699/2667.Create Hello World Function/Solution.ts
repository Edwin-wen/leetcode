// ============================================================================
// 2667. 创建 Hello World 函数 - 方法一：高阶函数工厂
//
// 【题目描述】
// 请你编写一个名为 createHelloWorld 的函数。它应该返回一个新的函数，该函数总是返回 "Hello World" 。
//
// 示例 1：
//
// 输入：args = []
// 输出："Hello World"
// 解释：
// const f = createHelloWorld();
// f(); // "Hello World"
//
// createHelloWorld 返回的函数应始终返回 "Hello World"。
//
// 示例 2：
//
// 输入：args = [{},null,42]
// 输出："Hello World"
// 解释：
// const f = createHelloWorld();
// f({}, null, 42); // "Hello World"
//
// 可以传递任何参数给函数，但它应始终返回 "Hello World"。
//
// 提示：
//
// - 0 <= args.length <= 10
//
// 【算法思路】
// createHelloWorld 作为高阶函数返回一个新的内层函数，用于接收任意数量的参数。
// 内层函数忽略所有传入的剩余参数 args，恒定返回字符串 「Hello World」。
//
// 【图示推演】
// 1. const f = createHelloWorld() -> 返回一个接收任意参数的新函数
// 2. f()              -> 忽略空参数列表，返回 「Hello World」
// 3. f({}, null, 42)  -> 忽略传入的 3 个参数，依然返回 「Hello World」
//
// 【复杂度分析】
// - 时间复杂度：O(1)。
// - 空间复杂度：O(1)。
// ============================================================================

function createHelloWorld() {
    // 返回接收任意数量参数的内层函数
    return function (...args): string {
        // 忽略所有输入参数，恒定返回固定字符串
        return 'Hello World';
    };
}

/**
 * const f = createHelloWorld();
 * f(); // "Hello World"
 */
