// clang-format off
// ============================================================================
// 1255. 得分最高的单词集合 - 方法一：二进制枚举
//
// 【算法思路】
// 单词数量 n <= 14，总共至多有 2^14 = 16384 个子集，可直接用长度为 n 的二进制掩码 i 枚举所有单词组合。
// 先用数组 cnt[26] 统计字母表 letters 中各字母的可用存量。对每个掩码 i，统计被选中单词（i >> j & 1 == 1）所需的各字母总数 cur[26]。
// 若对全部 26 个字母都满足 cur[c] <= cnt[c]，说明该单词子集可由 letters 拼出，累加其总得分并更新最大值 ans。
//
// 【图示推演】
// words = [「dog」, 「cat」, 「dad」, 「good」], letters = {a:2, c:1, d:3, g:1, o:2}
// 掩码 i=1100 (选 「dad」 + 「good」): 需 {a:1, d:3, g:1, o:2} <= cnt (合法)
// 得分: 1*1 + 3*5 + 1*3 + 2*2 = 23 -> 更新 ans = 23
//
// 【复杂度分析】
// 时间复杂度：O(2^n * (n * M + C))，其中 n 为单词数，M 为单词最大长度，C = 26。
// 空间复杂度：O(C)，仅需常数大小的字母频次数组。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxScoreWords(vector<string>& words, vector<char>& letters, vector<int>& score) {
        int cnt[26]{};
        for (char& c : letters) {
            // 统计字母表 letters 中每个小写字母的可用次数
            cnt[c - 'a']++;
        }
        int n = words.size();
        int ans = 0;
        for (int i = 0; i < 1 << n; ++i) {
            int cur[26]{};
            for (int j = 0; j < n; ++j) {
                // 枚举二进制掩码 i 选中的所有单词，累加所需字母频次 cur
                if (i >> j & 1) {
                    for (char& c : words[j]) {
                        cur[c - 'a']++;
                    }
                }
            }
            bool ok = true;
            int t = 0;
            for (int j = 0; j < 26; ++j) {
                // 校验所需字母是否超出可用存量，合法则累计总得分并更新答案
                if (cur[j] > cnt[j]) {
                    ok = false;
                    break;
                }
                t += cur[j] * score[j];
            }
            if (ok && ans < t) {
                ans = t;
            }
        }
        return ans;
    }
};