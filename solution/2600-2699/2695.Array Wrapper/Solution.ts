// ============================================================================
// 2695. 包装数组 - 方法一：重写 valueOf 与 toString
//
// 【算法思路】
// 在 JavaScript 中，对对象使用 + 运算符会隐式调用对象的 valueOf() 方法，而调用 String(obj) 会调用对象的 toString() 方法。
// 在构造函数中保存数组 nums 并预先计算元素总和 s；重写 valueOf() 返回 s，重写 toString() 返回方括号包裹的逗号分隔字符串 `[${this.nums}]`。
//
// 【图示推演】
// 1. obj1 = new ArrayWrapper([1, 2]) -> s = 3；obj2 = new ArrayWrapper([3, 4]) -> s = 7
// 2. obj1 + obj2 -> 触发 obj1.valueOf() + obj2.valueOf() = 3 + 7 = 10
// 3. String(obj1) -> 触发 obj1.toString()，模板字符串隐式逗号连接数组，返回 「[1,2]」
//
// 【复杂度分析】
// - 时间复杂度：构造函数 O(n)，valueOf() 为 O(1)，toString() 为 O(n)。
// - 空间复杂度：O(1)（仅保存输入数组引用与预计算的总和 s）。
// ============================================================================

class ArrayWrapper {
    private nums: number[];
    private s: number;

    constructor(nums: number[]) {
        this.nums = nums;
        // 构造时预先计算数组元素之和，使后续 valueOf 达到 O(1)
        this.s = nums.reduce((a, b) => a + b, 0);
    }

    valueOf() {
        // 重写 valueOf，支持两个实例通过 + 运算符直接求和
        return this.s;
    }

    toString() {
        // 重写 toString，利用数组默认逗号拼接输出方括号格式
        return `[${this.nums}]`;
    }
}

/**
 * const obj1 = new ArrayWrapper([1,2]);
 * const obj2 = new ArrayWrapper([3,4]);
 * obj1 + obj2; // 10
 * String(obj1); // "[1,2]"
 * String(obj2); // "[3,4]"
 */
