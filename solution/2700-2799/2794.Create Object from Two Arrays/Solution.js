// ============================================================================
// 2794. 从两个数组中创建对象 - 方法一：遍历模拟
//
// 【题目描述】
// 给定两个数组 keysArr 和 valuesArr，返回一个新的对象 obj。obj 中的每个键值对都来自 keysArr[i] 和 valuesArr[i]。
//
// 如果前面的索引中存在重复的键，则应该跳过该键值对。换句话说，只有第一次出现的键会被添加到对象中。
//
// 如果键不是字符串，则应通过调用 String() 方法将其转换为字符串。
//
// 示例 1：
//
// 输入：keysArr = ["a", "b", "c"], valuesArr = [1, 2, 3]
// 输出：{"a": 1, "b": 2, "c": 3}
// 解释：键 "a"、"b" 和 "c" 分别与值 1、2 和 3 配对。
//
// 示例 2：
//
// 输入：keysArr = ["1", 1, false], valuesArr = [4, 5, 6]
// 输出：{"1": 4, "false": 6}
// 解释：首先，将 arr1 中的所有元素转换为字符串。我们可以看到有两个 "1" 的出现。使用第一次出现 "1" 的关联值：4。
//
// 示例 3：
//
// 输入：keysArr = [], valuesArr = []
// 输出：{}
// 解释：没有键，因此返回一个空对象。
//
// 提示：
//
// - keysArr 和 valuesArr 都是有效的 JSON 数组
//
// - 2 <= JSON.stringify(keysArr).length, JSON.stringify(valuesArr).length <= 5 * 10^5
//
// - keysArr.length === valuesArr.length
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
