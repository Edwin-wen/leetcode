// ============================================================================
// 2630. 记忆函数 II - 方法一：双哈希表（引用编号映射）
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
