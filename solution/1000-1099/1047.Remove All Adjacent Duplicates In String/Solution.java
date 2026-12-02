// clang-format off
// ============================================================================
// 1047. 删除字符串中的所有相邻重复项 - 方法一：栈
//
// 【算法思路】
// 删除一对相邻重复字符后，其左右原本不相邻的字符会变为相邻，可能触发连锁消除，这与栈的后进先出特性完全吻合。
// 从左到右遍历字符串 s：若栈非空且栈顶字符等于当前字符，则弹出栈顶（消除这一对）；否则将当前字符压入栈中。遍历结束后栈内字符依次拼接即为答案。
//
// 【图示推演】
// 示例：s = 「abbaca」
// 'a' -> 栈「a」 | 'b' -> 栈「ab」 | 'b' 消 'b' -> 栈「a」
// 'a' 消 'a' -> 栈「」 | 'c' -> 栈「c」 | 'a' -> 栈「ca」
// 最终返回 「ca」
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为字符串长度，每个字符最多入栈和出栈各一次。
// - 空间复杂度：O(n)，用于存储栈空间（C++╱Java 中直接复用结果字符串作栈）。
// ============================================================================
// clang-format on

class Solution {
    public String removeDuplicates(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            // 以 StringBuilder 作栈，栈顶与当前字符相同则删除栈顶
            if (sb.length() > 0 && sb.charAt(sb.length() - 1) == c) {
                sb.deleteCharAt(sb.length() - 1);
            } else {
                // 否则将当前字符追加至栈尾
                sb.append(c);
            }
        }
        return sb.toString();
    }
}