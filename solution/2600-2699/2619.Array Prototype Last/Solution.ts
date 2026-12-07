// ============================================================================
// 2619. 数组原型对象的最后一个元素 - 方法一：原型扩展
// 【算法思路】
// 在 TypeScript 中先通过 declare global 扩展全局 Array<T> 接口的类型定义，再在 Array.prototype 上挂载 last 方法。
// 方法内部通过 this.length 判断数组是否为空：非空时调用 this.at(-1) 直接读取最后一个元素，为空时按题意返回 -1。
// 【图示推演】
// nums = [null, {}, 3]：
//   this.length = 3 (非空) -> this.at(-1) 返回 3
// nums = []：
//   this.length = 0 (为空) -> 返回约定值 -1
// 【复杂度分析】
// 时间复杂度：O(1)。
// 空间复杂度：O(1)。
// ============================================================================

declare global {
    // 扩展全局 Array 接口的 TypeScript 类型声明
    interface Array<T> {
        last(): T | -1;
    }
}

// 在 Array.prototype 上定义 last 方法供所有数组实例调用
Array.prototype.last = function () {
    // 非空时返回末尾元素 this.at(-1)，空数组返回 -1
    return this.length ? this.at(-1) : -1;
};

/**
 * const arr = [1, 2, 3];
 * arr.last(); // 3
 */

export {};
