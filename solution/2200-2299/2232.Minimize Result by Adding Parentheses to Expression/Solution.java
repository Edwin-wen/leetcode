// clang-format off
// ============================================================================
// 2232. 向表达式添加括号后的最小结果 - 方法一：枚举左右括号的插入位置
// 【题目描述】
// 给你一个下标从 0 开始的字符串 expression ，格式为 "<num1>+<num2>" ，其中 <num1> 和 <num2> 表示正整数。
//
// 请你向 expression 中添加一对括号，使得在添加之后， expression 仍然是一个有效的数学表达式，并且计算后可以得到 最小 可能值。左括号 必须 添加在 '+' 的左侧，而右括号必须添加在 '+' 的右侧。
//
// 返回添加一对括号后形成的表达式 expression ，且满足 expression 计算得到 最小 可能值。如果存在多个答案都能产生相同结果，返回任意一个答案。
//
// 生成的输入满足：expression 的原始值和添加满足要求的任一对括号之后 expression 的值，都符合 32-bit 带符号整数范围。
//
// 示例 1：
//
// 输入：expression = "247+38"
// 输出："2(47+38)"
// 解释：表达式计算得到 2 * (47 + 38) = 2 * 85 = 170 。
// 注意 "2(4)7+38" 不是有效的结果，因为右括号必须添加在 '+' 的右侧。
// 可以证明 170 是最小可能值。
//
// 示例 2：
//
// 输入：expression = "12+34"
// 输出："1(2+3)4"
// 解释：表达式计算得到 1 * (2 + 3) * 4 = 1 * 5 * 4 = 20 。
//
// 示例 3：
//
// 输入：expression = "999+999"
// 输出："(999+999)"
// 解释：表达式计算得到 999 + 999 = 1998 。
//
// 提示：
//
// - 3 <= expression.length <= 10
//
// - expression 仅由数字 '1' 到 '9' 和 '+' 组成
//
// - expression 由数字开始和结束
//
// - expression 恰好仅含有一个 '+'.
//
// - expression 的原始值和添加满足要求的任一对括号之后 expression 的值，都符合 32-bit 带符号整数范围
//
// 【算法思路】
// 将表达式按加号拆分为左操作数 l 和右操作数 r，字符串总长度不超过 10，可直接枚举所有合法的括号插入位置。
// 左括号插在 l 的第 i 位前（0 <= i < m），右括号插在 r 的第 j 位后（0 <= j < n），表达式变为 a * (c) * b。
// 其中括号内 c = int(l[i:]) + int(r[:j+1])，括号外左侧 a 与右侧 b 若为空串则视为乘数 1，取最小乘积对应的拼法即可。
// 【图示推演】
// 以 expression = 「247+38」 为例，l = 「247」, r = 「38」：
// i=0, j=0: (247+3)8  -> 1 * 250 * 8 = 2000
// i=0, j=1: (247+38)  -> 1 * 285 * 1 = 285
// i=1, j=0: 2(47+3)8  -> 2 * 50 * 8  = 800
// i=1, j=1: 2(47+38)  -> 2 * 85 * 1  = 170 (当前最小)
// 最终返回 「2(47+38)」。
// 【复杂度分析】
// 时间复杂度：O(m * n * (m + n))，其中 m, n 分别为加号左右两段的长度，总长度不超过 10。
// 空间复杂度：O(m + n)，用于存储拆分与拼接的字符串。
// ============================================================================
// clang-format on

class Solution {
    public String minimizeResult(String expression) {
        int idx = expression.indexOf('+');
        String l = expression.substring(0, idx);
        String r = expression.substring(idx + 1);
        int m = l.length(), n = r.length();
        int mi = Integer.MAX_VALUE;
        String ans = "";
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 计算括号内的加法结果 c = l[i:] + r[:j+1]
                int c = Integer.parseInt(l.substring(i)) + Integer.parseInt(r.substring(0, j + 1));
                // 括号外左侧或右侧为空串时，乘数默认为 1
                int a = i == 0 ? 1 : Integer.parseInt(l.substring(0, i));
                int b = j == n - 1 ? 1 : Integer.parseInt(r.substring(j + 1));
                int t = a * b * c;
                // 若当前组合的值更小，更新最小值与对应表达式字符串
                if (t < mi) {
                    mi = t;
                    ans = String.format("%s(%s+%s)%s", l.substring(0, i), l.substring(i),
                        r.substring(0, j + 1), r.substring(j + 1));
                }
            }
        }
        return ans;
    }
}