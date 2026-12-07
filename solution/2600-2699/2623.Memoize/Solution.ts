// ============================================================================
// 2623. 记忆函数 - 方法一：哈希表
// 【题目描述】
// 请你编写一个函数 fn，它接收另一个函数作为输入，并返回该函数的 记忆化 后的结果。
//
// 记忆函数 是一个对于相同的输入永远不会被调用两次的函数。相反，它将返回一个缓存值。
//
// 你可以假设有 3 个可能的输入函数：sum 、fib 和 factorial 。
//
// - sum 接收两个整型参数 a 和 b ，并返回 a + b 。假设如果参数 (b, a) 已经缓存了值，其中 a != b，它不能用于参数 (a, b)。例如，如果参数是 (3, 2) 和 (2, 3)，则应进行两个单独的调用。
//
// - fib 接收一个整型参数 n ，如果 n <= 1 则返回 1，否则返回 fib (n - 1) + fib (n - 2)。
//
// - factorial 接收一个整型参数 n ，如果 n <= 1 则返回 1 ，否则返回 factorial(n - 1) * n 。
//
// 示例 1：
//
// 输入：
// fnName = "sum"
// actions = ["call","call","getCallCount","call","getCallCount"]
// values = [[2,2],[2,2],[],[1,2],[]]
// 输出：[4,4,1,3,2]
// 解释：
// const sum = (a, b) => a + b;
// const memoizedSum = memoize(sum);
// memoizedSum (2, 2);// "call" - 返回 4。sum() 被调用，因为之前没有使用参数 (2, 2) 调用过。
// memoizedSum (2, 2);// "call" - 返回 4。没有调用 sum()，因为前面有相同的输入。
//  // "getCallCount" - 总调用数： 1
// memoizedSum(1, 2);// "call" - 返回 3。sum() 被调用，因为之前没有使用参数 (1, 2) 调用过。
//  // "getCallCount" - 总调用数： 2
//
// 示例 2：
//
// 输入：
// fnName = "factorial"
// actions = ["call","call","call","getCallCount","call","getCallCount"]
// values = [[2],[3],[2],[],[3],[]]
// 输出：[2,6,2,2,6,2]
// 解释：
// const factorial = (n) => (n <= 1) ? 1 : (n * factorial(n - 1));
// const memoFactorial = memoize(factorial);
// memoFactorial(2); // "call" - 返回 2。
// memoFactorial(3); // "call" - 返回 6。
// memoFactorial(2); // "call" - 返回 2。 没有调用 factorial()，因为前面有相同的输入。
//  // "getCallCount" - 总调用数：2
// memoFactorial(3); // "call" - 返回 6。 没有调用 factorial()，因为前面有相同的输入。
//  // "getCallCount" - 总调用数：2
//
// 示例 3：
//
// 输入：
// fnName = "fib"
// actions = ["call","getCallCount"]
// values = [[5],[]]
// 输出：[8,1]
// 解释：
// fib(5) = 8 // "call"
//  // "getCallCount" - 总调用数：1
//
// 提示：
//
// - 0 <= a, b <= 10^5
//
// - 1 <= n <= 10
//
// - 1 <= actions.length <= 10^5
//
// - actions.length === values.length
//
// - actions[i] 为 "call" 和 "getCallCount" 中的一个
//
// - fnName 为 "sum", "factorial" 和 "fib" 中的一个
//
// 【算法思路】
// 在 memoize 闭包内维护一个缓存对象 cache，用于记录已计算过的参数组合及其返回值。
// 调用包装后的函数时，先检查 args in cache（数组隐式转为逗号分隔字符串作为键）：
// 若命中则直接返回缓存值，否则调用原函数 fn(...args) 计算结果并存入 cache 后返回。
// 【图示推演】
// memoizedSum = memoize((a, b) => a + b)：
//   call(2, 2): 「2,2」不在 cache -> 调用原函数得 4，存入 cache[「2,2」]=4
//   call(2, 2): 「2,2」命中 cache -> 直接返回 4（不增加调用计数）
//   call(1, 2): 「1,2」不在 cache -> 调用原函数得 3，存入 cache[「1,2」]=3
// 【复杂度分析】
// 时间复杂度：O(1)（均摊，忽略参数键序列化开销）。
// 空间复杂度：O(m)，其中 m 为不同参数组合的调用次数。
// ============================================================================

type Fn = (...params: any) => any;

function memoize(fn: Fn): Fn {
    // 闭包内创建缓存表，记录参数组合到返回值的映射
    const cache: Record<any, any> = {};

    return function (...args) {
        // 若参数组合已缓存则直接命中返回，避免重复调用 fn
        if (args in cache) {
            return cache[args];
        }
        const result = fn(...args);
        // 未命中时调用原函数计算并写入缓存
        cache[args] = result;
        return result;
    };
}

/**
 * let callCount = 0;
 * const memoizedFn = memoize(function (a, b) {
 *	 callCount += 1;
 *   return a + b;
 * })
 * memoizedFn(2, 3) // 5
 * memoizedFn(2, 3) // 5
 * console.log(callCount) // 1
 */
