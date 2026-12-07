// ============================================================================
// 2797. 带有占位符的部分函数 - 方法一：双指针替换与拼接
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
