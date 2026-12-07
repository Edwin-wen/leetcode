// ============================================================================
// 2618. 检查是否是类的对象实例 - 方法一：原型链遍历
// 【算法思路】
// 直接用 instanceof 无法正确处理基本类型（如 5 与 Number）以及非法构造函数（null/undefined）。
// 因此先过滤掉 classFunction 为 null 或 undefined 的情况，再循环调用 Object.getPrototypeOf(obj) 沿原型链向上回溯。
// Object.getPrototypeOf 会对基本类型自动装箱，若某层原型严格等于 classFunction.prototype 则返回 true，走到尽头仍未匹配则返回 false。
// 【图示推演】
// checkIfInstanceOf(new Dog(), Animal)：
//   obj = new Dog()   -> proto = Dog.prototype    (!== Animal.prototype)
//   obj = Dog.proto   -> proto = Animal.prototype (=== Animal.prototype) -> 返回 true
// checkIfInstanceOf(5, Number)：
//   Object.getPrototypeOf(5) 自动装箱得 Number.prototype -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(h)，其中 h 为原型链深度。
// 空间复杂度：O(1)。
// ============================================================================

function checkIfInstanceOf(obj: any, classFunction: any): boolean {
    // 排除非法构造函数 null 或 undefined
    if (classFunction === null || classFunction === undefined) {
        return false;
    }
    while (obj !== null && obj !== undefined) {
        // 获取当前对象（含基本类型自动装箱）的原型
        const proto = Object.getPrototypeOf(obj);
        // 若原型匹配目标类的 prototype 则返回 true，否则继续沿原型链上溯
        if (proto === classFunction.prototype) {
            return true;
        }
        obj = proto;
    }
    return false;
}

/**
 * checkIfInstanceOf(new Date(), Date); // true
 */
