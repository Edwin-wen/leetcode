// ============================================================================
// 2797. 带有占位符的部分函数 - 方法一：双指针替换与拼接
//
// 【题目描述】
// 给定函数 fn 和数组 args，返回一个函数 partialFn。
//
// args 中的占位符 "_" 需要用 restArgs 中索引从 0 开始的值替换。 restArgs 中剩余的值则添加到 args 的末尾。
//
// partialFn 应该返回 fn 的结果。fn 应该使用修改后的 args 的元素作为单独的参数调用。
//
// 示例 1：
//
// 输入：fn = (...args) => args, args = [2,4,6], restArgs = [8,10]
// 输出：[2,4,6,8,10]
// 解释：
// const partialFn = partial(fn, args)
// const result = partialFn(...restArgs)
// console.log(result) // [2,4,6,8,10]
//
// args 中没有占位符 "_"，因此 restArgs 只是添加到 args 的末尾。然后将 args 的元素作为单独的参数传递给 fn，fn 返回传递的参数作为数组。
//
// 示例 2：
//
// 输入：fn = (...args) => args, args = [1,2,"_",4,"_",6], restArgs = [3,5]
// 输出：[1,2,3,4,5,6]
// 解释：
// const partialFn = partial(fn, args)
// const result = partialFn(...restArgs)
// console.log(result) // [1,2,3,4,5,6]
//
// 占位符 "_" 被 restArgs 中的值替换。然后将 args 的元素作为单独的参数传递给 fn，fn 返回传递的参数作为数组。
//
// 示例 3：
//
// 输入：fn = (a, b, c) => b + a - c, args = ["_", 5], restArgs = [5, 20]
// 输出：-10
// 解释：
// const partialFn = partial(fn, args)
// const result = partialFn(...restArgs)
// console.log(result) // -10
//
// 占位符 "_" 被替换为 5，并将 20 添加到 args 的末尾。然后将 args 的元素作为单独的参数传递给 fn，fn 返回 -10（5 + 5 - 20）。
//
// 提示：
//
// - fn 是一个函数
//
// - args 和 restArgs 都是有效的 JSON 数组
//
// - 1 <= args.length <= 5 * 10^4
//
// - 1 <= restArgs.length <= 5 * 10^4
//
// - 0 <= number of placeholders <= restArgs.length
//
// 【算法思路】
// 返回一个接收剩余参数 ...restArgs 的闭包函数，维护指向 restArgs 的指针 i。
// 遍历预填参数数组 args，每遇到占位符 '_' 就用 restArgs[i++] 原地替换。
// 遍历结束后，将 restArgs 中尚未消耗的剩余元素依次追加到 args 末尾，最后调用原函数 fn 返回结果。
//
// 【图示推演】
// args = [1, 2, '_', 4, '_', 6], restArgs = [3, 5, 7]
// 扫描 args: j=2 遇到 '_' -> 替换为 restArgs[0]=3 (i=1)
//           j=4 遇到 '_' -> 替换为 restArgs[1]=5 (i=2)
// 追加剩余 restArgs[2]=7 -> args = [1, 2, 3, 4, 5, 6, 7]
// 调用 fn(1, 2, 3, 4, 5, 6, 7) 返回结果
//
// 【复杂度分析】
// 时间复杂度 O(n + m)，空间复杂度 O(1)（原地修改 args，不计调用栈），其中 n, m 分别为 args 与 restArgs 的长度。
// ============================================================================

/**
 * @param {Function} fn
 * @param {Array} args
 * @return {Function}
 */
var partial = function (fn, args) {
    return function (...restArgs) {
        let i = 0;
        for (let j = 0; j < args.length; ++j) {
            // 遇到占位符时按顺序用 restArgs 中的参数替换
            if (args[j] === '_') {
                args[j] = restArgs[i++];
            }
        }
        // 将 restArgs 中多余的参数追加到 args 末尾
        while (i < restArgs.length) {
            args.push(restArgs[i++]);
        }
        // 以合并后的参数列表调用原函数 fn
        return fn.apply(this, args);
    };
};
