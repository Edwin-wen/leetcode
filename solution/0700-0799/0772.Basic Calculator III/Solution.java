// clang-format off
// ============================================================================
// 772. 基本计算器 III - 方法一：递归 + 栈
// 【算法思路】
// 将输入字符串转为队列 q 按顺序消费字符，避免切片开销。每层递归 dfs 负责计算当前括号层级内的表达式值：维护当前累积数字 num、前一个运算符 sign（初始为 「+」）以及保存各项求和结果的栈 stk。
// 遇到左括号 「(」 时递归调用 dfs 算出子表达式结果赋给 num；遇到运算符、右括号或队列末尾时，按 sign 执行运算（加减直接将带符号数入栈，乘除立即与栈顶合并，整数除法向零截断）；遇到右括号 「)」 时跳出当前层循环并返回栈内元素之和。
// 【图示推演】
// 以 s = 「2*(5+5*2)/3」 为例：
//   外层：读 2, sign='+' -> 读 '*' 时 stk=[2], sign='*'
//   遇 '(' 进入递归：读 5 -> 读 '+' 时 stk=[5], sign='+' -> 读 5 -> 读 '*' 时 stk=[5, 5], sign='*' -> 读 2 -> 遇 ')' 时 stk=[5, 10]，返回 15
//   外层：num=15 -> 读 '/' 时 stk=[2*15=30], sign='/' -> 读 3 至末尾 stk=[30/3=10]，返回 10。
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 s 的长度，每个字符恰好从队列弹出并处理一次。
// 空间复杂度：O(n)，队列、栈与括号嵌套递归栈的总空间开销为 O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int calculate(String s) {
        Deque<Character> q = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            q.offer(c);
        }
        return dfs(q);
    }

    private int dfs(Deque<Character> q) {
        long num = 0;
        char sign = '+';
        List<Long> stk = new ArrayList<>();
        while (!q.isEmpty()) {
            char c = q.poll();
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            }
            // 遇到左括号递归求值子表达式并赋给 num
            if (c == '(') {
                num = dfs(q);
            }
            // 遇到运算符、右括号或队列末尾时结算前一个运算符 sign
            if ("+-*/)".indexOf(c) >= 0 || q.isEmpty()) {
                if (sign == '+') {
                    stk.add(num);
                } else if (sign == '-') {
                    stk.add(-num);
                } else if (sign == '*') {
                    // 乘除立即与栈顶合并，C++/Java 整数除法天然向零截断
                    stk.set(stk.size() - 1, stk.get(stk.size() - 1) * num);
                } else {
                    stk.set(stk.size() - 1, stk.get(stk.size() - 1) / num);
                }
                num = 0;
                sign = c;
            }
            // 遇到右括号结束当前层递归求值
            if (c == ')') {
                break;
            }
        }
        long ans = 0;
        for (long x : stk) {
            ans += x;
        }
        return (int) ans;
    }
}
