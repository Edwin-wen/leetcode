// ============================================================================
// 2794. 从两个数组中创建对象 - 方法一：遍历模拟
//
// 【算法思路】
// 同步遍历 keysArr 与 valuesArr，将每个键 keysArr[i] 转换为字符串形式 k。
// 使用 Object.prototype.hasOwnProperty.call(ans, k) 判断对象自身是否已存在该键，若已存在则跳过以保留首次出现的值。
// 否则通过 Object.defineProperty 安全写入键值对（避免 __proto__ 等特殊键污染原型链）。
//
// 【图示推演】
// keysArr = [「1」, 1, false], valuesArr = [4, 5, 6]
// i=0: k = 「1」, 不存在 -> ans[「1」] = 4
// i=1: k = 「1」, 已存在 -> 跳过
// i=2: k = 「false」, 不存在 -> ans[「false」] = 6
// 最终返回 {「1」: 4, 「false」: 6}
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为数组长度。
// ============================================================================

/**
 * @param {Array} keysArr
 * @param {Array} valuesArr
 * @return {Object}
 */
var createObject = function (keysArr, valuesArr) {
    const ans = {};
    for (let i = 0; i < keysArr.length; ++i) {
        // 将当前键转换为字符串
        const k = keysArr[i] + '';
        // 仅检查对象自身属性，若键已存在则跳过以保留首次出现的值
        if (Object.prototype.hasOwnProperty.call(ans, k)) {
            continue;
        }
        set(ans, k, valuesArr[i]);
    }
    return ans;
};

function set(target, key, value) {
    // 使用 defineProperty 写入属性，避免特殊键名触发原型链副作用
    Object.defineProperty(target, key, {
        value,
        writable: true,
        enumerable: true,
        configurable: true,
    });
}
