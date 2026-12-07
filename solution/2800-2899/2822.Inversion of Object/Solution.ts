// ============================================================================
// 2822. 对象反转 - 方法一：遍历模拟 + 安全属性读写
//
// 【题目描述】
// 给定一个对象 obj，返回一个反转的对象 invertedObj。
//
// invertedObj 应该以 obj 的键作为值，以 obj 的值作为键。题目保证 obj 中的值仅为字符串。该函数应该处理重复值，也就是说，如果在 obj 中有多个具有相同值的键，那么 invertedObj 应该将该值映射到一个包含所有相应键的数组中。
//
// 示例 1：
//
// 输入：obj = {"a": "1", "b": "2", "c": "3", "d": "4"}
// 输出：invertedObj = {"1": "a", "2": "b", "3": "c", "4": "d"}
// 解释：obj 中的键变成 invertedObj 中的值，而 obj 中的值变成 invertedObj 中的键。
//
// 示例 2：
//
// 输入：obj = {"a": "1", "b": "2", "c": "2", "d": "4"}
// 输出：invertedObj = {"1": "a", "2": ["b", "c"], "4": "d"}
// 解释：在 obj 中有两个具有相同值的键，invertedObj 将该值映射到一个包含所有对应键的数组中。
//
// 示例 3：
//
// 输入：obj = ["1", "2", "3", "4"]
// 输出：invertedObj = {"1": "0", "2": "1", "3": "2", "4": "3"}
// 解释：数组也是对象，因此数组已经转换为一个对象，obj 中的键（索引）变成了 invertedObj 中的值，而 obj 中的值变成了 invertedObj 中的键。
//
// 提示：
//
// - obj 是一个有效的 JSON 对象
//
// - typeof obj[key] === "string"
//
// - 2 <= JSON.stringify(obj).length <= 10**5
//
// 【算法思路】
// 遍历 Object.keys(obj) 获取原对象的所有自有键 key 及其对应值 val。
// 若结果对象 ans 自身尚不存在键 val，则直接写入 { val: key }。
// 若 ans 自身已存在键 val：若原值已是数组则追加 key，否则将其升级为 [prev, key]；使用 Object.defineProperty 避免 __proto__ 等特殊键名触发原型链副作用。
//
// 【图示推演】
// obj = {「a」: 「1」, 「b」: 「2」, 「c」: 「2」}
// key='a', val='1': ans 无 '1' -> ans['1'] = 'a'
// key='b', val='2': ans 无 '2' -> ans['2'] = 'b'
// key='c', val='2': ans['2']='b' 非数组 -> 升级为 ['b', 'c']
// 最终返回 {「1」: 「a」, 「2」: [「b」, 「c」]}
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为对象键值对数量。
// ============================================================================

function invertObject(obj: Record<any, any>): Record<any, any> {
    const ans: Record<any, any> = {};
    for (const key of Object.keys(obj)) {
        const val = own(obj, key);
        // 仅检查 ans 自身属性，判断当前值 val 是否已作为键出现过
        if (Object.prototype.hasOwnProperty.call(ans, val)) {
            const prev = own(ans, val);
            if (Array.isArray(prev)) {
                prev.push(key);
            } else {
                // 重复出现第二个原键时，将标量值升级为数组
                set(ans, val, [prev, key]);
            }
        } else {
            set(ans, val, key);
        }
    }
    return ans;
}

function own(target: object, key: PropertyKey) {
    return Object.getOwnPropertyDescriptor(target, key)?.value;
}

function set(target: object, key: PropertyKey, value: any) {
    // 使用 defineProperty 安全写入属性，避免特殊键名污染原型链
    Object.defineProperty(target, key, {
        value,
        writable: true,
        enumerable: true,
        configurable: true,
    });
}
