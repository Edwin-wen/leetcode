// ============================================================================
// 2649. 嵌套数组生成器 - 方法一：递归生成器（yield*）
// 【题目描述】
// 现给定一个整数的 多维数组 ，请你返回一个生成器对象，按照 中序遍历 的顺序逐个生成整数。
//
// 多维数组 是一个递归数据结构，包含整数和其他 多维数组。
//
// 中序遍历 是从左到右遍历每个数组，在遇到任何整数时生成它，遇到任何数组时递归应用 中序遍历 。
//
// 示例 1：
//
// 输入：arr = [[[6]],[1,3],[]]
// 输出：[6,1,3]
// 解释：
// const generator = inorderTraversal(arr);
// generator.next().value; // 6
// generator.next().value; // 1
// generator.next().value; // 3
// generator.next().done; // true
//
// 示例 2：
//
// 输入：arr = []
// 输出：[]
// 解释：输入的多维数组没有任何参数，所以生成器不需要生成任何值。
//
// 提示：
//
// - 0 <= arr.flat().length <= 10^5
//
// - 0 <= arr.flat()[i] <= 10^5
//
// - maxNestingDepth <= 10^5
//
// 【算法思路】
// 使用生成器函数按从左到右的顺序惰性遍历多维数组 arr。
// 对当前元素 e：若 Array.isArray(e) 为真，则通过 yield* inorderTraversal(e) 将控制权委托给子生成器递归产出；
// 否则 e 为整数，直接 yield e 产出即可，避免一次性扁平化占用额外内存。
// 【图示推演】
// arr = [[[6]], [1, 3], []]：
//   遇到 [[6]] -> yield* 递归深入 -> 遇到 [6] -> yield 6
//   遇到 [1, 3] -> yield* 依次产出 1, 3
//   遇到 [] -> 空数组直接跳过 -> 生成器结束 (done: true)
// 【复杂度分析】
// 时间复杂度：O(N + D)，其中 N 为整数总数，D 为嵌套子数组总数。
// 空间复杂度：O(H)，其中 H 为最大嵌套深度（递归调用栈）。
// ============================================================================

type MultidimensionalArray = (MultidimensionalArray | number)[];

function* inorderTraversal(arr: MultidimensionalArray): Generator<number, void, unknown> {
    // 按从左到右顺序遍历当前层元素
    for (const e of arr) {
        if (Array.isArray(e)) {
            // 遇到子数组时通过 yield* 委托给递归子生成器
            yield* inorderTraversal(e);
        } else {
            // 遇到整数时直接惰性产出
            yield e;
        }
    }
}

/**
 * const gen = inorderTraversal([1, [2, 3]]);
 * gen.next().value; // 1
 * gen.next().value; // 2
 * gen.next().value; // 3
 */
