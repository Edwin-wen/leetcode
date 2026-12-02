// clang-format off
// ============================================================================
// 1249. 移除无效的括号 - 方法一：两遍扫描
//
// 【算法思路】
// 合法括号串需满足：任意前缀中右括号数不超过左括号数，且总左右括号数相等。因此可通过两遍对称扫描分别剔除多余的右括号和左括号。
// 第一遍从左向右扫描，用计数器 x 记录当前未匹配的左括号数：遇到 ')' 且 x == 0 时说明该右括号无左括号可配，直接跳过；其余字符压入缓冲栈 stk。
// 第二遍从右向左扫描 stk，对称地用 x 记录未匹配的右括号数：遇到 '(' 且 x == 0 时跳过多余左括号；最后将结果反转即得合法字符串。
//
// 【图示推演】
// s = 「lee(t(c)o)de)」
// 第 1 遍(左->右): 末尾 ')' 时 x=0 被丢弃 -> stk = 「lee(t(c)o)de」
// 第 2 遍(右->左): 所有 '(' 均有 ')' 匹配 -> 逆序收集后反转得 「lee(t(c)o)de」
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串长度，两遍线性扫描与一次反转均为 O(n)。
// 空间复杂度：O(n)，用于存储中间缓冲栈与结果字符串。
// ============================================================================
// clang-format on

class Solution {
    public String minRemoveToMakeValid(String s) {
        Deque<Character> stk = new ArrayDeque<>();
        int x = 0;
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            // 正向扫描过滤掉没有左括号与之配对的右括号
            if (c == ')' && x == 0) {
                continue;
            }
            if (c == '(') {
                ++x;
            } else if (c == ')') {
                --x;
            }
            stk.push(c);
        }
        StringBuilder ans = new StringBuilder();
        x = 0;
        while (!stk.isEmpty()) {
            char c = stk.pop();
            // 反向出栈过滤掉没有右括号与之配对的左括号
            if (c == '(' && x == 0) {
                continue;
            }
            if (c == ')') {
                ++x;
            } else if (c == '(') {
                --x;
            }
            ans.append(c);
        }
        // 将逆序拼接的字符反转后转为字符串返回
        return ans.reverse().toString();
    }
}