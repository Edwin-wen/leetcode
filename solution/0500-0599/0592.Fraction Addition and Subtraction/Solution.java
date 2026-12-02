// clang-format off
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
// ============================================================================
// clang-format on

class Solution {
    public String fractionAddition(String expression) {
        // 选取 6*7*8*9*10 作为 1~10 的公共分母以便整数累加
        int x = 0, y = 6 * 7 * 8 * 9 * 10;
        if (Character.isDigit(expression.charAt(0))) {
            expression = "+" + expression;
        }
        int i = 0, n = expression.length();
        while (i < n) {
            // 提取每一项符号及分子分母，并通分累加至分子 x
            int sign = expression.charAt(i) == '-' ? -1 : 1;
            ++i;
            int j = i;
            while (j < n && expression.charAt(j) != '+' && expression.charAt(j) != '-') {
                ++j;
            }
            String s = expression.substring(i, j);
            String[] t = s.split("/");
            int a = Integer.parseInt(t[0]), b = Integer.parseInt(t[1]);
            x += sign * a * y / b;
            i = j;
        }
        // 使用欧几里得算法求 gcd 约分为最简分数
        int z = gcd(Math.abs(x), y);
        x /= z;
        y /= z;
        return x + "/" + y;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}