// clang-format off
// ============================================================================
// 2114. 句子中的最多单词数 - 方法一：空格计数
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

class Solution {
    public int mostWordsFound(String[] sentences) {
        int ans = 0;
        for (var s : sentences) {
            int cnt = 1;
            for (int i = 0; i < s.length(); ++i) {
                // 遍历句子统计空格数，初始单词数为 1
                if (s.charAt(i) == ' ') {
                    ++cnt;
                }
            }
            // 更新最大单词数
            ans = Math.max(ans, cnt);
        }
        return ans;
    }
}