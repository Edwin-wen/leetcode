// clang-format off
// ============================================================================
// 1106. 解析布尔表达式 - 方法一：栈归约求值
// 【题目描述】
// 布尔表达式 是计算结果不是 true 就是 false 的表达式。有效的表达式需遵循以下约定：
//
// - 't'，运算结果为 true
//
// - 'f'，运算结果为 false
//
// - '!(subExpr)'，运算过程为对内部表达式 subExpr 进行 逻辑非（NOT）运算
//
// - '&(subExpr_1, subExpr_2, ..., subExpr_n)'，运算过程为对 2 个或以上内部表达式 subExpr_1, subExpr_2, ..., subExpr_n 进行 逻辑与（AND）运算
//
// - '|(subExpr_1, subExpr_2, ..., subExpr_n)'，运算过程为对 2 个或以上内部表达式 subExpr_1, subExpr_2, ..., subExpr_n 进行 逻辑或（OR）运算
//
// 给你一个以字符串形式表述的 布尔表达式 expression，返回该式的运算结果。
//
// 题目测试用例所给出的表达式均为有效的布尔表达式，遵循上述约定。
//
// 示例 1：
//
// 输入：expression = "&(|(f))"
// 输出：false
// 解释：
// 首先，计算 |(f) --> f ，表达式变为 "&(f)" 。
// 接着，计算 &(f) --> f ，表达式变为 "f" 。
// 最后，返回 false 。
//
// 示例 2：
//
// 输入：expression = "|(f,f,f,t)"
// 输出：true
// 解释：计算 (false OR false OR false OR true) ，结果为 true 。
//
// 示例 3：
//
// 输入：expression = "!(&(f,t))"
// 输出：true
// 解释：
// 首先，计算 &(f,t) --> (false AND true) --> false --> f ，表达式变为 "!(f)" 。
// 接着，计算 !(f) --> NOT false --> true ，返回 true 。
//
// 提示：
//
// - 1 <= expression.length <= 2 * 10^4
//
// - expression[i] 为 '('、')'、'&'、'|'、'!'、't'、'f' 和 ',' 之一
//
// 【算法思路】
// 从左到右扫描表达式，忽略 '(' 和 ','，将布尔值 't'/'f' 以及运算符 '!'/'&'/'|' 压入栈中。
// 每当遇到 ')' 时，不断弹出栈顶的 't'/'f' 并统计两者的数量 t 和 f，直到弹出对应的运算符 op，随后根据 op 的语义归约出单个 't' 或 'f' 重新入栈。
// 扫描完成后，栈中仅剩唯一字符，即整个布尔表达式的求值结果。
// 【图示推演】
// 以 expression = 「!(&(f,t))」 为例：
//   扫描至第一个 ')': 栈为 [!, &, f, t]
//   遇 ')': 弹出 t,f (t=1, f=1), 弹算子 '&' -> f>0 得 'f' 入栈 -> 栈为 [!, f]
//   遇 ')': 弹出 f (t=0, f=1), 弹算子 '!' -> f>0 得 't' 入栈 -> 栈为 [t] -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，每个字符最多入栈、出栈各一次；空间复杂度：O(n)，栈空间。
// ============================================================================
// clang-format on

class Solution {
    public boolean parseBoolExpr(String expression) {
        Deque<Character> stk = new ArrayDeque<>();
        for (char c : expression.toCharArray()) {
            if (c != '(' && c != ')' && c != ',') {
                // 将布尔常量和运算符压入栈中
                stk.push(c);
            } else if (c == ')') {
                int t = 0, f = 0;
                // 遇右括号时依次弹出子表达式的布尔值并计数
                while (stk.peek() == 't' || stk.peek() == 'f') {
                    t += stk.peek() == 't' ? 1 : 0;
                    f += stk.peek() == 'f' ? 1 : 0;
                    stk.pop();
                }
                char op = stk.pop();
                c = 'f';
                // 按 !、&、| 的逻辑规则归约出当前括号结果并重新入栈
                if ((op == '!' && f > 0) || (op == '&' && f == 0) || (op == '|' && t > 0)) {
                    c = 't';
                }
                stk.push(c);
            }
        }
        return stk.peek() == 't';
    }
}