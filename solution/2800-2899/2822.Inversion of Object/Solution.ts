// ============================================================================
// 2822. 对象反转 - 方法一：遍历模拟 + 安全属性读写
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
