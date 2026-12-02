// clang-format off
// ============================================================================
// 736. Lisp 语法解析 - 方法一：递归下降 + 变量作用域栈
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