// ============================================================================
// 2628. 完全相等的 JSON 对象 - 方法一：递归深度比较
// 【题目描述】
// 给定两个对象 o1 和 o2 ，请你检查它们是否 完全相等 。
//
// 对于两个 完全相等 的对象，必须满足以下条件：
//
// - 如果两个值都是原始类型，它们通过了 === 等式检查，则认为这两个值是 完全相等 的。
//
// - 如果两个值都是数组，在它们具有相同元素且顺序相同，并且每个元素在这些条件下也 完全相等 时，认为这两个值是 完全相等 的。
//
// - 如果两个值都是对象，在它们具有相同键，并且每个键关联的值在这些条件下也 完全相等 时，认为这两个值是 完全相等 的。
//
// 你可以假设这两个对象都是 JSON.parse 的输出。换句话说，它们是有效的 JSON 。
//
// 请你在不使用 lodash 的 _.isEqual() 函数的前提下解决这个问题。
//
// 示例 1：
//
// 输入：o1 = {"x":1,"y":2}, o2 = {"x":1,"y":2}
// 输出：true
// 输入：键和值完全匹配。
//
// 示例 2：
//
// 输入：o1 = {"y":2,"x":1}, o2 = {"x":1,"y":2}
// 输出：true
// 解释：尽管键的顺序不同，但它们仍然完全匹配。
//
// 示例 3：
//
// 输入：o1 = {"x":null,"L":[1,2,3]}, o2 = {"x":null,"L":["1","2","3"]}
// 输出：false
// 解释：数字数组不同于字符串数组。
//
// 示例 4：
//
// 输入：o1 = true, o2 = false
// 输出：false
// 解释：true !== false
//
// 提示：
//
// - 1 <= JSON.stringify(o1).length <= 10^5
//
// - 1 <= JSON.stringify(o2).length <= 10^5
//
// - maxNestingDepth <= 1000
//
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
