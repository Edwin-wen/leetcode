// ============================================================================
// 2630. 记忆函数 II - 方法一：双哈希表（引用编号映射）
// 【题目描述】
// 现给定一个函数 fn ，返回该函数的一个 记忆化 版本。
//
// 一个 记忆化 的函数是一个函数，它不会被相同的输入调用两次。而是会返回一个缓存的值。
//
// 函数 fn 可以是任何函数，对它所接受的值类型没有任何限制。如果两个输入值在 JavaScript 中使用 === 运算符比较时相等，则它们被视为相同。
//
// 示例 1：
//
// 输入：
// getInputs = () => [[2,2],[2,2],[1,2]]
// fn = function (a, b) { return a + b; }
// 输出：[{"val":4,"calls":1},{"val":4,"calls":1},{"val":3,"calls":2}]
// 解释：
// const inputs = getInputs();
// const memoized = memoize(fn);
// for (const arr of inputs) {
// memoized(...arr);
// }
//
// 对于参数为 (2, 2) 的输入: 2 + 2 = 4，需要调用 fn() 。
// 对于参数为 (2, 2) 的输入: 2 + 2 = 4，这些输入之前已经出现过，因此不需要再次调用 fn()。
// 对于参数为 (1, 2) 的输入: 1 + 2 = 3，需要再次调用 fn()，总共调用了 2 次。
//
// 示例 2：
//
// 输入：
// getInputs = () => [[{},{}],[{},{}],[{},{}]]
// fn = function (a, b) { return a + b; }
// 输出：[{"val":{},"calls":1},{"val":{},"calls":2},{"val":{},"calls":3}]
// 解释：
// 将两个空对象合并总是会得到一个空对象。尽管看起来应该缓存命中并只调用一次 fn()，但是这些空对象彼此之间都不是 === 相等的。
//
// 示例 3：
//
// 输入：
// getInputs = () => { const o = {}; return [[o,o],[o,o],[o,o]]; }
// fn = function (a, b) { return ({...a, ...b}); }
// 输出：[{"val":{},"calls":1},{"val":{},"calls":1},{"val":{},"calls":1}]
// 解释：
// 将两个空对象合并总是会得到一个空对象。因为传入的每个对象都是相同的，所以第二个和第三个函数调用都会命中缓存。
//
// 提示：
//
// - 1 <= inputs.length <= 10^5
//
// - 0 <= inputs.flat().length <= 10^5
//
// - inputs[i][j] != NaN
//
// 【算法思路】
// 题目要求对任意类型参数按 === 严格相等（对象按引用身份）进行缓存，因此不能用 JSON.stringify 序列化参数。
// 维护两张 Map：idxMap 为每个出现过的参数值分配唯一递增整数 ID（Map 键基于 SameValueZero 比较，天然区分不同对象引用）；cache 将参数 ID 序列拼成的逗号分隔字符串映射到函数调用结果，命中则直接返回缓存。
// 【图示推演】
// 设 o1 = {}, o2 = {}（不同引用），依次调用 memoized(o1, 2)、memoized(o1, 2)、memoized(o2, 2)：
//   调用1 (o1, 2): idxMap 分配 o1→0, 2→1 → key=「0,1」未命中 → 计算并存入 cache
//   调用2 (o1, 2): idxMap 查得 0, 1 → key=「0,1」命中 → 直接返回缓存结果
//   调用3 (o2, 2): idxMap 分配 o2→2 → key=「2,1」未命中 → 重新计算并缓存
// 【复杂度分析】
// 时间复杂度：O(k)，k 为单次调用的参数个数，用于映射 ID 与拼接缓存键。
// 空间复杂度：O(M)，M 为不同参数值与不同调用组合的总规模。
// ============================================================================

type Fn = (...params: any) => any;

function memoize(fn: Fn): Fn {
    // idxMap 为每个不同引用或值的参数分配唯一递增编号，cache 缓存调用结果
    const idxMap: Map<string, number> = new Map();
    const cache: Map<string, any> = new Map();

    const getIdx = (obj: any): number => {
        // 若参数首次出现，则以当前 Map 大小作为其唯一 ID
        if (!idxMap.has(obj)) {
            idxMap.set(obj, idxMap.size);
        }
        return idxMap.get(obj)!;
    };

    return function (...params: any) {
        // 将本次调用的全部参数映射为 ID 序列并拼接成唯一缓存键
        const key = params.map(getIdx).join(',');
        // 缓存未命中时调用原函数计算并记录结果，命中则直接复用
        if (!cache.has(key)) {
            cache.set(key, fn(...params));
        }
        return cache.get(key)!;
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
