// ============================================================================
// 2628. 完全相等的 JSON 对象 - 方法一：递归深度比较
// 【算法思路】
// 按 JSON 值的类型分情况递归判断：若 o1 为 null 或原始类型，直接使用严格相等 === 比较。
// 若两者均为对象，则先校验 typeof 与 Array.isArray 是否一致（防止数组与普通对象混淆）；数组按长度与下标逐项递归比较，普通对象按 Object.keys 数量与每个键对应的值逐项递归比较。
// 【图示推演】
// 以 o1 = {y: 2, x: [1]}, o2 = {x: [1], y: 2} 为例：
//   顶层: 均为非数组对象，键数均为 2
//   键 y: 递归 areDeeplyEqual(2, 2) → 原始类型 2 === 2 → true
//   键 x: 递归 areDeeplyEqual([1], [1]) → 均为数组且长度 1 → 比较 1 === 1 → true
//   全部匹配，返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，n 为两个 JSON 结构中的节点总数，每个节点至多访问一次。
// 空间复杂度：O(d)，d 为 JSON 对象的最大嵌套深度，用于递归调用栈。
// ============================================================================

function areDeeplyEqual(o1: any, o2: any): boolean {
    // 处理 null 或原始类型，直接用严格相等判断
    if (o1 === null || typeof o1 !== 'object') {
        return o1 === o2;
    }
    if (typeof o1 !== typeof o2) {
        return false;
    }
    // 区分数组与普通对象，两者类型不一致直接返回 false
    if (Array.isArray(o1) !== Array.isArray(o2)) {
        return false;
    }
    if (Array.isArray(o1)) {
        if (o1.length !== o2.length) {
            return false;
        }
        // 数组按相同下标逐一递归校验元素是否完全相等
        for (let i = 0; i < o1.length; i++) {
            if (!areDeeplyEqual(o1[i], o2[i])) {
                return false;
            }
        }
        return true;
    } else {
        const keys1 = Object.keys(o1);
        const keys2 = Object.keys(o2);
        // 普通对象先比较键数量，再按键逐一递归校验对应值
        if (keys1.length !== keys2.length) {
            return false;
        }
        for (const key of keys1) {
            if (!areDeeplyEqual(o1[key], o2[key])) {
                return false;
            }
        }
        return true;
    }
}
