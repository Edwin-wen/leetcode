// clang-format off
// ============================================================================
// 1592. 重新排列单词间的空格 - 方法一：字符串模拟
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
