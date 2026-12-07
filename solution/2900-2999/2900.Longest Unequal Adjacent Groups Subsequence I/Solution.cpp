// clang-format off
// ============================================================================
// 2900. 最长相邻不相等子序列 I - 方法一：贪心 + 一次遍历
//
// 【算法思路】
// groups 仅包含 0 和 1，相邻选中项要求组别不同，因此任意一段连续相同组别的区间中至多只能选出一个元素。
// 贪心选择每一段连续相同组别的第一个元素（即 i == 0 或 groups[i] != groups[i - 1]），既能与上一段衔接，又能得到最大可能长度。
//
// 【图示推演】
// 示例：words = [「a」, 「b」, 「c」, 「d」], groups = [1, 0, 1, 1]
// i=0 (g=1): 首个元素，选 「a」
// i=1 (g=0): != 1，选 「b」
// i=2 (g=1): != 0，选 「c」
// i=3 (g=1): == 1，跳过 => 返回 [「a」, 「b」, 「c」]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，单次遍历数组。
// - 空间复杂度：O(1)（不计返回结果数组）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> getLongestSubsequence(vector<string>& words, vector<int>& groups) {
        int n = groups.size();
        vector<string> ans;
        // 每段连续相同组别只取首个元素，保证相邻组别交替
        for (int i = 0; i < n; ++i) {
            // 将当前单词加入最长交替子序列
            if (i == 0 || groups[i] != groups[i - 1]) {
                ans.emplace_back(words[i]);
            }
        }
        return ans;
    }
};