// clang-format off
// ============================================================================
// 1678. 设计 Goal 解析器 - 方法一：字符串替换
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