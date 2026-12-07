// clang-format off
// ============================================================================
// 1678. 设计 Goal 解析器 - 方法二：字符串遍历
//
// 【题目描述】
// 请你设计一个可以解释字符串 command 的 Goal 解析器 。command 由 "G"、"()" 和/或 "(al)" 按某种顺序组成。Goal 解析器会将 "G" 解释为字符串 "G"、"()" 解释为字符串 "o" ，"(al)" 解释为字符串 "al" 。然后，按原顺序将经解释得到的字符串连接成一个字符串。
//
// 给你字符串 command ，返回 Goal 解析器 对 command 的解释结果。
//
// 示例 1：
//
// 输入：command = "G()(al)"
// 输出："Goal"
// 解释：Goal 解析器解释命令的步骤如下所示：
// G -> G
// () -> o
// (al) -> al
// 最后连接得到的结果是 "Goal"
//
// 示例 2：
//
// 输入：command = "G()()()()(al)"
// 输出："Gooooal"
//
// 示例 3：
//
// 输入：command = "(al)G(al)()()G"
// 输出："alGalooG"
//
// 提示：
//
// - 1 <= command.length <= 100
//
// - command 由 "G"、"()" 和/或 "(al)" 按某种顺序组成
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