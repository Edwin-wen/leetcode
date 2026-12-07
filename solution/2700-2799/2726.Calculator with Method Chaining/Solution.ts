// ============================================================================
// 2726. 使用方法链的计算器 - 方法一：状态维护与返回 this
//
// 【题目描述】
// 设计一个类 Calculator 。该类应提供加法、减法、乘法、除法和乘方等数学运算功能。同时，它还应支持连续操作的方法链式调用。Calculator 类的构造函数应接受一个数字作为 result 的初始值。
//
// 你的 Calculator 类应包含以下方法：
//
// - add - 将给定的数字 value 与 result 相加，并返回更新后的 Calculator 对象。
//
// - subtract - 从 result 中减去给定的数字 value ，并返回更新后的 Calculator 对象。
//
// - multiply - 将 result 乘以给定的数字 value ，并返回更新后的 Calculator 对象。
//
// - divide - 将 result 除以给定的数字 value ，并返回更新后的 Calculator 对象。如果传入的值为 0 ，则抛出错误 "Division by zero is not allowed" 。
//
// - power - 计算 result 的幂，指数为给定的数字 value ，并返回更新后的 Calculator 对象。（result = result ^ value ）
//
// - getResult - 返回 result 的值。
//
// 结果与实际结果相差在 10^-5^ 范围内的解被认为是正确的。
//
// 示例 1：
//
// 输入：actions = ["Calculator", "add", "subtract", "getResult"],
// values = [10, 5, 7]
// 输出：8
// 解释：
// new Calculator(10).add(5).subtract(7).getResult() // 10 + 5 - 7 = 8
//
// 示例 2：
//
// 输入：actions = ["Calculator", "multiply", "power", "getResult"],
// values = [2, 5, 2]
// 输出：100
// 解释：
// new Calculator(2).multiply(5).power(2).getResult() // (2 * 5) ^ 2 = 100
//
// 示例 3：
//
// 输入：actions = ["Calculator", "divide", "getResult"],
// values = [20, 0]
// 输出："Division by zero is not allowed"
// 解释：
// new Calculator(20).divide(0).getResult() // 20 / 0
//
// 由于不能除以零，因此应抛出错误。
//
// 提示：
//
// - actions 是一个有效的 JSON 字符串数组
//
// - values 是一个有效的 JSON 字符串数组
//
// - 2 <= actions.length <= 2 * 10^4
//
// - 1 <= values.length <= 2 * 10^4 - 1
//
// - actions[i] 是 "Calculator", "add", "subtract", "multiply", "divide", "power", 和 "getResult" 其中的元素
//
// - 第一个操作总是 "Calculator"
//
// - 最后一个操作总是 "getResult"
//
// 【算法思路】
// 类内部使用私有字段 x 保存当前计算结果，构造函数中将其初始化为传入的 value。
// 加、减、乘、除、乘方方法都在原地更新 this.x 后返回 this 以支持链式调用；除法需先检查除数为 0 并抛出指定错误，getResult 直接返回 this.x。
//
// 【图示推演】
// 以 new Calculator(10).add(5).subtract(7).getResult() 为例：
//   new Calculator(10) -> x = 10
//   .add(5)            -> x = 15, 返回 this
//   .subtract(7)       -> x = 8,  返回 this
//   .getResult()       -> 返回 8
//
// 【复杂度分析】
// 时间复杂度：O(1)，每次算术方法与取值均为常数时间。
// 空间复杂度：O(1)，实例仅维护一个数值状态。
// ============================================================================

class Calculator {
    private x: number;

    constructor(value: number) {
        // 初始化计算器当前结果值
        this.x = value;
    }

    add(value: number): Calculator {
        this.x += value;
        // 返回当前实例 this 以支持方法链式调用
        return this;
    }

    subtract(value: number): Calculator {
        this.x -= value;
        return this;
    }

    multiply(value: number): Calculator {
        this.x *= value;
        return this;
    }

    divide(value: number): Calculator {
        // 除数为 0 时按题意抛出指定异常
        if (value === 0) {
            throw new Error('Division by zero is not allowed');
        }
        this.x /= value;
        return this;
    }

    power(value: number): Calculator {
        this.x **= value;
        return this;
    }

    getResult(): number {
        return this.x;
    }
}
