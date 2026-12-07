// clang-format off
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
// ============================================================================
// clang-format on

class Solution {
    public String solveEquation(String equation) {
        String[] es = equation.split("=");
        int[] a = f(es[0]), b = f(es[1]);
        int x1 = a[0], y1 = a[1];
        int x2 = b[0], y2 = b[1];
        // 当两边 x 系数抵消为 0 时，判断常数是否相等以返回无穷解或无解
        if (x1 == x2) {
            return y1 == y2 ? "Infinite solutions" : "No solution";
        }
        return "x=" + (y2 - y1) / (x1 - x2);
    }

    private int[] f(String s) {
        int x = 0, y = 0;
        // 首项无符号时前补 '+'，保证每一项都带符号前缀
        if (s.charAt(0) != '-') {
            s = "+" + s;
        }
        int i = 0, n = s.length();
        while (i < n) {
            int sign = s.charAt(i) == '+' ? 1 : -1;
            ++i;
            int j = i;
            // 寻找当前项结束下标 j（下一运算符或字符串末尾）
            while (j < n && s.charAt(j) != '+' && s.charAt(j) != '-') {
                ++j;
            }
            String v = s.substring(i, j);
            // 按末尾是否为 'x' 分别累加到未知数系数或常数项
            if (s.charAt(j - 1) == 'x') {
                x += sign * (v.length() > 1 ? Integer.parseInt(v.substring(0, v.length() - 1)) : 1);
            } else {
                y += sign * Integer.parseInt(v);
            }
            i = j;
        }
        return new int[] {x, y};
    }
}