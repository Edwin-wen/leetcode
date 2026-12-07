// clang-format off
// ============================================================================
// 1592. 重新排列单词间的空格 - 方法一：字符串模拟
//
// 【题目描述】
// 给你一个字符串 text ，该字符串由若干被空格包围的单词组成。每个单词由一个或者多个小写英文字母组成，并且两个单词之间至少存在一个空格。题目测试用例保证 text 至少包含一个单词 。
//
// 请你重新排列空格，使每对相邻单词之间的空格数目都 相等 ，并尽可能 最大化 该数目。如果不能重新平均分配所有空格，请 将多余的空格放置在字符串末尾 ，这也意味着返回的字符串应当与原 text 字符串的长度相等。
//
// 返回 重新排列空格后的字符串 。
//
// 示例 1：
//
// 输入：text = " this is a sentence "
// 输出："this is a sentence"
// 解释：总共有 9 个空格和 4 个单词。可以将 9 个空格平均分配到相邻单词之间，相邻单词间空格数为：9 / (4-1) = 3 个。
//
// 示例 2：
//
// 输入：text = " practice makes perfect"
// 输出："practice makes perfect "
// 解释：总共有 7 个空格和 3 个单词。7 / (3-1) = 3 个空格加上 1 个多余的空格。多余的空格需要放在字符串的末尾。
//
// 示例 3：
//
// 输入：text = "hello world"
// 输出："hello world"
//
// 示例 4：
//
// 输入：text = " walks udp package into bar a"
// 输出："walks udp package into bar a "
//
// 示例 5：
//
// 输入：text = "a"
// 输出："a"
//
// 提示：
//
// - 1 <= text.length <= 100
//
// - text 由小写英文字母和 ' ' 组成
//
// - text 中至少包含一个单词
//
// 【算法思路】
// 1. 统计原字符串 text 中的空格总数 spaces，并按空白切分出所有单词列表 words。
// 2. 若仅包含 1 个单词，则将全部 spaces 个空格追加在该单词末尾。
// 3. 否则共有 m = words.length - 1 个间隔：每个间隔分配 cnt = spaces / m 个空格，剩余 mod = spaces % m 个空格追加到字符串末尾。
//
// 【图示推演】
// text = 「  practice   makes   perfect」
// spaces = 7, words = [「practice」, 「makes」, 「perfect」] (间隔数 m = 2)
// 每间隔空格 cnt = 7 / 2 = 3，末尾余数 mod = 7 % 2 = 1
// 拼接结果: 「practice   makes   perfect 」
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为字符串 text 的长度。
// - 空间复杂度：O(n)，用于存储切分后的单词与拼接结果。
// ============================================================================
// clang-format on

class Solution {
public:
    string reorderSpaces(string text) {
        // 统计空格总数并切分出所有单词
        int spaces = ranges::count(text, ' ');
        auto words = split(text);

        if (words.size() == 1) {
            // 仅有一个单词时，所有空格全部放在末尾
            return words[0] + string(spaces, ' ');
        }

        // 计算相邻单词间均分的空格数 cnt 与末尾余数 mod
        int cnt = spaces / (words.size() - 1);
        int mod = spaces % (words.size() - 1);

        string result = join(words, string(cnt, ' '));
        result += string(mod, ' ');

        return result;
    }

private:
    vector<string> split(const string& text) {
        vector<string> words;
        istringstream stream(text);
        string word;
        while (stream >> word) {
            words.push_back(word);
        }
        return words;
    }

    string join(const vector<string>& words, const string& separator) {
        ostringstream result;
        for (size_t i = 0; i < words.size(); ++i) {
            result << words[i];
            if (i < words.size() - 1) {
                result << separator;
            }
        }
        return result.str();
    }
};
