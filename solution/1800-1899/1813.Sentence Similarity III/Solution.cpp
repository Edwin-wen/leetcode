// clang-format off
// ============================================================================
// 1813. 句子相似性 III - 方法一：双指针
//
// 【题目描述】
// 给定两个字符串 sentence1 和 sentence2，每个表示由一些单词组成的一个句子。句子是一系列由 单个 空格分隔的 单词，且开头和结尾没有多余空格。每个单词都只包含大写和小写英文字母。
//
// 如果两个句子 s1 和 s2 ，可以通过往其中一个句子插入一个任意的句子（可以是空句子）而得到另一个句子，那么我们称这两个句子是 相似的 。注意，插入的句子必须与现有单词用空白隔开。
//
// 比方说，
//
// - s1 = "Hello Jane" 与 s2 = "Hello my name is Jane"，我们可以往 s1 中 "Hello" 和 "Jane" 之间插入 "my name is" 得到 s2 。
//
// - s1 = "Frog cool" 与 s2 = "Frogs are cool" 不是相似的，因为尽管往 s1 中插入 "s are"，它没有与 "Frog" 用空格隔开。
//
// 给你两个句子 sentence1 和 sentence2 ，如果 sentence1 和 sentence2 是 相似 的，请你返回 true ，否则返回 false 。
//
// 示例 1：
//
// 输入：sentence1 = "My name is Haley", sentence2 = "My Haley"
//
// 输出：true
//
// 解释：可以往 sentence2 中 "My" 和 "Haley" 之间插入 "name is" ，得到 sentence1 。
//
// 示例 2：
//
// 输入：sentence1 = "of", sentence2 = "A lot of words"
//
// 输出：false
//
// 解释：没法往这两个句子中的一个句子只插入一个句子就得到另一个句子。
//
// 示例 3：
//
// 输入：sentence1 = "Eating right now", sentence2 = "Eating"
//
// 输出：true
//
// 解释：可以往 sentence2 的结尾插入 "right now" 得到 sentence1 。
//
// 提示：
//
// - 1 <= sentence1.length, sentence2.length <= 100
//
// - sentence1 和 sentence2 都只包含大小写英文字母和空格。
//
// - sentence1 和 sentence2 中的单词都只由单个空格隔开。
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