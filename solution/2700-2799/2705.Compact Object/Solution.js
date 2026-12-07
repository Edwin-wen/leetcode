// ============================================================================
// 2705. 精简对象 - 方法一：递归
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
