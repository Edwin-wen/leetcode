// clang-format off
// ============================================================================
// 946. 验证栈序列 - 方法一：栈模拟
// 【题目描述】
// 给定 pushed 和 popped 两个序列，每个序列中的 值都不重复，只有当它们可能是在最初空栈上进行的推入 push 和弹出 pop 操作序列的结果时，返回 true；否则，返回 false 。
//
// 示例 1：
//
// 输入：pushed = [1,2,3,4,5], popped = [4,5,3,2,1]
// 输出：true
// 解释：我们可以按以下顺序执行：
// push(1), push(2), push(3), push(4), pop() -> 4,
// push(5), pop() -> 5, pop() -> 3, pop() -> 2, pop() -> 1
//
// 示例 2：
//
// 输入：pushed = [1,2,3,4,5], popped = [4,3,5,1,2]
// 输出：false
// 解释：1 不能在 2 之前弹出。
//
// 提示：
//
// - 1 <= pushed.length <= 1000
//
// - 0 <= pushed[i] <= 1000
//
// - pushed 的所有元素 互不相同
//
// - popped.length == pushed.length
//
// - popped 是 pushed 的一个排列
//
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
// clang-format on

class Solution {
public:
    bool validateStackSequences(vector<int>& pushed, vector<int>& popped) {
        stack<int> stk;
        int i = 0;
        for (int x : pushed) {
            // 按 pushed 顺序将当前元素压入辅助栈
            stk.push(x);
            // 栈顶与 popped[i] 匹配时循环弹出并右移指针 i
            while (stk.size() && stk.top() == popped[i]) {
                stk.pop();
                ++i;
            }
        }
        // 若所有元素均按序弹出则合法
        return i == popped.size();
    }
};