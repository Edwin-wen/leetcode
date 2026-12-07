// ============================================================================
// 2648. 生成斐波那契数列 - 方法一：生成器迭代
// 【题目描述】
// 请你编写一个生成器函数，并返回一个可以生成 斐波那契数列 的生成器对象。
//
// 斐波那契数列 的递推公式为 X_n = X_n-1 + X_n-2 。
//
// 这个数列的前几个数字是 0, 1, 1, 2, 3, 5, 8, 13 。
//
// 示例 1：
//
// 输入：callCount = 5
// 输出：[0,1,1,2,3]
// 解释：
// const gen = fibGenerator();
// gen.next().value; // 0
// gen.next().value; // 1
// gen.next().value; // 1
// gen.next().value; // 2
// gen.next().value; // 3
//
// 示例 2：
//
// 输入：callCount = 0
// 输出：[]
// 解释：gen.next() 永远不会被调用，所以什么也不会输出
//
// 提示：
//
// - 0 <= callCount <= 50
//
// 【算法思路】
// 使用 JavaScript/TypeScript 生成器函数 function* 惰性产生无限斐波那契数列。
// 维护相邻两项 a = 0、b = 1，在无限循环中每次 yield a 产出当前项，并通过解构赋值 [a, b] = [b, a + b] 滚动更新到下一项。
// 【图示推演】
// const gen = fibGenerator()：
//   初始 a=0, b=1 -> next() 产出 0，滚动为 a=1, b=1
//   第 2 次 next() -> 产出 1，滚动为 a=1, b=2
//   第 3 次 next() -> 产出 1，滚动为 a=2, b=3
// 【复杂度分析】
// 时间复杂度：O(1)，每次调用 next() 仅执行常数次加法与赋值。
// 空间复杂度：O(1)，仅维护两个状态变量。
// ============================================================================

function* fibGenerator(): Generator<number, any, number> {
    let a = 0;
    let b = 1;
    while (true) {
        // 惰性产出当前斐波那契数 a
        yield a;
        // 滚动更新相邻两项 (a, b) -> (b, a + b)
        [a, b] = [b, a + b];
    }
}

/**
 * const gen = fibGenerator();
 * gen.next().value; // 0
 * gen.next().value; // 1
 */
