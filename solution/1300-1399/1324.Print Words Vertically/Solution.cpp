// clang-format off
// ============================================================================
// 1324. 竖直打印单词 - 方法一：模拟
// 【算法思路】
// 先按空格将字符串 s 拆分为单词数组 words，并求出最长单词的长度 n（即竖直打印后的行数）。
// 对每一行 j（0 <= j < n），依次取出每个单词的第 j 个字符（长度不足时补空格），再去除该行末尾多余的空格后加入结果列表。
// 【图示推演】
// 示例：s = 「TO BE OR NOT TO BE」 -> words = [TO, BE, OR, NOT, TO, BE], n = 3
// j = 0: 「TBONTB」
// j = 1: 「OEROOE」
// j = 2: 「   T  」 -> 去除尾随空格 -> 「   T」
// 【复杂度分析】
// 时间复杂度：O(w * n)，其中 w 为单词数，n 为最长单词长度。
// 空间复杂度：O(w * n)，用于存储拆分后的单词与构造结果。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> printVertically(string s) {
        stringstream ss(s);
        vector<string> words;
        string word;
        int n = 0;
        while (ss >> word) {
            words.emplace_back(word);
            // 记录最长单词的长度 n 作为输出行数
            n = max(n, (int) word.size());
        }
        vector<string> ans;
        for (int j = 0; j < n; ++j) {
            string t;
            for (auto& w : words) {
                // 按列收集第 j 个字符，越界则用空格补齐
                t += j < w.size() ? w[j] : ' ';
            }
            while (t.size() && t.back() == ' ') {
                // 弹出当前行末尾多余的空格
                t.pop_back();
            }
            ans.emplace_back(t);
        }
        return ans;
    }
};