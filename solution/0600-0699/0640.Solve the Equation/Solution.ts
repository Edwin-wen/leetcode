// ============================================================================
// 640. 求解方程 - 方法一：数学
//
// 【题目描述】
// 求解一个给定的方程，将x以字符串 "x=#value" 的形式返回。该方程仅包含 '+' ， '-' 操作，变量 x 和其对应系数。
//
// 如果方程没有解或存在的解不为整数，请返回 "No solution" 。如果方程有无限解，则返回 “Infinite solutions” 。
//
// 题目保证，如果方程中只有一个解，则 'x' 的值是一个整数。
//
// 示例 1：
//
// 输入: equation = "x+5-3+x=6+x-2"
// 输出: "x=2"
//
// 示例 2:
//
// 输入: equation = "x=x"
// 输出: "Infinite solutions"
//
// 示例 3:
//
// 输入: equation = "2x=x"
// 输出: "x=0"
//
// 提示:
//
// - 3 <= equation.length <= 1000
//
// - equation 只有一个 '='.
//
// - 方程由绝对值在 [0, 100] 范围内且无任何前导零的整数和变量 'x' 组成。
//
// 【算法思路】
// 将方程按等号 '=' 拆分为左右两部分，分别解析出「未知数 x 的总系数」和「常数总和」，将方程化简为 x1 * x + y1 = x2 * x + y2。
// 比较系数：若 x1 == x2 且 y1 == y2，方程恒成立返回 Infinite solutions；若 x1 == x2 且 y1 != y2，方程矛盾返回 No solution；否则唯一整数解为 (y2 - y1) / (x1 - x2)。
//
// 【图示推演】
// equation = 「x+5-3+x=6+x-2」
//   左式解析: x1 = 1 + 1 = 2, y1 = 5 - 3 = 2  => 2x + 2
//   右式解析: x2 = 1,         y2 = 6 - 2 = 4  => 1x + 4
//   x1 != x2 => x = (4 - 2) / (2 - 1) = 2 => 「x=2」
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（拆分字符串与切片），其中 n 为方程字符串长度。
//
// 【语言实现说明】
// TypeScript 版本采用逐字符扫描状态机 createExpr：维护当前累积数值 cur、符号 sym、数字位数 i 以及 isX 标志，遇到新运算符或串尾时结算前一项，通过 i === 0 && cur === 0 精准区分省略系数的「x」与「0x」。
// ============================================================================

function solveEquation(equation: string): string {
    const [left, right] = equation.split('=');
    const createExpr = (s: string) => {
        let x = 0;
        let n = 0;
        let i = 0;
        let sym = 1;
        let cur = 0;
        let isX = false;
        for (const c of s) {
            // 遇到加减运算符时先结算上一项，再重置符号与临时累加器
            if (c === '+' || c === '-') {
                if (isX) {
                    // 没有读到任何数字字符时，单独的 'x' 隐含系数为 1
                    if (i === 0 && cur === 0) {
                        cur = 1;
                    }
                    x += cur * sym;
                } else {
                    n += cur * sym;
                }
                isX = false;
                cur = 0;
                i = 0;
                if (c === '+') {
                    sym = 1;
                } else {
                    sym = -1;
                }
            } else if (c === 'x') {
                isX = true;
            } else {
                i++;
                cur *= 10;
                cur += Number(c);
            }
        }
        // 循环结束后补算表达式最末尾的最后一项
        if (isX) {
            if (i === 0 && cur === 0) {
                cur = 1;
            }
            x += cur * sym;
        } else {
            n += cur * sym;
        }
        return [x, n];
    };
    const lExpr = createExpr(left);
    const rExpr = createExpr(right);
    // 两边未知数系数相等时判别无解或无穷解，否则计算唯一解
    if (lExpr[0] === rExpr[0]) {
        if (lExpr[1] !== rExpr[1]) {
            return 'No solution';
        }
        return 'Infinite solutions';
    }
    return `x=${(lExpr[1] - rExpr[1]) / (rExpr[0] - lExpr[0])}`;
}
