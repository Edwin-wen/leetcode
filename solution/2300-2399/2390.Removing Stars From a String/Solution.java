// clang-format off
// ============================================================================
// 2390. 从字符串中移除星号 - 方法一：栈模拟
// 【算法思路】
// 每次遇到星号需要删除其左侧最近的非星号字符，恰好符合栈「后进先出」的特性。
// 从左到右遍历字符串 s：遇到普通字母入栈，遇到星号则弹出栈顶字母，遍历结束后栈内剩余字符拼接即为答案。
// 【图示推演】
// 以 s = 「leet**cod*e」 为例，栈变化如下：
//   读入 l,e,e,t -> 栈: [l, e, e, t]
//   读入 *       -> 弹栈 t，栈: [l, e, e]
//   读入 *       -> 弹栈 e，栈: [l, e]
//   读入 c,o,d   -> 栈: [l, e, c, o, d]
//   读入 *       -> 弹栈 d，栈: [l, e, c, o]
//   读入 e       -> 栈: [l, e, c, o, e] => 返回 「lecoe」
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 s 的长度，每个字符至多入栈和出栈各一次。
// 空间复杂度：O(n)（若不计返回值字符串所占空间，C++/Rust 等语言直接复用返回值可视作 O(1) 额外空间）。
// ============================================================================
// clang-format on

class Solution {
    public String removeStars(String s) {
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < s.length(); ++i) {
            if (s.charAt(i) == '*') {
                // 遇到星号删除 StringBuilder 末尾字符
                ans.deleteCharAt(ans.length() - 1);
            } else {
                // 普通字符直接追加到末尾
                ans.append(s.charAt(i));
            }
        }
        return ans.toString();
    }
}