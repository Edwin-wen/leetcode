// ============================================================================
// 2775. 将 undefined 转为 null - 方法一：递归遍历
// 【算法思路】
// 1. 使用 for...in 遍历对象的所有键（数组下标同样会被枚举）。
// 2. 若当前属性值 typeof 为 object，则递归调用 undefinedToNull 处理其内部嵌套结构；若属性值为 undefined，则替换为 null。
// 【图示推演】
// 例: obj = {a: undefined, b: [「a」, undefined]}
// key='a': 值为 undefined -> 改为 null
// key='b': 值为数组(object) -> 递归处理 -> b[1] 由 undefined 改为 null
// 结果: {a: null, b: [「a」, null]}
// 【复杂度分析】
// 时间复杂度：O(N)，N 为嵌套结构中所有键值对与元素总数；空间复杂度：O(D)，D 为最大嵌套深度。
// ============================================================================

function undefinedToNull(obj: Record<any, any>): Record<any, any> {
    // 遍历对象的所有键或数组的所有下标
    for (const key in obj) {
        // 若子值为对象或数组，递归处理其内部嵌套属性
        if (typeof obj[key] === 'object') {
            obj[key] = undefinedToNull(obj[key]);
        }
        // 将值为 undefined 的属性替换为 null
        if (obj[key] === undefined) {
            obj[key] = null;
        }
    }
    return obj;
}

/**
 * undefinedToNull({"a": undefined, "b": 3}) // {"a": null, "b": 3}
 * undefinedToNull([undefined, undefined]) // [null, null]
 */
