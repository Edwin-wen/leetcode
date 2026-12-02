// clang-format off
// ============================================================================
// 224. 基本计算器 - 方法一：栈
//
// 【算法思路】
// 表达式仅包含加减法与括号，每个左括号 「(」 都相当于开启了一个独立的子表达式求和环境。
// 使用变量 ans 累加当前括号层级的结果，sign 记录下一数字的符号（+1 或 -1）。遇到 「(」 时，将当前层的 ans 与 sign 依次压栈保护现场，然后重置 ans=0、sign=1；遇到 「)」 时，当前 ans 即为括号内结果，弹出外层 sign 相乘并加上外层 ans，恢复到外层上下文。
//
// 【图示推演】
// 以 s = 「(1+(4+5+2)-3)+(6+8)」 前半段为例：
//   初始: ans=0, sign=1, stk=[]
//   「(」 -> 压入 0, +1; ans=0, sign=1, stk=[0, 1]
//   「1+」-> ans=1, sign=1
//   「(」 -> 压入 1, +1; ans=0, sign=1, stk=[0, 1, 1, 1]
//   「4+5+2」 -> ans=11
//   「)」 -> ans = 11 * pop(1) + pop(1) = 12, stk=[0, 1]
//   「-3」-> ans = 12 - 3 = 9
//   「)」 -> ans = 9 * pop(1) + pop(0) = 9, stk=[]
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串长度，每个字符至多被扫描常数次。
// 空间复杂度：O(n)，最坏情况下栈的深度与括号嵌套层数成正比。
// ============================================================================
// clang-format on

class Solution {
    public int calculate(String s) {
        Deque<Integer> stk = new ArrayDeque<>();
        int sign = 1;
        int ans = 0;
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                int j = i;
                int x = 0;
                // 解析连续多位数字符拼接为整数 x
                while (j < n && Character.isDigit(s.charAt(j))) {
                    x = x * 10 + s.charAt(j) - '0';
                    j++;
                }
                // 按当前符号 sign 将数字并入当前括号层的累加值 ans
                ans += sign * x;
                i = j - 1;
            } else if (c == '+') {
                sign = 1;
            } else if (c == '-') {
                sign = -1;
            } else if (c == '(') {
                // 左括号压栈保护外层 ans 与 sign，随后开启新括号层的独立求和
                stk.push(ans);
                stk.push(sign);
                ans = 0;
                sign = 1;
            } else if (c == ')') {
                // 右括号先弹出符号乘以当前 ans，再弹出外层结果相加
                ans = stk.pop() * ans + stk.pop();
            }
        }
        return ans;
    }
}