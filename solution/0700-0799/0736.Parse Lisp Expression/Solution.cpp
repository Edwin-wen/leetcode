// clang-format off
// ============================================================================
// 736. Lisp 语法解析 - 方法一：递归下降 + 变量作用域栈
//
// 【题目描述】
// 给你一个类似 Lisp 语句的字符串表达式 expression，求出其计算结果。
//
// 表达式语法如下所示:
//
// - 表达式可以为整数，let 表达式，add 表达式，mult 表达式，或赋值的变量。表达式的结果总是一个整数。
//
// - (整数可以是正整数、负整数、0)
//
// - let 表达式采用 "(let v_1 e_1 v_2 e_2 ... v_n e_n expr)" 的形式，其中 let 总是以字符串 "let"来表示，接下来会跟随一对或多对交替的变量和表达式，也就是说，第一个变量 v_1被分配为表达式 e_1 的值，第二个变量 v_2 被分配为表达式 e_2 的值，依次类推；最终 let 表达式的值为 expr表达式的值。
//
// - add 表达式表示为 "(add e_1 e_2)" ，其中 add 总是以字符串 "add" 来表示，该表达式总是包含两个表达式 e_1、e_2 ，最终结果是 e_1 表达式的值与 e_2 表达式的值之 和 。
//
// - mult 表达式表示为 "(mult e_1 e_2)" ，其中 mult 总是以字符串 "mult" 表示，该表达式总是包含两个表达式 e_1、e_2，最终结果是 e_1 表达式的值与 e_2 表达式的值之 积 。
//
// - 在该题目中，变量名以小写字符开始，之后跟随 0 个或多个小写字符或数字。为了方便，"add" ，"let" ，"mult" 会被定义为 "关键字" ，不会用作变量名。
//
// - 最后，要说一下作用域的概念。计算变量名所对应的表达式时，在计算上下文中，首先检查最内层作用域（按括号计），然后按顺序依次检查外部作用域。测试用例中每一个表达式都是合法的。有关作用域的更多详细信息，请参阅示例。
//
// 示例 1：
//
// 输入：expression = "(let x 2 (mult x (let x 3 y 4 (add x y))))"
// 输出：14
// 解释：
// 计算表达式 (add x y), 在检查变量 x 值时，
// 在变量的上下文中由最内层作用域依次向外检查。
// 首先找到 x = 3, 所以此处的 x 值是 3 。
//
// 示例 2：
//
// 输入：expression = "(let x 3 x 2 x)"
// 输出：2
// 解释：let 语句中的赋值运算按顺序处理即可。
//
// 示例 3：
//
// 输入：expression = "(let x 1 y 2 x (add x y) (add x y))"
// 输出：5
// 解释：
// 第一个 (add x y) 计算结果是 3，并且将此值赋给了 x 。
// 第二个 (add x y) 计算结果是 3 + 2 = 5 。
//
// 提示：
//
// - 1 <= expression.length <= 2000
//
// - exprssion 中不含前导和尾随空格
//
// - expressoin 中的不同部分（token）之间用单个空格进行分隔
//
// - 答案和所有中间计算结果都符合 32-bit 整数范围
//
// - 测试用例中的表达式均为合法的且最终结果为整数
//
// 【算法思路】
// 使用全局或闭包游标 i 顺序扫描表达式字符串，并通过哈希表 scope 为每个变量名维护一个值栈，从而自然实现内层 let 覆盖外层、退出作用域后恢复外层值。
// 递归函数 eval() 每次解析一个完整子表达式：
// 1. 若首字符不是 '('，则根据首字符是否为小写字母判断是变量求值（取 scope[var] 栈顶）还是整数解析。
// 2. 若为 '(let ...)'，循环读取变量名 var：若紧跟 ')' 说明已到达末尾求值表达式（单变量名），直接取值；否则绑定 scope[var].push(eval()) 并记入局部列表 vars；当下一项不再以小写字母开头时说明是结尾表达式（整数或括号表达式），调用 eval() 得出返回值。最后把 vars 中所有变量弹栈以撤回本层作用域。
// 3. 若为 '(add e1 e2)' 或 '(mult e1 e2)'，递归求得两个子表达式的值并相加或相乘，最后跳过右括号 ')'。
//
// 【图示推演】
// expression = 「(let x 2 (mult x (let x 3 y 4 (add x y))))」
// 外层 let: scope[x] = [2], 进入内层 (mult x ...)
//   读取第一个参数 x -> 取 scope[x].top = 2
//   内层 let: scope[x] = [2, 3], scope[y] = [4], 计算 (add x y) = 3 + 4 = 7
//   退出内层 let: 弹出 x, y -> scope[x] = [2], scope[y] = []
//   mult 返回 2 * 7 = 14 -> 退出外层 let 弹出 x, 最终返回 14
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为表达式字符串长度（每个字符仅被游标 i 访问常数次）。
// ============================================================================
// clang-format on

class Solution {
public:
    int i = 0;
    string expr;
    unordered_map<string, vector<int>> scope;

    int evaluate(string expression) {
        expr = expression;
        return eval();
    }

    int eval() {
        // 非括号开头时直接解析变量当前最内层绑定值或整数常量
        if (expr[i] != '(') return islower(expr[i]) ? scope[parseVar()].back() : parseInt();
        int ans = 0;
        ++i;
        if (expr[i] == 'l') {
            i += 4;
            vector<string> vars;
            while (1) {
                string var = parseVar();
                // 若变量后紧接 「)」，说明该变量就是 let 的最终返回表达式
                if (expr[i] == ')') {
                    ans = scope[var].back();
                    break;
                }
                ++i;
                vars.push_back(var);
                // 将新绑定压入对应变量栈并记录到 vars，以便退出本层 let 时清理
                scope[var].push_back(eval());
                ++i;
                // 下一标记非小写字母开头（为数字或 '('），说明到达末尾求值表达式
                if (!islower(expr[i])) {
                    ans = eval();
                    break;
                }
            }
            // 离开 let 作用域时依次弹出本层绑定的变量值，恢复外层状态
            for (string v : vars) scope[v].pop_back();
        } else {
            bool add = expr[i] == 'a';
            i += add ? 4 : 5;
            int a = eval();
            ++i;
            int b = eval();
            ans = add ? a + b : a * b;
        }
        ++i;
        return ans;
    }

    string parseVar() {
        int j = i;
        while (i < expr.size() && expr[i] != ' ' && expr[i] != ')') ++i;
        return expr.substr(j, i - j);
    }

    int parseInt() {
        int sign = 1, v = 0;
        if (expr[i] == '-') {
            sign = -1;
            ++i;
        }
        while (i < expr.size() && expr[i] >= '0' && expr[i] <= '9') {
            v = v * 10 + (expr[i] - '0');
            ++i;
        }
        return sign * v;
    }
};