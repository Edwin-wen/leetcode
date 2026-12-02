// clang-format off
// ============================================================================
// 737. 句子相似性 II - 方法一：并查集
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