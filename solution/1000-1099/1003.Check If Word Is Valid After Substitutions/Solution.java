// clang-format off
// ============================================================================
// 1003. 检查替换后的词是否有效 - 方法一：栈
// 【题目描述】
// 给你一个字符串 s ，请你判断它是否 有效 。
//
// 字符串 s 有效 需要满足：假设开始有一个空字符串 t = "" ，你可以执行 任意次 下述操作将 t 转换为 s ：
//
// - 将字符串 "abc" 插入到 t 中的任意位置。形式上，t 变为 t_left + "abc" + t_right，其中 t == t_left + t_right 。注意，t_left 和 t_right 可能为 空 。
//
// 如果字符串 s 有效，则返回 true；否则，返回 false。
//
// 示例 1：
//
// 输入：s = "aabcbc"
// 输出：true
// 解释：
// "" -> "abc" -> "aabcbc"
// 因此，"aabcbc" 有效。
//
// 示例 2：
//
// 输入：s = "abcabcababcc"
// 输出：true
// 解释：
// "" -> "abc" -> "abcabc" -> "abcabcabc" -> "abcabcababcc"
// 因此，"abcabcababcc" 有效。
//
// 示例 3：
//
// 输入：s = "abccba"
// 输出：false
// 解释：执行操作无法得到 "abccba" 。
//
// 提示：
//
// - 1 <= s.length <= 2 * 10^4
//
// - s 由字母 'a'、'b' 和 'c' 组成
//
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