// ============================================================================
// 2803. 阶乘生成器 - 方法一：生成器迭代
//
// 【题目描述】
// 编写一个生成器函数，该函数以一个整数 n 作为参数，并返回一个生成器对象，该生成器对象可以生成 阶乘序列 。
//
// 阶乘序列 的定义如下：n! = n * (n-1) * (n-2) * ... * 2 * 1 。
//
// 0 的阶乘被定义为 1。
//
// 示例 1：
//
// 输入：n = 5
// 输出：[1,2,6,24,120]
// 解释：
// const gen = factorial(5)
// gen.next().value // 1
// gen.next().value // 2
// gen.next().value // 6
// gen.next().value // 24
// gen.next().value // 120
//
// 示例 2：
//
// 输入：n = 2
// 输出：[1,2]
// 解释：
// const gen = factorial(2)
// gen.next().value // 1
// gen.next().value // 2
//
// 示例 3：
//
// 输入：n = 0
// 输出：[1]
// 解释：
// const gen = factorial(0)
// gen.next().value // 1
//
// 提示：
//
// - 0 <= n <= 18
//
// 【算法思路】
// 使用 TypeScript 生成器函数 function* 按需产出阶乘序列，避免预先计算并存储全部结果。
// 特判 n === 0 时直接 yield 1（即 0! = 1）。
// 当 n >= 1 时，维护累积乘积 ans = 1，循环 i 从 1 到 n，每步令 ans *= i 并 yield ans。
//
// 【图示推演】
// n = 5:
// i=1: ans = 1*1 = 1   -> yield 1
// i=2: ans = 1*2 = 2   -> yield 2
// i=3: ans = 2*3 = 6   -> yield 6
// i=4: ans = 6*4 = 24  -> yield 24
// i=5: ans = 24*5 = 120 -> yield 120
//
// 【复杂度分析】
// 时间复杂度 O(n)（单次 next() 为 O(1)），空间复杂度 O(1)。
// ============================================================================

function* factorial(n: number): Generator<number> {
    // 特判 n 为 0 的情况，产出 0! = 1
    if (n === 0) {
        yield 1;
    }
    let ans = 1;
    for (let i = 1; i <= n; ++i) {
        // 累乘得到 i 的阶乘
        ans *= i;
        // 按需产出当前阶乘值
        yield ans;
    }
}

/**
 * const gen = factorial(2);
 * gen.next().value; // 1
 * gen.next().value; // 2
 */
