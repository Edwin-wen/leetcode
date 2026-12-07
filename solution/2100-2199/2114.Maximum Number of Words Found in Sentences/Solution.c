// clang-format off
// ============================================================================
// 2114. 句子中的最多单词数 - 方法一：空格计数
// 【题目描述】
// 一个 句子 由一些 单词 以及它们之间的单个空格组成，句子的开头和结尾不会有多余空格。
//
// 给你一个字符串数组 sentences ，其中 sentences[i] 表示单个 句子 。
//
// 请你返回单个句子里 单词的最多数目 。
//
// 示例 1：
//
// 输入：sentences = ["alice and bob love leetcode", "i think so too", "this is great thanks very much"]
// 输出：6
// 解释：
// - 第一个句子 "alice and bob love leetcode" 总共有 5 个单词。
// - 第二个句子 "i think so too" 总共有 4 个单词。
// - 第三个句子 "this is great thanks very much" 总共有 6 个单词。
// 所以，单个句子中有最多单词数的是第三个句子，总共有 6 个单词。
//
// 示例 2：
//
// 输入：sentences = ["please wait", "continue to fight", "continue to win"]
// 输出：3
// 解释：可能有多个句子有相同单词数。
// 这个例子中，第二个句子和第三个句子（加粗斜体）有相同数目的单词数。
//
// 提示：
//
// - 1 <= sentences.length <= 100
//
// - 1 <= sentences[i].length <= 100
//
// - sentences[i] 只包含小写英文字母和 ' ' 。
//
// - sentences[i] 的开头和结尾都没有空格。
//
// - sentences[i] 中所有单词由单个空格隔开。
//
// 【算法思路】
// 题目保证每个句子首尾无空格且相邻单词之间恰好由单个空格分隔。
// 因此一个句子的单词数严格等于其中空格字符 ' ' 的数量加 1，无需真正分词。
// 遍历所有句子，统计每个句子的空格数加 1 并维护最大值即可。
// 【图示推演】
// 示例: sentences = [「alice and bob love leetcode」, 「i think so too」, 「this is great thanks very much」]
// 句 1: 4 个空格 -> 4 + 1 = 5 个单词
// 句 2: 3 个空格 -> 3 + 1 = 4 个单词
// 句 3: 5 个空格 -> 5 + 1 = 6 个单词 -> 最大值为 6
// 【复杂度分析】
// 时间复杂度：O(L)，其中 L 为所有句子的总字符数。
// 空间复杂度：O(1)，仅使用常数额外空间。
// ============================================================================
// clang-format on

#define max(a, b) (((a) > (b)) ? (a) : (b))

int mostWordsFound(char** sentences, int sentencesSize) {
    int ans = 0;
    for (int i = 0; i < sentencesSize; i++) {
        char* s = sentences[i];
        // 单词数初始为 1，每遇到一个空格则单词数加一
        int count = 1;
        for (int j = 0; s[j]; j++) {
            // 统计当前句子中的空格数量
            if (s[j] == ' ') {
                count++;
            }
        }
        // 更新所有句子中的最大单词数
        ans = max(ans, count);
    }
    return ans;
}