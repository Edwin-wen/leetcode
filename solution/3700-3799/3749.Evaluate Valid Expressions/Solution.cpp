// clang-format off
// ============================================================================
// 3749. 计算有效表达式 - 方法一：递归下降解析
//
// 【算法思路】
// 表达式满足递归文法：expr := integer | op(expr,expr)，采用递归下降函数 parse(i) 解析从下标 i 开始的子表达式，
// 返回 (计算结果, 下一个未处理的下标)。
// 若当前字符是数字或负号 '-'，向后扫描完整整数并返回；
// 否则读取到 '(' 之前的操作符 op，跳过 '(' 后递归解析左操作数 val1、跳过 ',' 后递归解析右操作数 val2、跳过 ')'，
// 最后按 add/sub/mul/div 计算结果并返回。
//
// 【图示推演】
// 以 expression = 「mul(4,sub(9,5))」 为例：
// parse(0): 读取 op = 「mul」，跳过 '(' ->
//   ├─ 左参数 parse(4): 解析整数 4，返回 (4, 5)，跳过 ','
//   └─ 右参数 parse(6): 读取 op = 「sub」，递归得 9 和 5 -> 返回 (4, 14)，跳过 ')'
// 计算 4 * 4 = 16 -> 返回 16。
//
// 【复杂度分析】
// 时间复杂度：O(n)，字符串中的每个字符仅被扫描一次。
// 空间复杂度：O(n)，递归调用栈深度最坏为 O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    long long evaluateExpression(string expression) {
        auto parse = [&](this auto&& parse, int i) -> pair<long long, int> {
            // 当前位置为数字或负号时，直接扫描并解析整数字面量
            if (isdigit(expression[i]) || expression[i] == '-') {
                int j = i;
                if (expression[j] == '-') {
                    j++;
                }
                while (j < expression.size() && isdigit(expression[j])) {
                    j++;
                }
                long long num = stoll(expression.substr(i, j - i));
                return {num, j};
            }

            int j = i;
            // 读取 '(' 之前的操作符名称 op 并跳过 '('
            while (expression[j] != '(') {
                j++;
            }
            string op = expression.substr(i, j - i);
            j++;

            // 依次递归解析两个子表达式，中间跳过逗号、末尾跳过右括号
            auto [val1, next_j1] = parse(j);
            j = next_j1 + 1;

            auto [val2, next_j2] = parse(j);
            j = next_j2 + 1;

            long long res = 0;
            // 根据操作符执行对应四则运算
            if (op == "add") {
                res = val1 + val2;
            } else if (op == "sub") {
                res = val1 - val2;
            } else if (op == "mul") {
                res = val1 * val2;
            } else if (op == "div") {
                res = val1 / val2;
            }

            return {res, j};
        };

        return parse(0).first;
    }
};
