// ============================================================================
// 241. 为运算表达式设计优先级 - 方法二：区间动态规划
//
// 【题目描述】
// 给你一个由数字和运算符组成的字符串 expression ，按不同优先级组合数字和运算符，计算并返回所有可能组合的结果。你可以 按任意顺序 返回答案。
//
// 生成的测试用例满足其对应输出值符合 32 位整数范围，不同结果的数量不超过 10^4 。
//
// 示例 1：
//
// 输入：expression = "2-1-1"
// 输出：[0,2]
// 解释：
// ((2-1)-1) = 0
// (2-(1-1)) = 2
//
// 示例 2：
//
// 输入：expression = "2*3-4*5"
// 输出：[-34,-14,-10,-10,10]
// 解释：
// (2*(3-(4*5))) = -34
// ((2*3)-(4*5)) = -14
// ((2*(3-4))*5) = -10
// (2*((3-4)*5)) = -10
// (((2*3)-4)*5) = 10
//
// 提示：
//
// - 1 <= expression.length <= 20
//
// - expression 由数字和算符 '+'、'-' 和 '*' 组成。
//
// - 输入表达式中的所有整数值在范围 [0, 99]
//
// - 输入表达式中的所有整数都没有前导 '-' 或 '+' 表示符号。
//
// 【算法思路】
// 先将输入字符串解析为操作数数组 values 与运算符数组 operators，其中第 i 个运算符连接第 i 和第 i+1 个操作数。
// 定义 f[left, right] 表示区间 [left, right] 内操作数通过不同加括号方式能得到的所有结果，长度为 1 时初始化为 [values[i]]。
// 按区间长度 diff 从小到大递推，枚举分割运算符位置 i，将 f[left, i] 与 f[i+1, right] 的结果按 operators[i] 合并。
//
// 【图示推演】
// 以 「2*3-4*5」 为例，解析得 values=[2,3,4,5], operators=[*, -, *]：
//   diff=0: f[0,0]=[2], f[1,1]=[3], f[2,2]=[4], f[3,3]=[5]
//   diff=1: f[0,1]=[6], f[1,2]=[-1], f[2,3]=[20]
//   diff=2: f[0,2] 枚举 i=0,1 => [2*(-1), 6-4] = [-2, 2]；f[1,3] => [3-20, (-1)*5] = [-17, -5]
//   diff=3: f[0,3] 枚举 i=0,1,2 合并得 [-34, -10, -14, 10, -10]
//
// 【复杂度分析】
// 时间复杂度：O(m^3 + 输出结果总数)，其中 m 为操作数个数。
// 空间复杂度：O(m^2 * 结果规模)，用于存储二维区间 DP 状态表。
// ============================================================================

public class Solution {
    public IList<int> DiffWaysToCompute(string input) {
        var values = new List<int>();
        var operators = new List<char>();
        var sum = 0;
        foreach (var ch in input) {
            // 解析输入串，分离出所有操作数与二元运算符
            if (ch == '+' || ch == '-' || ch == '*') {
                values.Add(sum);
                operators.Add(ch);
                sum = 0;
            }
            else {
                sum = sum * 10 + ch - '0';
            }
        }
        values.Add(sum);

        var f = new List<int>[values.Count, values.Count];
        // 初始化长度为 1 的区间，结果仅包含对应操作数本身
        for (var i = 0; i < values.Count; ++i) {
            f[i, i] = new List<int> { values[i] };
        }

        // 按区间长度 diff 从小到大进行区间 DP 递推
        for (var diff = 1; diff < values.Count; ++diff) {
            for (var left = 0; left + diff < values.Count; ++left) {
                var right = left + diff;
                f[left, right] = new List<int>();
                // 枚举分割点 i，合并左区间 [left, i] 与右区间 [i+1, right] 的结果
                for (var i = left; i < right; ++i) {
                    foreach (var leftValue in f[left, i]) {
                        foreach (var rightValue in f[i + 1, right]) {
                            switch (operators[i]) {
                                case '+':
                                    f[left, right].Add(leftValue + rightValue);
                                    break;
                                case '-':
                                    f[left, right].Add(leftValue - rightValue);
                                    break;
                                case '*':
                                    f[left, right].Add(leftValue * rightValue);
                                    break;
                            }
                        }
                    }
                }
            }
        }

        return f[0, values.Count - 1];
    }
}
