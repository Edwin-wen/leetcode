// clang-format off
// ============================================================================
// 1896. 反转表达式值的最少操作次数 - 方法一：双栈表达式求值 + 动态规划
//
// 【算法思路】
// 将每个子表达式表示为二元组 (val, cost)：当前布尔值 val，以及将其反转成 1 - val 所需的最少操作次数 cost。单个数字 '0'/'1' 对应 (0/1, 1)。
// 由于 '&' 与 '|' 优先级相同且左结合、括号优先，使用操作数栈 nums 和运算符栈 ops 解析：遇到 '&'/'|' 时先归约栈顶已有的同级运算符，遇到 ')' 时一直归约到对应的 '('。
// 归约 (v1, c1) op (v2, c2) 时按 op 与 (v1, v2) 分类转移：例如 '&' 下 (1,1) 改任一侧代价 min(c1,c2)；(0,0) 可两侧都改 c1+c2 或改运算符加改一侧 1+min(c1,c2)；一 0 一 1 可改 0 侧或改运算符代价 min(c_zero, 1)。'|' 情况完全对偶。
//
// 【图示推演】
// 示例: expression = 「1&(0|1)」
// 解析 '1' -> nums=[(1,1)], 遇 '&' -> ops=['&'], 遇 '(' -> ops=['&','(']
// 括号内 (0,1) | (1,1): 一0一1且为'|' -> val=1, cost=min(c2=1, 1)=1 -> nums=[(1,1),(1,1)]
// 归约 '&': (1,1) & (1,1) -> val=1, cost=min(1,1)=1 -> 最终返回 1
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个字符入栈和出栈各最多一次，n 为表达式长度。
// - 空间复杂度：O(n)，操作数栈与运算符栈的空间开销。
// ============================================================================
// clang-format on

class Solution {
    public int minOperationsToFlip(String expression) {
        int n = expression.length();
        int[] val = new int[n];
        int[] cost = new int[n];
        int top = 0;
        char[] ops = new char[n];
        int otop = 0;
        for (int i = 0; i < n; ++i) {
            char c = expression.charAt(i);
            if (c == '(') {
                ops[otop++] = c;
            } else if (c == '0' || c == '1') {
                val[top] = c - '0';
                cost[top++] = 1;
            } else if (c == '&' || c == '|') {
                // 同级运算符左结合：先归约栈顶已有的 '&' 或 '|'
                while (otop > 0 && (ops[otop - 1] == '&' || ops[otop - 1] == '|')) {
                    merge(val, cost, top, ops[--otop]);
                    --top;
                }
                ops[otop++] = c;
            } else {
                // 遇到右括号，持续归约直到弹出匹配的左括号
                while (ops[otop - 1] != '(') {
                    merge(val, cost, top, ops[--otop]);
                    --top;
                }
                --otop;
            }
        }
        while (otop > 0) {
            merge(val, cost, top, ops[--otop]);
            --top;
        }
        return cost[0];
    }

    private void merge(int[] val, int[] cost, int top, char op) {
        int v1 = val[top - 2], c1 = cost[top - 2];
        int v2 = val[top - 1], c2 = cost[top - 1];
        // 根据运算符类型与左右子式值计算合并后的值与最小反转代价
        if (op == '&') {
            val[top - 2] = v1 & v2;
            if (v1 == 1 && v2 == 1) {
                cost[top - 2] = Math.min(c1, c2);
            } else if (v1 == 0 && v2 == 0) {
                cost[top - 2] = Math.min(c1 + c2, 1 + Math.min(c1, c2));
            } else {
                cost[top - 2] = Math.min(v1 == 0 ? c1 : c2, 1);
            }
        } else {
            val[top - 2] = v1 | v2;
            if (v1 == 0 && v2 == 0) {
                cost[top - 2] = Math.min(c1, c2);
            } else if (v1 == 1 && v2 == 1) {
                cost[top - 2] = Math.min(c1 + c2, 1 + Math.min(c1, c2));
            } else {
                cost[top - 2] = Math.min(v1 == 1 ? c1 : c2, 1);
            }
        }
    }
}
