// clang-format off
// ============================================================================
// 1002. 查找共用字符 - 方法一：计数
// 【题目描述】
// 给你一个字符串数组 words ，请你找出所有在 words 的每个字符串中都出现的共用字符（包括重复字符），并以数组形式返回。你可以按 任意顺序 返回答案。
//
// 示例 1：
//
// 输入：words = ["bella","label","roller"]
// 输出：["e","l","l"]
//
// 示例 2：
//
// 输入：words = ["cool","lock","cook"]
// 输出：["c","o"]
//
// 提示：
//
// - 1 <= words.length <= 100
//
// - 1 <= words[i].length <= 100
//
// - words[i] 由小写英文字母组成
//
// 【算法思路】
// 一个字符在最终答案中出现的次数，等于它在 words 每个字符串中出现次数的最小值。
// 维护长度为 26 的数组 cnt 记录每个小写字母在所有已遍历单词中的最小出现次数，逐个统计当前单词的字母频次数组 t 并对每个字母取 cnt[i] = min(cnt[i], t[i])，最后按 cnt[i] 展开输出即可。
// 【图示推演】
// 示例：words = [「bella」, 「label」, 「roller」]
//   「bella」 -> {b:1, e:1, l:2, a:1}
//   与 「label」 取 min -> {b:1, e:1, l:2, a:1}
//   与 「roller」 取 min -> {e:1, l:2} -> 展开得 [「e」, 「l」, 「l」]
// 【复杂度分析】
// 时间复杂度：O(n * |Sigma| + L)，其中 L 为所有字符串总长度，|Sigma| = 26。空间复杂度：O(|Sigma|)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> commonChars(vector<string>& words) {
        // 初始化每个字母的最小公共频次为极大值
        vector<int> cnt(26, 20000);
        for (const auto& w : words) {
            vector<int> t(26, 0);
            for (char c : w) {
                ++t[c - 'a'];
            }
            for (int i = 0; i < 26; ++i) {
                // 用当前单词频次与历史最小频次逐字母取最小值
                cnt[i] = min(cnt[i], t[i]);
            }
        }
        vector<string> ans;
        for (int i = 0; i < 26; ++i) {
            for (int j = 0; j < cnt[i]; ++j) {
                // 按最终最小公共频次展开对应字母加入答案
                ans.push_back(string(1, 'a' + i));
            }
        }
        return ans;
    }
};
