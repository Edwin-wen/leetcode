// ============================================================================
// 227. 基本计算器 II - 方法一：栈
//
// 【算法思路】
// 表达式不含括号，但包含加减乘除四种优先级不同的运算。为了消除优先级差异，可以将整个表达式改写为若干个带正负号的数值项之和。
// 使用变量 sign 记录当前数字前的运算符（初始为 「+」）。每次读完一个完整的整数 v（遇到新运算符或抵达字符串末尾时），依据 sign 决定动作：加减直接将 +v 或 -v 压栈延迟求值；乘除则立即弹出栈顶与 v 运算后再压回栈中。遍历结束后，栈内所有元素之和即为最终结果。
//
// 【图示推演】
// 以 s = 「3+5/2」 为例（初始 sign=「+」, stk=[]）：
//   读完 3 遇「+」: sign=「+」-> stk=[3],       更新 sign=「+」
//   读完 5 遇「/」: sign=「+」-> stk=[3, 5],    更新 sign=「/」
//   读完 2 至末尾 : sign=「/」-> 弹出 5/2=2 -> stk=[3, 2]
//   最终对栈求和  : 3 + 2 = 5。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串长度，单次线性扫描加末尾求和。
// 空间复杂度：O(n)，栈中最多保存与数字个数同阶的中间项。
//
// 【语言实现说明】
// C# 版本在末尾追加哨兵 「+」 触发最后一次结算，并在栈中存储 (Op, Number) 二元组；在遇到低优先级运算符时顺带将栈内最多 2 个加减项合并。
// ============================================================================

struct Element {
    public char Op;
    public int Number;
    public Element(char op, int number) {
        Op = op;
        Number = number;
    }
}

public class Solution {
    public int Calculate(string s) {
        var stack = new Stack<Element>();
        var readingNumber = false;
        var number = 0;
        var op = '+';
        // 在原字符串末尾拼接一个哨兵「+」，确保最后一个数字也能触发结算
        foreach (var ch in ((IEnumerable<char>)s).Concat(Enumerable.Repeat('+', 1))) {
            if (ch >= '0' && ch <= '9') {
                if (!readingNumber) {
                    readingNumber = true;
                    number = 0;
                }
                number = (number * 10) + (ch - '0');
            }
            else if (ch != ' ') {
                readingNumber = false;
                if (op == '+' || op == '-') {
                    // 栈中仅保留未完成的加减两项，遇到新加减号时先行归约前两项
                    if (stack.Count == 2) {
                        var prev = stack.Pop();
                        var first = stack.Pop();
                        if (prev.Op == '+') {
                            stack.Push(new Element(first.Op, first.Number + prev.Number));
                        }
                        else { // '-'
                            stack.Push(new Element(first.Op, first.Number - prev.Number));
                        }
                    }
                    stack.Push(new Element(op, number));
                }
                else {
                    // 遇到乘除运算符时直接弹出栈顶数值立即计算并压回
                    var prev = stack.Pop();
                    if (op == '*') {
                        stack.Push(new Element(prev.Op, prev.Number * number));
                    }
                    else { // '/'
                        stack.Push(new Element(prev.Op, prev.Number / number));
                    }
                }
                op = ch; 
            }
        }
        
        // 所有字符处理完毕后，若栈内仍有两项则完成最后一次加减合并
        if (stack.Count == 2) {
            var second = stack.Pop();
            var first = stack.Pop();
            if (second.Op == '+') {
                stack.Push(new Element(first.Op, first.Number + second.Number));
            }
            else { // '-'
                stack.Push(new Element(first.Op, first.Number - second.Number));
            }
        }
        
        return stack.Peek().Number;
    }
}
