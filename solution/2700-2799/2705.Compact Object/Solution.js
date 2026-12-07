// ============================================================================
// 2705. 精简对象 - 方法一：递归
//
// 【题目描述】
// 现给定一个对象或数组 obj，返回一个 精简对象 。
//
// 精简对象 与原始对象相同，只是将包含 假 值的键移除。该操作适用于对象及其嵌套对象。数组被视为索引作为键的对象。当 Boolean(value) 返回 false 时，值被视为 假 值。
//
// 你可以假设 obj 是 JSON.parse 的输出结果。换句话说，它是有效的 JSON。
//
// 示例 1：
//
// 输入：obj = [null, 0, false, 1]
// 输出：[1]
// 解释：数组中的所有假值已被移除。
//
// 示例 2：
//
// 输入：obj = {"a": null, "b": [false, 1]}
// 输出：{"b": [1]}
// 解释：obj["a"] 和 obj["b"][0] 包含假值，因此被移除。
//
// 示例 3：
//
// 输入：obj = [null, 0, 5, [0], [false, 16]]
// 输出：[5, [], [16]]
// 解释：obj[0], obj[1], obj[3][0], 和 obj[4][0] 包含假值，因此被移除。
//
// 提示：
//
// - obj 是一个有效的 JSON 对象
//
// - 2 <= JSON.stringify(obj).length <= 10^6
//
// 【算法思路】
// 需要递归移除对象或数组中的所有假值（Boolean(value) 为 false），同时保留嵌套的真值结构（如空数组、空对象）。
// 分类处理：若当前值非对象或为 null 则直接返回；若为数组则先用 filter(Boolean) 过滤假值再对每项递归；若为普通对象则遍历键值对，仅对真值递归并写入新对象。
//
// 【图示推演】
// 以 obj = {"a": null, "b": [false, 1]} 为例：
//   compactObject({a: null, b: [false, 1]})
//     ├─ key=「a」, val=null -> 假值，忽略
//     └─ key=「b」, val=[false, 1] -> 真值，递归数组
//          └─ [false, 1].filter(Boolean) -> [1] -> map递归 -> [1]
//   最终结果: {b: [1]}
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为输入对象/数组中的元素与键的总数。
// 空间复杂度：O(n)，递归栈与新构建的精简对象空间。
// ============================================================================

/**
 * @param {Object|Array} obj
 * @return {Object|Array}
 */
var compactObject = function (obj) {
    // 非对象或 null 直接原样返回
    if (!obj || typeof obj !== 'object') {
        return obj;
    }
    if (Array.isArray(obj)) {
        // 数组先过滤假值，再对每个元素递归精简
        return obj.filter(Boolean).map(compactObject);
    }
    return Object.entries(obj).reduce((acc, [key, value]) => {
        if (value) {
            // 普通对象仅保留真值键，并递归精简其对应值
            set(acc, key, compactObject(value));
        }
        return acc;
    }, {});
};

function set(target, key, value) {
    Object.defineProperty(target, key, {
        value,
        writable: true,
        enumerable: true,
        configurable: true,
    });
}
