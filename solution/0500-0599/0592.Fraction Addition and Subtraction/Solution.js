// ============================================================================
// 592. 分数加减运算 - 方法一：数学（通分求和与约分）
//
// 【算法思路】
// 若表达式首字符为数字则先在头部补上 '+'，使所有分数统一具有「符号+分子/分母」格式。
// 由于所有输入分母在 [1, 10] 内，可取公共分母 y = 6 * 7 * 8 * 9 * 10（也可逐步交叉通分）累加分子 x。
// 遍历结束后求 |x| 与 y 的最大公约数 z 约分，格式化为 「x/y」 返回。
//
// 【图示推演】
//   expression = 「1/3-1/2」 -> 补 '+' 得 「+1/3-1/2」
//   取 y = 30240 (1..10 的公倍数): +1/3 -> x = 10080; -1/2 -> x = 10080 - 15120 = -5040
//   gcd(5040, 30240) = 5040 -> 约分得 「-1/6」
//
// 【复杂度分析】
// 时间复杂度 O(n + log V)，空间复杂度 O(1)（不计输入预处理切片），n 为字符串长度，V 为通分后分母规模。
//
// 【语言实现说明】
// 采用逐项交叉通分（x = x*b + sign*a*y; y *= b）累计当前和，最后再一次性求 gcd 约分。
// ============================================================================

/**
 * @param {string} expression
 * @return {string}
 */
var fractionAddition = function (expression) {
    let x = 0,
        y = 1;

    // 首项省略正号时补上 '+' 以便统一解析
    if (!expression.startsWith('-') && !expression.startsWith('+')) {
        expression = '+' + expression;
    }

    let i = 0;
    const n = expression.length;

    while (i < n) {
        const sign = expression[i] === '-' ? -1 : 1;
        i++;

        let j = i;
        while (j < n && expression[j] !== '+' && expression[j] !== '-') {
            j++;
        }

        // 解析当前分数 a/b 并与累计结果 x/y 进行交叉通分相加
        const [a, b] = expression.slice(i, j).split('/').map(Number);
        x = x * b + sign * a * y;
        y *= b;
        i = j;
    }

    const gcd = (a, b) => {
        while (b !== 0) {
            [a, b] = [b, a % b];
        }
        return Math.abs(a);
    };

    // 用最大公约数将最终分子分母约至互质
    const z = gcd(x, y);
    x = Math.floor(x / z);
    y = Math.floor(y / z);

    return `${x}/${y}`;
};
