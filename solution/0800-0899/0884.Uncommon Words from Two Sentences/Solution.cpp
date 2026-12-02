// clang-format off
// ============================================================================
// 884. 两句话中的不常见单词 - 方法一：哈希表计数
//
// 【算法思路】
// 「在其中一个句子中恰好出现一次，且在另一个句子中未出现」等价于「将两个句子的所有单词合并后，总出现次数恰好为 1」。
// 使用哈希表统计 s1 和 s2 按空格拆分后所有单词的出现频次，最后收集所有频次等于 1 的单词即可。
//
// 【图示推演】
// 示例：s1 = 「this apple is sweet」, s2 = 「this apple is sour」
// 合并计数：{this: 2, apple: 2, is: 2, sweet: 1, sour: 1}
// 筛选频次为 1 的单词 -> [「sweet」, 「sour」]
//
// 【复杂度分析】
// - 时间复杂度：O(m + n)，其中 m、n 分别为 s1 和 s2 的长度，拆分与哈希统计均为线性时间。
// - 空间复杂度：O(m + n)，哈希表存储所有出现过的单词。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> uncommonFromSentences(string s1, string s2) {
        unordered_map<string, int> cnt;
        auto add = [&](string& s) {
            stringstream ss(s);
            string w;
            // 利用 stringstream 按空格拆分单词并累加到哈希表
            while (ss >> w) ++cnt[move(w)];
        };
        // 将两个句子的单词合并统计到同一频次表中
        add(s1);
        add(s2);
        vector<string> ans;
        for (auto& [s, v] : cnt)
            // 仅在合并后总频次为 1 的单词才是不常见单词
            if (v == 1) ans.emplace_back(s);
        return ans;
    }
};