// clang-format off
// ============================================================================
// 2129. 将标题首字母大写 - 方法一：模拟
// 【题目描述】
// 给你一个字符串 title ，它由单个空格连接一个或多个单词组成，每个单词都只包含英文字母。请你按以下规则将每个单词的首字母 大写 ：
//
// - 如果单词的长度为 1 或者 2 ，所有字母变成小写。
//
// - 否则，将单词首字母大写，剩余字母变成小写。
//
// 请你返回 大写后 的 title 。
//
// 示例 1：
//
// 输入：title = "capiTalIze tHe titLe"
// 输出："Capitalize The Title"
// 解释：
// 由于所有单词的长度都至少为 3 ，将每个单词首字母大写，剩余字母变为小写。
//
// 示例 2：
//
// 输入：title = "First leTTeR of EACH Word"
// 输出："First Letter of Each Word"
// 解释：
// 单词 "of" 长度为 2 ，所以它保持完全小写。
// 其他单词长度都至少为 3 ，所以其他单词首字母大写，剩余字母小写。
//
// 示例 3：
//
// 输入：title = "i lOve leetcode"
// 输出："i Love Leetcode"
// 解释：
// 单词 "i" 长度为 1 ，所以它保留小写。
// 其他单词长度都至少为 3 ，所以其他单词首字母大写，剩余字母小写。
//
// 提示：
//
// - 1 <= title.length <= 100
//
// - title 由单个空格隔开的单词组成，且不含有任何前导或后缀空格。
//
// - 每个单词由大写和小写英文字母组成，且都是 非空 的。
//
// 【算法思路】
// 按单个空格将字符串 title 切分为若干单词，每个单词的处理规则相互独立。
// 若单词长度小于 3（即 1 或 2），则全部转为小写；否则将首字母转为大写、其余字母转为小写；最后用单个空格拼接所有单词返回。
// 【图示推演】
// 以 title = 「First leTTeR of EACH Word」 为例：
//   切分单词: [「First」, 「leTTeR」, 「of」, 「EACH」, 「Word」]
//   逐词转换: 「First」(长5)->「First」, 「leTTeR」(长6)->「Letter」, 「of」(长2)->「of」
//   拼接结果: 「First Letter of Each Word」
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为字符串 title 的长度。
// ============================================================================
// clang-format on

class Solution {
public:
    string capitalizeTitle(string title) {
        // 先将整个标题统一转为小写
        transform(title.begin(), title.end(), title.begin(), ::tolower);
        istringstream ss(title);
        string ans;
        while (ss >> title) {
            if (title.size() > 2) {
                // 长度大于 2 的单词将首字母转为大写
                title[0] = toupper(title[0]);
            }
            ans += title;
            ans += " ";
        }
        // 移除末尾多余的一个空格
        ans.pop_back();
        return ans;
    }
};