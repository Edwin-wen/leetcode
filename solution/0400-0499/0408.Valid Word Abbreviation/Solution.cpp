// clang-format off
// ============================================================================
// 408. 有效单词缩写 - 方法一：模拟（双指针）
//
// 【题目描述】
// 字符串可以用 缩写 进行表示，缩写 的方法是将任意数量的 不相邻 的子字符串替换为相应子串的长度。例如，字符串 "substitution" 可以缩写为（不止这几种方法）：
//
// - "s10n" ("s ubstitutio n")
//
// - "sub4u4" ("sub stit u tion")
//
// - "12" ("substitution")
//
// - "su3i1u2on" ("su bst i t u ti on")
//
// - "substitution" (没有替换子字符串)
//
// 下列是不合法的缩写：
//
// - "s55n" ("s ubsti tutio n"，两处缩写相邻)
//
// - "s010n" (缩写存在前导零)
//
// - "s0ubstitution" (缩写是一个空字符串)
//
// 给你一个字符串单词 word 和一个缩写 abbr ，判断这个缩写是否可以是给定单词的缩写。
//
// 子字符串是字符串中连续的非空字符序列。
//
// 示例 1：
//
// 输入：word = "internationalization", abbr = "i12iz4n"
// 输出：true
// 解释：单词 "internationalization" 可以缩写为 "i12iz4n" ("i nternational iz atio n") 。
//
// 示例 2：
//
// 输入：word = "apple", abbr = "a2e"
// 输出：false
// 解释：单词 "apple" 无法缩写为 "a2e" 。
//
// 提示：
//
// - 1 <= word.length <= 20
//
// - word 仅由小写英文字母组成
//
// - 1 <= abbr.length <= 10
//
// - abbr 由小写英文字母和数字组成
//
// - abbr 中的所有数字均符合 32-bit 整数范围
//
// 【算法思路】
// 使用双指针 i、j 分别遍历原单词 word（长度 m）与缩写 abbr（长度 n），并用变量 x 累积当前解析到的连续数字。
// 当 abbr[j] 为数字时，若出现前导零（abbr[j] == 「0」 且 x == 0）直接返回 false，否则更新 x = x * 10 + digit。
// 当 abbr[j] 为字母时，先将 i 跳过 x 个字符并把 x 归零，再检查是否越界或字符失配；循环结束后校验 i + x == m && j == n。
//
// 【图示推演】
// 以 word = 「internationalization」(m=20), abbr = 「i12iz4n」(n=7) 为例：
//   j=0 「i」: i+=0 -> word[0]==「i」, i=1
//   j=1..2 「12」: x = 12
//   j=3 「i」: i+=12 -> i=13, x=0 -> word[13]==「i」, i=14
//   j=4 「z」: word[14]==「z」, i=15
//   j=5 「4」: x = 4
//   j=6 「n」: i+=4 -> i=19, x=0 -> word[19]==「n」, i=20
//   结束: i + x = 20 == m 且 j = 7 == n -> true
//
// 【复杂度分析】
// 时间复杂度：O(m + n)，双指针各自单向扫描一遍字符串。
// 空间复杂度：O(1)，仅使用常数个整型变量。
// ============================================================================
// clang-format on

class Solution {
public:
    bool validWordAbbreviation(string word, string abbr) {
        int m = word.size(), n = abbr.size();
        int i = 0, j = 0, x = 0;
        for (; i < m && j < n; ++j) {
            if (isdigit(abbr[j])) {
                // 缩写数字不允许出现前导零（如「01」或「0」）
                if (abbr[j] == '0' && x == 0) {
                    return false;
                }
                // 累加连续数字代表的跳过字符数
                x = x * 10 + (abbr[j] - '0');
            } else {
                // 遇到字母时先兑现之前累积的跳过步数 x 并清零
                i += x;
                x = 0;
                if (i >= m || word[i] != abbr[j]) {
                    return false;
                }
                ++i;
            }
        }
        // 检查末尾可能残留的 x 是否恰好消耗完 word 且 abbr 也遍历完毕
        return i + x == m && j == n;
    }
};