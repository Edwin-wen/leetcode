// clang-format off
// ============================================================================
// 1003. 检查替换后的词是否有效 - 方法一：栈
// 【算法思路】
// 每次插入 「abc」 都会使长度增加 3，因此有效字符串长度必为 3 的倍数，否则可直接返回 false。
// 使用栈 t 从左到右模拟逆向消去过程：依次将字符压入栈中，一旦栈顶连续三个字符构成 「abc」，就立即将其弹出；遍历结束后栈为空当且仅当原串有效。
// 【图示推演】
// 示例：s = 「aabcbc」
//   读入 a, a, b, c -> 栈为 [a, a, b, c]，栈顶为 「abc」 弹出 -> 栈为 [a]
//   读入 b, c -> 栈为 [a, b, c]，栈顶为 「abc」 弹出 -> 栈为空 []
//   遍历结束且栈空 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，每个字符至多入栈和出栈各一次。空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public boolean isValid(String s) {
        // 长度非 3 的倍数直接判无效
        if (s.length() % 3 > 0) {
            return false;
        }
        StringBuilder t = new StringBuilder();
        for (char c : s.toCharArray()) {
            t.append(c);
            // 栈顶末尾三个字符为 abc 时直接删除
            if (t.length() >= 3 && "abc".equals(t.substring(t.length() - 3))) {
                t.delete(t.length() - 3, t.length());
            }
        }
        return t.isEmpty();
    }
}