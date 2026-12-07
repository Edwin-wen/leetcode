// clang-format off
// ============================================================================
// 2490. 回环句 - 方法一：按空格分割模拟
// 【题目描述】
// 句子 是由单个空格分隔的一组单词，且不含前导或尾随空格。
//
// - 例如，"Hello World"、"HELLO"、"hello world hello world" 都是符合要求的句子。
//
// 单词 仅 由大写和小写英文字母组成。且大写和小写字母会视作不同字符。
//
// 如果句子满足下述全部条件，则认为它是一个 回环句 ：
//
// - 句子中每个单词的最后一个字符等于下一个单词的第一个字符。
//
// - 最后一个单词的最后一个字符和第一个单词的第一个字符相等。
//
// 例如，"leetcode exercises sound delightful"、"eetcode"、"leetcode eats soul" 都是回环句。然而，"Leetcode is cool"、"happy Leetcode"、"Leetcode" 和 "I like Leetcode" 都 不 是回环句。
//
// 给你一个字符串 sentence ，请你判断它是不是一个回环句。如果是，返回 true ；否则，返回 false 。
//
// 示例 1：
//
// 输入：sentence = "leetcode exercises sound delightful"
// 输出：true
// 解释：句子中的单词是 ["leetcode", "exercises", "sound", "delightful"] 。
// - leetcode 的最后一个字符和 exercises 的第一个字符相等。
// - exercises 的最后一个字符和 sound 的第一个字符相等。
// - sound 的最后一个字符和 delightful 的第一个字符相等。
// - delightful 的最后一个字符和 leetcode 的第一个字符相等。
// 这个句子是回环句。
//
// 示例 2：
//
// 输入：sentence = "eetcode"
// 输出：true
// 解释：句子中的单词是 ["eetcode"] 。
// - eetcode 的最后一个字符和 eetcode 的第一个字符相等。
// 这个句子是回环句。
//
// 示例 3：
//
// 输入：sentence = "Leetcode is cool"
// 输出：false
// 解释：句子中的单词是 ["Leetcode", "is", "cool"] 。
// - Leetcode 的最后一个字符和 is 的第一个字符 不 相等。
// 这个句子 不 是回环句。
//
// 提示：
//
// - 1 <= sentence.length <= 500
//
// - sentence 仅由大小写英文字母和空格组成
//
// - sentence 中的单词由单个空格进行分隔
//
// - 不含任何前导或尾随空格
//
// 【算法思路】
// 将句子按单个空格分割为单词数组 ss，长度为 n。
// 遍历每个单词 ss[i]，检查其末尾字符是否等于下一个单词 ss[(i + 1) % n] 的首字符（取模自然处理末词与首词的衔接）。
// 若全部匹配则返回 true，否则一旦不匹配立即返回 false。
// 【图示推演】
// 示例: 「leetcode exercises sound delightful」
// 单词列表: [「leetcode」, 「exercises」, 「sound」, 「delightful」]
// e == e, s == s, d == d, l == l -> 全部匹配，返回 true。
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为句子长度，分割与遍历均为线性时间。
// 空间复杂度：O(n)，存储分割后的单词数组占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    bool isCircularSentence(string sentence) {
        // 按空格切分为单词数组
        auto ss = split(sentence, ' ');
        int n = ss.size();
        for (int i = 0; i < n; ++i) {
            // 检查当前单词尾字符与下一单词（循环取模）首字符是否相等
            if (ss[i].back() != ss[(i + 1) % n][0]) {
                return false;
            }
        }
        return true;
    }

    vector<string> split(string& s, char delim) {
        stringstream ss(s);
        string item;
        vector<string> res;
        // 使用 stringstream 按分隔符提取每个单词
        while (getline(ss, item, delim)) {
            res.emplace_back(item);
        }
        return res;
    }
};