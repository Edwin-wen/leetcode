// clang-format off
// ============================================================================
// 1678. 设计 Goal 解析器 - 方法一：字符串替换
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
// 输入字符串 command 仅由 「G」、「()」 和 「(al)」 三种合法片段拼接而成，彼此无歧义。
// 直接依次将所有 「()」 替换为 「o」，再将所有 「(al)」 替换为 「al」 即可得到最终解析结果。
//
// 【图示推演】
// 以 command = 「G()(al)」 为例：
//   第 1 步替换 「()」 -> 「o」：得到 「Go(al)」
//   第 2 步替换 「(al)」 -> 「al」：得到 「Goal」
//   返回最终结果 「Goal」
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串长度，两次扫描替换。
// 空间复杂度：O(n)，存储替换后的新字符串。
// ============================================================================
// clang-format on

class Solution {
public:
    string interpret(string command) {
        // 循环将所有 「()」 替换为 「o」
        while (command.find("()") != -1) command.replace(command.find("()"), 2, "o");
        // 循环将所有 「(al)」 替换为 「al」
        while (command.find("(al)") != -1) command.replace(command.find("(al)"), 4, "al");
        return command;
    }
};