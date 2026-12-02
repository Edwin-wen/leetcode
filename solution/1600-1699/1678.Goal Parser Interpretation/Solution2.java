// clang-format off
// ============================================================================
// 1678. 设计 Goal 解析器 - 方法二：字符串遍历
//
// 【算法思路】
// 一次遍历字符串 command，按当前字符 c 分类拼接结果：
// 若 c 为 「G」 直接追加；若 c 为 「(」 则向前看一位，下一字符为 「)」 则追加 「o」，否则追加 「al」；其余字符忽略。
//
// 【图示推演】
// 以 command = 「G()(al)」 为例：
//   i=0 「G」 -> ans = 「G」
//   i=1 「(」，下位 「)」 -> ans = 「Go」
//   i=3 「(」，下位 「a」 -> ans = 「Goal」
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历字符串。
// 空间复杂度：O(1)，不计返回值本身，仅使用常数级辅助变量。
// ============================================================================
// clang-format on

class Solution {
    public String interpret(String command) {
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < command.length(); ++i) {
            char c = command.charAt(i);
            // 遇到 「G」 直接追加
            if (c == 'G') {
                ans.append(c);
            } else if (c == '(') {
                // 遇到 「(」 时根据下一字符决定追加 「o」 或 「al」
                ans.append(command.charAt(i + 1) == ')' ? "o" : "al");
            }
        }
        return ans.toString();
    }
}