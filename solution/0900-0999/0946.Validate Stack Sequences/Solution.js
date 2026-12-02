// ============================================================================
// 946. 验证栈序列 - 方法一：栈模拟
// 【算法思路】
// 由于所有元素互不相同，可以用一个辅助栈 stk 模拟入栈和出栈过程，同时用指针 i 指向 popped 中下一个待弹出的元素。
// 按顺序遍历 pushed 将每个元素压栈；每次压栈后循环检查栈顶元素是否等于 popped[i]，若相等则立即出栈并将 i 右移。遍历结束后，若所有元素都被成功弹出（即 i == popped.length），则序列合法。
// 【图示推演】
// 例：pushed = [1,2,3,4,5]，popped = [4,5,3,2,1]
// 依次压入 1,2,3,4 -> 栈顶 4 == popped[0] -> 弹出 4 (i=1)
// 压入 5 -> 栈顶 5 == popped[1] -> 弹出 5 (i=2)
// 继续循环匹配栈顶 3,2,1 全部弹出 -> i == 5 == len(popped)，返回 true。
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素最多入栈、出栈各一次。空间复杂度：O(n)，为辅助栈空间。
// ============================================================================

/**
 * @param {number[]} pushed
 * @param {number[]} popped
 * @return {boolean}
 */
var validateStackSequences = function (pushed, popped) {
    const stk = [];
    let i = 0;
    for (const x of pushed) {
        // 将当前元素压入辅助栈
        stk.push(x);
        // 栈顶元素与 popped[i] 一致时循环出栈
        while (stk.length && stk.at(-1) === popped[i]) {
            stk.pop();
            i++;
        }
    }
    // 检查 popped 是否全部匹配完成
    return i === popped.length;
};
