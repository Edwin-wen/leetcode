// ============================================================================
// 2726. 使用方法链的计算器 - 方法一：状态维护与返回 this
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
