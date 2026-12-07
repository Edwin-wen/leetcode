// clang-format off
// ============================================================================
// 1451. 重新排列句子中的单词 - 方法一：稳定排序
// 【题目描述】
// 「句子」是一个用空格分隔单词的字符串。给你一个满足下述格式的句子 text :
//
// - 句子的首字母大写
//
// - text 中的每个单词都用单个空格分隔。
//
// 请你重新排列 text 中的单词，使所有单词按其长度的升序排列。如果两个单词的长度相同，则保留其在原句子中的相对顺序。
//
// 请同样按上述格式返回新的句子。
//
// 示例 1：
//
// 输入：text = "Leetcode is cool"
// 输出："Is cool leetcode"
// 解释：句子中共有 3 个单词，长度为 8 的 "Leetcode" ，长度为 2 的 "is" 以及长度为 4 的 "cool" 。
// 输出需要按单词的长度升序排列，新句子中的第一个单词首字母需要大写。
//
// 示例 2：
//
// 输入：text = "Keep calm and code on"
// 输出："On and keep calm code"
// 解释：输出的排序情况如下：
// "On" 2 个字母。
// "and" 3 个字母。
// "keep" 4 个字母，因为存在长度相同的其他单词，所以它们之间需要保留在原句子中的相对顺序。
// "calm" 4 个字母。
// "code" 4 个字母。
//
// 示例 3：
//
// 输入：text = "To be or not to be"
// 输出："To be or to be not"
//
// 提示：
//
// - text 以大写字母开头，然后包含若干小写字母以及单词间的单个空格。
//
// - 1 <= text.length <= 10^5
//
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