// clang-format off
// ============================================================================
// 1190. 反转每对括号间的子串 - 方法一：模拟
// 【算法思路】
// 1. 使用栈按从左到右的顺序保存当前已处理的字符与尚未匹配的左括号。
// 2. 遇到右括号 ) 时，不断弹出栈顶字符存入临时缓冲直到遇到匹配的左括号 (，弹出左括号后再将临时缓冲中的字符顺序压回栈中，即完成当前层括号内子串的反转。
// 【图示推演】
// s = 「(u(love)i)」
// 入栈至首个 ): stk = ['(', 'u', '(', 'l', 'o', 'v', 'e']
// 弹出至 '(': t = ['e','v','o','l']，压回后 stk = ['(', 'u', 'e', 'v', 'o', 'l']
// 继续读入 'i' 和 ')': 弹出至 '(' 得 t = ['i','l','o','v','e','u'] -> 结果 「iloveu」
// 【复杂度分析】
// 时间复杂度：O(n^2)，最坏情况下每层括号都需反转 O(n) 个字符；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public String reverseParentheses(String s) {
        StringBuilder stk = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c == ')') {
                StringBuilder t = new StringBuilder();
                // 逐个弹出括号内字符并逆序写入临时缓冲 t
                while (stk.charAt(stk.length() - 1) != '(') {
                    t.append(stk.charAt(stk.length() - 1));
                    stk.deleteCharAt(stk.length() - 1);
                }
                // 删除匹配的左括号 (
                stk.deleteCharAt(stk.length() - 1);
                // 将反转后的子串拼接回栈中
                stk.append(t);
            } else {
                stk.append(c);
            }
        }
        return stk.toString();
    }
}
