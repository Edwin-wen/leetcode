// ============================================================================
// 2623. 记忆函数 - 方法一：哈希表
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
