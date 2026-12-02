// ============================================================================
// 150. 逆波兰表达式求值 - 方法一：栈模拟
//
// 【算法思路】
// 逆波兰表达式（后缀表达式）严格按从左到右的顺序求值，无需括号和优先级判断。
// 遍历 tokens：遇到数字时解析为整数压栈；遇到四则运算符时从栈顶弹出两个操作数，
// 注意先弹出的是右操作数 y，后弹出的是左操作数 x（减法和除法不可交换），计算 x op y 后压回栈中。
// 遍历结束时，栈中唯一剩余的元素即为表达式结果。
//
// 【图示推演】
// 以 tokens = [「4」, 「13」, 「5」, 「/」, 「+」] 为例：
// 1) 「4」 -> stk = [4]
// 2) 「13」-> stk = [4, 13]
// 3) 「5」 -> stk = [4, 13, 5]
// 4) 「/」 -> 弹出 y=5, x=13 -> 13 / 5 = 2 -> stk = [4, 2]
// 5) 「+」 -> 弹出 y=2, x=4  -> 4 + 2 = 6  -> stk = [6] => 返回 6
//
// 【复杂度分析】
// 时间复杂度：O(n)，n 为 tokens 长度，每个 token 仅入栈或触发一次 O(1) 运算。
// 空间复杂度：O(n)，栈中最多存储 O(n) 个操作数。
// ============================================================================

public class Solution {
    public int EvalRPN(string[] tokens) {
        var stack = new Stack<int>();
        foreach (var token in tokens) {
            switch (token) {
                case "+":
                    stack.Push(stack.Pop() + stack.Pop());
                    break;
                // 先弹出的是右操作数，故减法写作 -Pop() + Pop() 等价于 left - right
                case "-":
                    stack.Push(-stack.Pop() + stack.Pop());
                    break;
                case "*":
                    stack.Push(stack.Pop() * stack.Pop());
                    break;
                case "/":
                    // 除法不满足交换律，需先暂存右操作数再做除法
                    var right = stack.Pop();
                    stack.Push(stack.Pop() / right);
                    break;
                default:
                    // 非四则算符分支直接解析整数压栈
                    stack.Push(int.Parse(token));
                    break;
            }
        }
        return stack.Pop();
    }
}
