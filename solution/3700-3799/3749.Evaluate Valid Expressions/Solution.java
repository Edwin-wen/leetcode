// clang-format off
// ============================================================================
// 3749. 计算有效表达式 - 方法一：递归下降解析
//
// 【题目描述】
// 给你一个字符串 expression 表示以简化形式嵌套的数学表达式。
//
// 有效 表达式要么是一个整数 字面量，要么符合 op(a,b) 格式，其中：
//
// - op 是 "add"，"sub"，"mul"，"div" 中的一个。
//
// - a 和 b 都是有效表达式。
//
// 运算符 定义如下：
//
// - add(a,b) = a + b
//
// - sub(a,b) = a - b
//
// - mul(a,b) = a * b
//
// - div(a,b) = a / b
//
// 返回一个整数，表示在完全计算表达式后的结果。
//
// 示例 1：
//
// 输入：expression = "add(2,3)"
//
// 输出：5
//
// 解释：
//
// 运算 add(2,3) 表示 2 + 3 = 5。
//
// 示例 2：
//
// 输入：expression = "-42"
//
// 输出：-42
//
// 解释：
//
// 这个表达式是单个整数字面量，所以结果是 -42。
//
// 示例 3：
//
// 输入：expression = "div(mul(4,sub(9,5)),add(1,1))"
//
// 输出：8
//
// 解释：
//
// - 首先，计算内部表达式：sub(9,5) = 9 - 5 = 4
//
// - 接下来，将结果相乘：mul(4,4) = 4 * 4 = 16
//
// - 然后，计算右边的加法：add(1,1) = 1 + 1 = 2
//
// - 最后，将两个主要结果相除：div(16,2) = 16 / 2 = 8
//
// 因此，整个表达式的结果是 8。
//
// 提示：
//
// - 1 <= expression.length <= 10^5
//
// - 有效表达式 expression 由数字、逗号、括号、减号 '-' 和小写字符串 "add"，"sub"，"mul"，"div" 组成。
//
// - 所有中间结果都位于长整型的范围内。
//
// - 所有除法运算结果都是整数值。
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
    private String expression;

    public long evaluateExpression(String expression) {
        this.expression = expression;
        return parse(0)[0];
    }

    private long[] parse(int i) {
        // 解析整数字面量（含负号）并返回下一个待处理位置
        if (Character.isDigit(expression.charAt(i)) || expression.charAt(i) == '-') {
            int j = i;
            if (expression.charAt(j) == '-') {
                j++;
            }
            while (j < expression.length() && Character.isDigit(expression.charAt(j))) {
                j++;
            }
            long num = Long.parseLong(expression.substring(i, j));
            return new long[] {num, j};
        }

        int j = i;
        // 提取操作符字符串并跳过左括号
        while (expression.charAt(j) != '(') {
            j++;
        }
        String op = expression.substring(i, j);
        j++;

        // 递归解析第一、二个子表达式，跳过逗号与右括号
        long[] result1 = parse(j);
        long val1 = result1[0];
        j = (int) result1[1];
        j++;

        long[] result2 = parse(j);
        long val2 = result2[0];
        j = (int) result2[1];
        j++;

        long res = 0;
        // 根据操作符执行加减乘除计算
        switch (op) {
        case "add":
            res = val1 + val2;
            break;
        case "sub":
            res = val1 - val2;
            break;
        case "mul":
            res = val1 * val2;
            break;
        case "div":
            res = val1 / val2;
            break;
        }

        return new long[] {res, j};
    }
}
