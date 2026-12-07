// ============================================================================
// 2618. 检查是否是类的对象实例 - 方法一：原型链遍历
// 【题目描述】
// 请你编写一个函数，检查给定的值是否是给定类或超类的实例。
//
// 可以传递给函数的数据类型没有限制。例如，值或类可能是 undefined 。
//
// 示例 1：
//
// 输入：func = () => checkIfInstance(new Date(), Date)
// 输出：true
// 解释：根据定义，Date 构造函数返回的对象是 Date 的一个实例。
//
// 示例 2：
//
// 输入：func = () => { class Animal {}; class Dog extends Animal {}; return checkIfInstance(new Dog(), Animal); }
// 输出：true
// 解释：
// class Animal {};
// class Dog extends Animal {};
// checkIfInstanceOf(new Dog(), Animal); // true
//
// Dog 是 Animal 的子类。因此，Dog 对象同时是 Dog 和 Animal 的实例。
//
// 示例 3：
//
// 输入：func = () => checkIfInstance(Date, Date)
// 输出：false
// 解释：日期的构造函数在逻辑上不能是其自身的实例。
//
// 示例 4：
//
// 输入：func = () => checkIfInstance(5, Number)
// 输出：true
// 解释：5 是一个 Number。注意，"instanceof" 关键字将返回 false。
//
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
