// ============================================================================
// 2775. 将 undefined 转为 null - 方法一：递归遍历
// 【题目描述】
// 给定一个深层嵌套的对象或数组 obj ，并创建该对象 obj 的副本，将其中的任何 undefined 值替换为 null 。
//
// 当使用 JSON.stringify() 将对象转换为 JSON 字符串时，undefined 值与 null 值的处理方式不同。该函数有助于确保序列化数据不会出现意外错误。
//
// 示例 1：
//
// 输入：obj = {"a": undefined, "b": 3}
// 输出：{"a": null, "b": 3}
// 解释：obj.a 的值已从 undefined 更改为 null 。
//
// 示例 2：
//
// 输入：obj = {"a": undefined, "b": ["a", undefined]}
// 输出：{"a": null,"b": ["a", null]}
// 解释：obj.a 和 obj.b[1] 的值已从 undefined 更改为 null 。
//
// 提示：
//
// - obj 是一个有效的 JSON 对象或数组
//
// - 2 <= JSON.stringify(obj).length <= 10^5
//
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
