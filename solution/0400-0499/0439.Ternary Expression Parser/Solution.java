// clang-format off
// ============================================================================
// 439. 三元表达式解析器 - 方法一：倒序遍历 + 栈
//
// 【算法思路】
// 三元表达式具有右结合性（例如 T?T?F:5:3 等价于 T?(T?F:5):3），因此最内层的表达式一定位于右侧。
// 从右向左扫描字符串并用栈保存已化简的操作数：
// 1. 遇到 「:」 直接跳过；遇到 「?」 说明紧接着的左邻字符是条件值，置标志 cond = true；
// 2. 若 cond 为 true，当前字符 c 即为真假判断位：此时栈顶两个元素依次对应真分支与假分支，若 c == 「T」 则保留栈顶元素并丢弃次栈顶，若 c == 「F」 则直接弹出栈顶（保留次栈顶），随后重置 cond = false；
// 3. 其余普通操作数直接压栈。最终栈内唯一元素即为结果。
//
// 【图示推演】
// 以 expression = 「F?1:T?4:5」 从右向左扫描为例：
//   读 「5」, 「:」, 「4」 -> 栈 = [5, 4] (栈顶在右)
//   读 「?」 -> cond = true
//   读 「T」 -> cond 为真且 c==「T」 -> 保留栈顶 4，弹出 5 -> 栈 = [4], cond = false
//   读 「:」, 「1」 -> 栈 = [4, 1]
//   读 「?」 -> cond = true
//   读 「F」 -> cond 为真且 c==「F」 -> 弹出栈顶 1，保留 4 -> 栈 = [4] -> 返回「4」
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个字符最多入栈和出栈常数次。
// 空间复杂度：O(n)，栈和反转字符串（若有）占用的空间。
// ============================================================================
// clang-format on

class Solution {
    public String parseTernary(String expression) {
        Deque<Character> stk = new ArrayDeque<>();
        boolean cond = false;
        for (int i = expression.length() - 1; i >= 0; --i) {
            char c = expression.charAt(i);
            if (c == ':') {
                continue;
            }
            // 遇到「?」置条件标记，准备根据下一字符做二选一
            if (c == '?') {
                cond = true;
            } else {
                if (cond) {
                    // 条件为「T」时弹出并保留真值 x，同时弃掉下面的假值
                    if (c == 'T') {
                        char x = stk.pop();
                        stk.pop();
                        stk.push(x);
                    // 条件为「F」时直接弹出栈顶真值，留下假值
                    } else {
                        stk.pop();
                    }
                    cond = false;
                } else {
                    stk.push(c);
                }
            }
        }
        return String.valueOf(stk.peek());
    }
}