// clang-format off
// ============================================================================
// 1451. 重新排列句子中的单词 - 方法一：稳定排序
// 【算法思路】
// 将句子按空格拆分为单词列表，先把原句首单词首字母转为小写。
// 按单词长度升序进行稳定排序（保持等长单词的原相对顺序），再将新句首单词首字母大写并用空格拼接返回。
// 【图示推演】
// text = 「Leetcode is cool」
// 拆分并小写首词 -> [「leetcode」, 「is」, 「cool」]
// 按长度稳定排序 -> [「is」(2), 「cool」(4), 「leetcode」(8)]
// 首词首字母大写并拼接 -> 「Is cool leetcode」
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为句子长度。
// ============================================================================
// clang-format on

class Solution {
public:
    string arrangeWords(string text) {
        vector<string> words;
        stringstream ss(text);
        string t;
        while (ss >> t) {
            words.push_back(t);
        }
        // 将原句首单词的首字母转为小写
        words[0][0] = tolower(words[0][0]);
        // 按单词长度升序稳定排序，保留等长单词的原顺序
        stable_sort(words.begin(), words.end(), [](const string& a, const string& b) {
            return a.size() < b.size();
        });
        string ans = "";
        for (auto& s : words) {
            ans += s + " ";
        }
        ans.pop_back();
        // 将重排后句子的首字母转为大写
        ans[0] = toupper(ans[0]);
        return ans;
    }
};