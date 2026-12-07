// ============================================================================
// 2755. 深度合并两个对象 - 方法一：递归深度合并
// 【算法思路】
// 1. 若 obj1 或 obj2 任一方不是非空对象，或一方为数组而另一方为普通对象（类型不兼容），直接返回 obj2 覆盖。
// 2. 否则两者同为数组或同为普通对象：遍历 obj2 的所有自身可枚举键，递归合并 obj1[key] 与 obj2[key]。
// 3. 使用 Object.getOwnPropertyDescriptor 与 Object.defineProperty 安全读写属性，避免 __proto__ 原型污染。
// 【图示推演】
// 例: obj1 = {a: 1, c: 3}, obj2 = {a: 2, b: 2}
// key='a': deepMerge(1, 2) -> 非对象返回 2 -> obj1.a = 2
// key='b': deepMerge(undefined, 2) -> 返回 2 -> obj1.b = 2
// 结果: {a: 2, c: 3, b: 2}
// 【复杂度分析】
// 时间复杂度：O(N)，N 为 obj2 中嵌套键值对总数；空间复杂度：O(D)，D 为最大嵌套深度。
// ============================================================================

function deepMerge(obj1: any, obj2: any): any {
    const isObj = (obj: any) => obj && typeof obj === 'object';
    const isArr = (obj: any) => Array.isArray(obj);
    // 任一方非对象（含 null 或原始值）时直接用 obj2 覆盖
    if (!isObj(obj1) || !isObj(obj2)) {
        return obj2;
    }
    // 数组与普通对象类型不匹配时直接用 obj2 覆盖
    if (isArr(obj1) !== isArr(obj2)) {
        return obj2;
    }
    for (const key of Object.keys(obj2)) {
        // 对 obj2 的每个键递归合并对应子值并写回 obj1
        const merged = deepMerge(own(obj1, key), own(obj2, key));
        if (isArr(obj1)) {
            obj1[key] = merged;
        } else {
            set(obj1, key, merged);
        }
    }
    return obj1;
}

function own(target: object, key: string) {
    return Object.getOwnPropertyDescriptor(target, key)?.value;
}

function set(target: object, key: string, value: any) {
    Object.defineProperty(target, key, {
        value,
        writable: true,
        enumerable: true,
        configurable: true,
    });
}

/**
 * let obj1 = {"a": 1, "c": 3}, obj2 = {"a": 2, "b": 2};
 * deepMerge(obj1, obj2); // {"a": 2, "c": 3, "b": 2}
 */
