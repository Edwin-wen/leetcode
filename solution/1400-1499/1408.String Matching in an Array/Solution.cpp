// clang-format off
// ============================================================================
// 1408. 数组中的字符串匹配 - 方法一：暴力枚举
// 【题目描述】
// 给你一个字符串数组 words ，数组中的每个字符串都可以看作是一个单词。请你按 任意 顺序返回 words 中是其他单词的 子字符串 的所有单词。
//
// 示例 1：
//
// 输入：words = ["mass","as","hero","superhero"]
// 输出：["as","hero"]
// 解释："as" 是 "mass" 的子字符串，"hero" 是 "superhero" 的子字符串。
// ["hero","as"] 也是有效的答案。
//
// 示例 2：
//
// 输入：words = ["leetcode","et","code"]
// 输出：["et","code"]
// 解释："et" 和 "code" 都是 "leetcode" 的子字符串。
//
// 示例 3：
//
// 输入：words = ["blue","green","bu"]
// 输出：[]
//
// 提示：
//
// - 1 <= words.length <= 100
//
// - 1 <= words[i].length <= 30
//
// - words[i] 仅包含小写英文字母。
//
// - 题目数据 保证 words 的每个字符串都是独一无二的。
//
// 【算法思路】
// 由于 words 长度不超过 100 且单个单词长度不超过 30，直接双重循环枚举所有有序对 (i, j)（i != j）。
// 判断 words[i] 是否为 words[j] 的子串；一旦命中即加入答案并跳出内层循环，避免重复添加。
// 【图示推演】
// 以 words = [「mass」, 「as」, 「hero」, 「superhero」] 为例：
// i=0 (「mass」)：不是其余任一词的子串 -> 跳过
// i=1 (「as」)  ：是 「mass」 的子串 -> 加入答案，break
// i=2 (「hero」)：是 「superhero」 的子串 -> 加入答案，break
// 最终返回 [「as」, 「hero」]
// 【复杂度分析】
// 时间复杂度：O(n^2 * L^2)，n 为单词数，L 为最大单词长度；空间复杂度：O(1)（不含返回值）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> stringMatching(vector<string>& words) {
        vector<string> ans;
        int n = words.size();
        for (int i = 0; i < n; ++i) {
            // 枚举其他单词 j 判断 words[i] 是否为其子串
            for (int j = 0; j < n; ++j) {
                // 命中子串后加入答案
                if (i != j && words[j].find(words[i]) != string::npos) {
                    ans.push_back(words[i]);
                    // 找到一个包含者即可提前结束内层循环
                    break;
                }
            }
        }
        return ans;
    }
};