// clang-format off
// ============================================================================
// 1181. 前后拼接 - 方法一：哈希表 + 排序
// 【题目描述】
// 给你一个「短语」列表 phrases，请你帮忙按规则生成拼接后的「新短语」列表。
//
// 「短语」（phrase）是仅由小写英文字母和空格组成的字符串。「短语」的开头和结尾都不会出现空格，「短语」中的空格不会连续出现。
//
// 「前后拼接」（Before and After puzzles）是合并两个「短语」形成「新短语」的方法。我们规定拼接时，第一个短语的最后一个单词 和 第二个短语的第一个单词 必须相同。
//
// 返回每两个「短语」 phrases[i] 和 phrases[j]（i != j）进行「前后拼接」得到的「新短语」。
//
// 注意，两个「短语」拼接时的顺序也很重要，我们需要同时考虑这两个「短语」。另外，同一个「短语」可以多次参与拼接，但「新短语」不能再参与拼接。
//
// 请你按字典序排列并返回「新短语」列表，列表中的字符串应该是 不重复的 。
//
// 示例 1：
//
// 输入：phrases = ["writing code","code rocks"]
//
// 输出：["writing code rocks"]
//
// 示例 2：
//
// 输入：phrases = ["mission statement", "a quick bite to eat", "a chip off the old block", "chocolate bar", "mission impossible", "a man on a mission", "block party", "eat my words", "bar of soap"]
//
// 输出：["a chip off the old block party", "a man on a mission impossible", "a man on a mission statement", "a quick bite to eat my words", "chocolate bar of soap"]
//
// 示例 3：
//
// 输入：phrases = ["a","b","a"]
//
// 输出：["a"]
//
// 示例 4：
//
// 输入：phrases = ["ab ba","ba ab","ab ba"]
//
// 输出：["ab ba ab","ba ab ba"]
//
// 提示：
//
// - 1 <= phrases.length <= 100
//
// - 1 <= phrases[i].length <= 100
//
// 【算法思路】
// 预处理每个短语的首单词与尾单词存入数组 ps。枚举所有有序对 (i, j)（i != j），若第 i 个短语的尾单词等于第 j 个短语的首单词，则将两者去重衔接词后拼接。
// 用哈希集合对所有拼接得到的新短语去重，最后转换为列表并按字典序升序排序返回。
// 【图示推演】
// 以 phrases = [「writing code」, 「code rocks」] 为例：
//   ps = [(「writing」, 「code」), (「code」, 「rocks」)]
//   i=0, j=1: ps[0][1] == ps[1][0] == 「code」
//   拼接: 「writing code」 + 「 rocks」 = 「writing code rocks」。
// 【复杂度分析】
// 时间复杂度：O(n^2 * m * log(n))，枚举有序对拼接并排序；空间复杂度：O(n^2 * m)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> beforeAndAfterPuzzles(vector<string>& phrases) {
        int n = phrases.size();
        pair<string, string> ps[n];
        for (int i = 0; i < n; ++i) {
            int j = phrases[i].find(' ');
            if (j == string::npos) {
                ps[i] = {phrases[i], phrases[i]};
            } else {
                int k = phrases[i].rfind(' ');
                // 提取每个短语的首单词与尾单词
                ps[i] = {phrases[i].substr(0, j), phrases[i].substr(k + 1)};
            }
        }
        unordered_set<string> s;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                // 若前短语尾词等于后短语首词，则去掉重复词后拼接并去重
                if (i != j && ps[i].second == ps[j].first) {
                    s.insert(phrases[i] + phrases[j].substr(ps[i].second.size()));
                }
            }
        }
        vector<string> ans(s.begin(), s.end());
        // 按字典序排序结果
        sort(ans.begin(), ans.end());
        return ans;
    }
};