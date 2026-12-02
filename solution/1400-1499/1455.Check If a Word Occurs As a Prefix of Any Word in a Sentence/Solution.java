// clang-format off
// ============================================================================
// 1455. 检查单词是否为句中其他单词的前缀 - 方法一：按空格分割并逐词匹配前缀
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
    public int isPrefixOfWord(String sentence, String searchWord) {
        String[] words = sentence.split(" ");
        for (int i = 0; i < words.length; ++i) {
            // 检查当前单词是否以 searchWord 开头
            if (words[i].startsWith(searchWord)) {
                // 返回 1-based 单词下标
                return i + 1;
            }
        }
        return -1;
    }
}