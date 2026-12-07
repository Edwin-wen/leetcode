// ============================================================================
// 2755. 深度合并两个对象 - 方法一：递归深度合并
// 【题目描述】
// 给定两个值 obj1 和 obj2，返回一个 深度合并 的值。
//
// 你应该遵循以下规则进行值的 深度合并：
//
// - 如果两个值都是对象，则结果对象应包含两个对象上存在的所有键。
//
// - 如果一个键同时存在于两个对象中，则 深度合并 两个关联的值。否则，将键值对添加到结果对象中。
//
// - 如果两个值都是数组，则结果数组的长度应与较长的数组相同。对于对象的合并逻辑，将索引视为键。
//
// - 否则，结果值为 obj2。
//
// 你可以假设 obj1 和 obj2 是 JSON.parse() 的输出结果。
//
// 示例 1：
//
// 输入：obj1 = {"a": 1, "c": 3}, obj2 = {"a": 2, "b": 2}
// 输出：{"a": 2, "c": 3, "b": 2}
// 解释：obj1["a"] 的值变为 2，因为如果两个对象具有相同的键且它们的值不是数组或对象，则将 obj1 的值更改为 obj2 的值。键 "b" 和其值被添加到 obj1 中，因为它在 obj1 中不存在。
//
// 示例 2：
//
// 输入：obj1 = [{}, 2, 3], obj2 = [[], 5]
// 输出：[[], 5, 3]
// 解释：result[0] = obj2[0]，因为 obj1[0] 和 obj2[0] 类型不同。result[2] = obj1[2]，因为 obj2[2] 不存在。
//
// 示例 3：
//
// 输入：
// obj1 = {"a": 1, "b": {"c": [1 , [2, 7], 5], "d": 2}},
// obj2 = {"a": 1, "b": {"c": [6, [6], [9]], "e": 3}}
// 输出：{"a": 1, "b": {"c": [6, [6, 7], [9]], "d": 2, "e": 3}}
// 解释：
// 数组 obj1["b"]["c"] 和 obj2["b"]["c"] 已合并，如果 obj2 的值不是数组或对象，则深度覆盖 obj1 的值。 obj2["b"]["c"] 有键 "e"，而 obj1 中没有，所以将其添加到 obj1 中。
//
// 示例 4：
//
// 输入：obj1 = true, obj2 = null
// 输出：null
//
// 解释：
//
// - obj1 和 obj2 都是有效的 JSON 值
//
// - 1 <= JSON.stringify(obj1).length <= 5 * 10^5
//
// - 1 <= JSON.stringify(obj2).length <= 5 * 10^5
//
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
