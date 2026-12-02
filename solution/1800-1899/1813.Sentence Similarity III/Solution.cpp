// clang-format off
// ============================================================================
// 1813. 句子相似性 III - 方法一：双指针
//
// 【算法思路】
// 两句相似等价于较短句可以通过在某一处插入一段连续单词变成较长句，即较短句恰好是较长句的前缀与后缀拼接。
// 将两句按空格拆分为单词数组 words1 与 words2（保证前者长度 m >= 后者长度 n），
// 用指针 i 从左向右统计最长公共前缀单词数，用指针 j 从右向左统计最长公共后缀单词数；
// 若 i + j >= n，说明较短句的所有单词均被前后缀覆盖，返回 true，否则返回 false。
//
// 【图示推演】
// 示例: sentence1 = 「My name is Haley」(m=4), sentence2 = 「My Haley」(n=2)
//   公共前缀: words1[0]==words2[0] (「My」) -> i = 1
//   公共后缀: words1[3]==words2[1] (「Haley」) -> j = 1
//   i + j = 2 >= n(2) -> 返回 true。
//
// 【复杂度分析】
// 时间复杂度：O(L)，其中 L 为两句子总长度，分词与前后缀匹配均为线性。
// 空间复杂度：O(L)，存储拆分后的单词数组。
// ============================================================================
// clang-format on

class Solution {
public:
    bool areSentencesSimilar(string sentence1, string sentence2) {
        auto words1 = split(sentence1, ' ');
        auto words2 = split(sentence2, ' ');
        // 保证 words1 为较长句，简化后续前后缀匹配
        if (words1.size() < words2.size()) {
            swap(words1, words2);
        }
        int m = words1.size(), n = words2.size();
        int i = 0, j = 0;
        // 从左向右统计最长公共前缀单词数
        while (i < n && words1[i] == words2[i]) {
            ++i;
        }
        // 从右向左统计最长公共后缀单词数，最终判断 i + j >= n
        while (j < n && words1[m - 1 - j] == words2[n - 1 - j]) {
            ++j;
        }
        return i + j >= n;
    }

    vector<string> split(string& s, char delim) {
        stringstream ss(s);
        string item;
        vector<string> res;
        while (getline(ss, item, delim)) {
            res.emplace_back(item);
        }
        return res;
    }
};