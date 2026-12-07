// clang-format off
// ============================================================================
// 1455. 检查单词是否为句中其他单词的前缀 - 方法一：按空格分割并逐词匹配前缀
// 【题目描述】
// 给你一个字符串 sentence 作为句子并指定检索词为 searchWord ，其中句子由若干用 单个空格 分隔的单词组成。请你检查检索词 searchWord 是否为句子 sentence 中任意单词的前缀。
//
// 如果 searchWord 是某一个单词的前缀，则返回句子 sentence 中该单词所对应的下标（下标从 1 开始）。如果 searchWord 是多个单词的前缀，则返回匹配的第一个单词的下标（最小下标）。如果 searchWord 不是任何单词的前缀，则返回 -1 。
//
// 字符串 s 的 前缀 是 s 的任何前导连续子字符串。
//
// 示例 1：
//
// 输入：sentence = "i love eating burger", searchWord = "burg"
// 输出：4
// 解释："burg" 是 "burger" 的前缀，而 "burger" 是句子中第 4 个单词。
//
// 示例 2：
//
// 输入：sentence = "this problem is an easy problem", searchWord = "pro"
// 输出：2
// 解释："pro" 是 "problem" 的前缀，而 "problem" 是句子中第 2 个也是第 6 个单词，但是应该返回最小下标 2 。
//
// 示例 3：
//
// 输入：sentence = "i am tired", searchWord = "you"
// 输出：-1
// 解释："you" 不是句子中任何单词的前缀。
//
// 提示：
//
// - 1 <= sentence.length <= 100
//
// - 1 <= searchWord.length <= 10
//
// - sentence 由小写英文字母和空格组成。
//
// - searchWord 由小写英文字母组成。
//
// 【算法思路】
// 将句子按空格拆分为单词序列，按从左到右的顺序检查每个单词是否以 searchWord 开头。
// 遇到第一个满足前缀条件的单词时立即返回其 1-based 下标；若全部不匹配则返回 -1。
// 【图示推演】
// sentence = 「i love eating burger」, searchWord = 「burg」
// 单词 1: 「i」      -> 非前缀
// 单词 2: 「love」   -> 非前缀
// 单词 3: 「eating」 -> 非前缀
// 单词 4: 「burger」 -> 以 「burg」 开头 -> 返回 4
// 【复杂度分析】
// 时间复杂度 O(m * n)（最坏情况），空间复杂度 O(m)，其中 m 为句子长度，n 为检索词长度。
// ============================================================================
// clang-format on

class Solution {
public:
    int isPrefixOfWord(string sentence, string searchWord) {
        stringstream ss(sentence);
        string s;
        // 按空格流式读取单词并维护 1-based 序号 i
        for (int i = 1; ss >> s; ++i) {
            // 若 searchWord 出现在单词起始位置 0，则为前缀，直接返回 i
            if (s.find(searchWord) == 0) {
                return i;
            }
        }
        return -1;
    }
};