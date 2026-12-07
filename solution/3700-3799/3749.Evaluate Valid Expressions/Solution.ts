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

function evaluateExpression(expression: string): number {
    function parse(i: number): [number, number] {
        // 若以数字或负号开头，扫描并解析整数
        if (/\d/.test(expression[i]) || expression[i] === '-') {
            let j = i;
            if (expression[j] === '-') {
                j++;
            }
            while (j < expression.length && /\d/.test(expression[j])) {
                j++;
            }
            const num = +expression.slice(i, j);
            return [num, j];
        }

        let j = i;
        // 提取操作符名称并跳过左括号
        while (expression[j] !== '(') {
            j++;
        }
        const op = expression.slice(i, j);
        j++;

        // 递归解析两个操作数并跳过逗号与右括号
        const [val1, nextJ1] = parse(j);
        j = nextJ1 + 1;

        const [val2, nextJ2] = parse(j);
        j = nextJ2 + 1;

        let res: number;
        // 根据操作符计算最终值
        switch (op) {
            case 'add':
                res = val1 + val2;
                break;
            case 'sub':
                res = val1 - val2;
                break;
            case 'mul':
                res = val1 * val2;
                break;
            case 'div':
                res = Math.floor(val1 / val2);
                break;
            default:
                res = 0;
        }

        return [res, j];
    }

    return parse(0)[0];
}
