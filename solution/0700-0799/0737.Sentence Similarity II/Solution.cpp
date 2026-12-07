// clang-format off
// ============================================================================
// 737. 句子相似性 II - 方法一：并查集
//
// 【题目描述】
// 我们可以将一个句子表示为一个单词数组，例如，句子 I am happy with leetcode"可以表示为 arr = ["I","am",happy","with","leetcode"]
//
// 给定两个句子 sentence1 和 sentence2 分别表示为一个字符串数组，并给定一个字符串对 similarPairs ，其中 similarPairs[i] = [x_i, y_i] 表示两个单词 x_i 和 y_i 是相似的。
//
// 如果 sentence1 和 sentence2 相似则返回 true ，如果不相似则返回 false 。
//
// 两个句子是相似的，如果:
//
// - 它们具有 相同的长度 (即相同的词数)
//
// - sentence1[i] 和 sentence2[i] 是相似的
//
// 请注意，一个词总是与它自己相似，也请注意，相似关系是可传递的。例如，如果单词 a 和 b 是相似的，单词 b 和 c 也是相似的，那么 a 和 c 也是 相似 的。
//
// 示例 1:
//
// 输入: sentence1 = ["great","acting","skills"], sentence2 = ["fine","drama","talent"], similarPairs = [["great","good"],["fine","good"],["drama","acting"],["skills","talent"]]
// 输出: true
// 解释: 这两个句子长度相同，每个单词都相似。
//
// 示例 2:
//
// 输入: sentence1 = ["I","love","leetcode"], sentence2 = ["I","love","onepiece"], similarPairs = [["manga","onepiece"],["platform","anime"],["leetcode","platform"],["anime","manga"]]
// 输出: true
// 解释: "leetcode" --> "platform" --> "anime" --> "manga" --> "onepiece".
// 因为“leetcode”和“onepiece”相似，而且前两个单词是相同的，所以这两句话是相似的。
//
// 示例 3:
//
// 输入: sentence1 = ["I","love","leetcode"], sentence2 = ["I","love","onepiece"], similarPairs = [["manga","hunterXhunter"],["platform","anime"],["leetcode","platform"],["anime","manga"]]
// 输出: false
// 解释: “leetcode”和“onepiece”不相似。
//
// 提示:
//
// - 1 <= sentence1.length, sentence2.length <= 1000
//
// - 1 <= sentence1[i].length, sentence2[i].length <= 20
//
// - sentence1[i] 和 sentence2[i] 只包含大小写英文字母
//
// - 0 <= similarPairs.length <= 2000
//
// - similarPairs[i].length == 2
//
// - 1 <= x_i.length, y_i.length <= 20
//
// - x_i 和 y_i 只含英文字母
//
// 【算法思路】
// 由于这里的词间相似关系具有传递性，所有直接或间接相似的单词会构成图上的若干连通分量。
// 先检查两句单词数是否相等，不等直接返回 false。
// 遍历 similarPairs，为出现过的每个单词分配连续编号并写入哈希表 words，同时在并查集中合并每对相似单词。
// 再逐位比对 sentence1[i] 与 sentence2[i]：若完全相同则跳过；否则两词都必须在 words 中出现过且在并查集中属于同一连通分量（find 根相同）。
//
// 【图示推演】
// similarPairs = [[「great」,「good」], [「fine」,「good」], [「drama」,「acting」], [「skills」,「talent」]]
// 并查集连通分量:
//   {「great」, 「good」, 「fine」}  (根相同)
//   {「drama」, 「acting」}         (根相同)
//   {「skills」, 「talent」}        (根相同)
// 逐词比对 sentence1=「great acting skills」 与 sentence2=「fine drama talent」 -> 均同源 -> true
//
// 【复杂度分析】
// 时间复杂度 O(n * alpha(n) + m)，空间复杂度 O(n)，其中 n 为相似单词对数量，m 为句子单词数。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> p;
    bool areSentencesSimilarTwo(vector<string>& sentence1, vector<string>& sentence2, vector<vector<string>>& similarPairs) {
        // 句子长度不等时直接判定不相似
        if (sentence1.size() != sentence2.size())
            return false;
        int n = similarPairs.size();
        p.resize(n << 1);
        for (int i = 0; i < p.size(); ++i)
            p[i] = i;
        unordered_map<string, int> words;
        int idx = 0;
        for (auto e : similarPairs) {
            string a = e[0], b = e[1];
            if (!words.count(a))
                words[a] = idx++;
            if (!words.count(b))
                words[b] = idx++;
            // 为新出现的单词分配编号并在并查集中合并两词所在连通分量
            p[find(words[a])] = find(words[b]);
        }
        for (int i = 0; i < sentence1.size(); ++i) {
            if (sentence1[i] == sentence2[i])
                continue;
            // 两词不相等时，必须均已登记且拥有相同的并查集根节点
            if (!words.count(sentence1[i]) || !words.count(sentence2[i]) || find(words[sentence1[i]]) != find(words[sentence2[i]]))
                return false;
        }
        return true;
    }

    int find(int x) {
        if (p[x] != x)
            p[x] = find(p[x]);
        return p[x];
    }
};