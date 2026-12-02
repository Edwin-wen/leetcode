// clang-format off
// ============================================================================
// 1768. 交替合并字符串 - 方法一：直接模拟
//
// 【算法思路】
// 从下标 0 开始同步遍历 word1 和 word2，每轮先判断 i < m 追加 word1[i]，再判断 i < n 追加 word2[i]。
// 当较短字符串遍历完毕后，循环继续把较长字符串剩余字符顺次追加到结果末尾。
//
// 【图示推演】
// 以 word1 = 「ab」, word2 = 「pqrs」 为例：
//   i=0: 取 'a', 取 'p' -> 「ap」
//   i=1: 取 'b', 取 'q' -> 「apbq」
//   i=2: word1 结束, 取 'r' -> 「apbqr」
//   i=3: word1 结束, 取 's' -> 「apbqrs」
//
// 【复杂度分析】
// 时间复杂度：O(m + n)，其中 m、n 分别为两字符串长度。
// 空间复杂度：O(1) 额外空间（不计返回结果字符串）。
// ============================================================================
// clang-format on

class Solution {
public:
    string mergeAlternately(string word1, string word2) {
        int m = word1.size(), n = word2.size();
        string ans;
        for (int i = 0; i < m || i < n; ++i) {
            // 若 word1 当前下标有效则追加该字符
            if (i < m) ans += word1[i];
            // 若 word2 当前下标有效则追加该字符
            if (i < n) ans += word2[i];
        }
        return ans;
    }
};