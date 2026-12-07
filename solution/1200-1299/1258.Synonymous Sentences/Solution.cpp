// clang-format off
// ============================================================================
// 1258. 近义词句子 - 方法一：并查集 + DFS
//
// 【题目描述】
// 给你一个近义词表 synonyms 和一个句子 text ， synonyms 表中是一些近义词对 ，你可以将句子 text 中每个单词用它的近义词来替换。
//
// 请你找出所有用近义词替换后的句子，按 字典序排序 后返回。
//
// 示例 1：
//
// 输入：
// synonyms = [["happy","joy"],["sad","sorrow"],["joy","cheerful"]],
// text = "I am happy today but was sad yesterday"
// 输出：
// ["I am cheerful today but was sad yesterday",
// "I am cheerful today but was sorrow yesterday",
// "I am happy today but was sad yesterday",
// "I am happy today but was sorrow yesterday",
// "I am joy today but was sad yesterday",
// "I am joy today but was sorrow yesterday"]
//
// 提示：
//
// - 0 <= synonyms.length <= 10
//
// - synonyms[i].length == 2
//
// - synonyms[0] != synonyms[1]
//
// - 所有单词仅包含英文字母，且长度最多为 10 。
//
// - text 最多包含 10 个单词，且单词间用单个空格分隔开。
//
// 【算法思路】
// 近义关系具有传递性，因此所有近义词构成若干个等价类（连通分量）。先收集 synonyms 中出现的所有不重复单词并编号，用并查集将每一对近义词合并。
// 按并查集根节点将同义词分组到 g[root] 中，并将每个连通分量内的单词按字典序升序排序，这样后续 DFS 生成的句子天然有序。
// 将 text 按空格拆分为单词数组 sentence，使用 DFS 逐词位回溯：若当前词不在近义词表中则原样保留，否则依次枚举其所在同义词组的所有单词递归下一位置。
//
// 【图示推演】
// synonyms = [[happy,joy],[sad,sorrow],[joy,cheerful]]
// 并查集分组并排序: {cheerful, happy, joy}, {sad, sorrow}
// text = 「I am happy ... sad」 -> DFS 逐位展开 3 x 2 = 6 个按字典序排列的句子
//
// 【复杂度分析】
// 时间复杂度：O(M log M + K * L)，其中 M 为近义词总数，K 为生成句子总数，L 为句子长度。
// 空间复杂度：O(M + L)，用于并查集、分组表与回溯路径（不含返回值）。
// ============================================================================
// clang-format on

class UnionFind {
public:
    UnionFind(int n) {
        p = vector<int>(n);
        size = vector<int>(n, 1);
        iota(p.begin(), p.end(), 0);
    }

    void unite(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa != pb) {
            if (size[pa] > size[pb]) {
                p[pb] = pa;
                size[pa] += size[pb];
            } else {
                p[pa] = pb;
                size[pb] += size[pa];
            }
        }
    }

    int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }

private:
    vector<int> p, size;
};

class Solution {
public:
    vector<string> generateSentences(vector<vector<string>>& synonyms, string text) {
        unordered_set<string> ss;
        for (auto& pairs : synonyms) {
            ss.insert(pairs[0]);
            ss.insert(pairs[1]);
        }
        vector<string> words{ss.begin(), ss.end()};
        unordered_map<string, int> d;
        int n = words.size();
        for (int i = 0; i < n; ++i) {
            d[words[i]] = i;
        }
        UnionFind uf(n);
        for (auto& pairs : synonyms) {
            // 用并查集合并每一对近义词，形成同义连通分量
            uf.unite(d[pairs[0]], d[pairs[1]]);
        }
        vector<vector<int>> g(n);
        for (int i = 0; i < n; ++i) {
            g[uf.find(i)].push_back(i);
        }
        for (int i = 0; i < n; ++i) {
            // 将每个同义词连通分量按字典序升序排列，保证 DFS 结果有序
            sort(g[i].begin(), g[i].end(), [&](int a, int b) {
                return words[a] < words[b];
            });
        }
        vector<string> sentence;
        string s;
        istringstream iss(text);
        while (iss >> s) {
            sentence.emplace_back(s);
        }
        vector<string> ans;
        vector<string> t;
        function<void(int)> dfs = [&](int i) {
            if (i >= sentence.size()) {
                string s;
                for (int j = 0; j < t.size(); ++j) {
                    if (j) {
                        s += " ";
                    }
                    s += t[j];
                }
                ans.emplace_back(s);
                return;
            }
            if (!d.count(sentence[i])) {
                t.emplace_back(sentence[i]);
                dfs(i + 1);
                t.pop_back();
            } else {
                // 当前词存在近义词时，依次枚举其同义词组中的所有候选词并回溯
                for (int j : g[uf.find(d[sentence[i]])]) {
                    t.emplace_back(words[j]);
                    dfs(i + 1);
                    t.pop_back();
                }
            }
        };
        dfs(0);
        return ans;
    }
};