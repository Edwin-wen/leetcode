// clang-format off
// ============================================================================
// 3561. 移除相邻字符 - 方法一：栈
// 【算法思路】
// 相邻且在循环字母表中连续（即 ASCII 码差绝对值为 1 或 25，如 'a' 与 'b'、'a' 与 'z'）的字符会成对消去，消去后原本不相邻的字符可能变为相邻并引发连锁消除。
// 使用栈 stk 维护当前尚未被消除的字符前缀，从左到右扫描字符串 s：若栈非空且栈顶字符与当前字符 c 的 ASCII 差值为 1 或 25，则弹出栈顶完成消除；否则将 c 入栈。
// 遍历结束后，栈中剩余字符依次拼接即为最终结果。
// 【图示推演】
// 以 s = 「adcb」 为例：
// 1. 'a' 入栈 -> stk = 「a」
// 2. 'd' 与 'a' 差 3，入栈 -> stk = 「ad」
// 3. 'c' 与栈顶 'd' 差 1 -> 弹出 'd'，stk = 「a」
// 4. 'b' 与栈顶 'a' 差 1 -> 弹出 'a'，stk = 「」 -> 返回 「」
// 【复杂度分析】
// 时间复杂度：O(n)，每个字符最多入栈和出栈各一次。
// 空间复杂度：O(n)，栈最多存储 n 个字符。
// ============================================================================
// clang-format on

class Solution {
    public String resultingString(String s) {
        StringBuilder stk = new StringBuilder();
        for (char c : s.toCharArray()) {
            // 若当前字符与栈顶连续，则删除栈顶完成成对消除
            if (stk.length() > 0 && isContiguous(stk.charAt(stk.length() - 1), c)) {
                stk.deleteCharAt(stk.length() - 1);
            } else {
                // 否则追加到 StringBuilder 模拟入栈
                stk.append(c);
            }
        }
        return stk.toString();
    }

    private boolean isContiguous(char a, char b) {
        // 差值为 1 或 25 表示在循环字母表中相邻
        int t = Math.abs(a - b);
        return t == 1 || t == 25;
    }
}