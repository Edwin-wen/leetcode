// clang-format off
// ============================================================================
// 758. 字符串中的加粗单词 - 方法一：前缀树 + 区间合并
// 【算法思路】
// 首先将关键词列表 words 中的所有单词插入前缀树（Trie）。随后枚举字符串 s 的每个起始下标 i，沿前缀树向后匹配，每当到达单词结尾节点 isEnd 时，记录一个待加粗的闭区间 [i, j]。
// 由于生成的区间天然按左端点 i 升序排列，一次线性扫描即可合并所有重叠或相邻（ed + 1 >= a）的区间。最后按合并后的不相交区间列表重建字符串，在每个区间前后包裹 「<b>」 和 「</b>」 标签。
// 【图示推演】
// 以 words = [「ab」, 「bc」], s = 「aabcd」 为例：
//   1. 前缀树匹配得到区间：[1, 2] (「ab」), [2, 3] (「bc」)
//   2. 区间合并：2 + 1 >= 2，合并为 [1, 3]
//   3. 重建字符串：「a」 + 「<b>」 + 「abc」 + 「</b>」 + 「d」 = 「a<b>abc</b>d」。
// 【复杂度分析】
// 时间复杂度：O(L + n * maxLen)，其中 L 为 words 总字符数，n 为 s 长度，maxLen 为最长关键词长度。
// 空间复杂度：O(L + n * maxLen)，用于存储前缀树节点与匹配出的区间列表。
// ============================================================================
// clang-format on

class Trie {
public:
    vector<Trie*> children;
    bool isEnd;

    Trie() {
        children.resize(128);
        isEnd = false;
    }

    void insert(string word) {
        Trie* node = this;
        for (char c : word) {
            if (!node->children[c]) node->children[c] = new Trie();
            node = node->children[c];
        }
        node->isEnd = true;
    }
};

class Solution {
public:
    string boldWords(vector<string>& words, string s) {
        Trie* trie = new Trie();
        // 将所有关键词插入前缀树，便于后续多模式匹配
        for (string w : words) trie->insert(w);
        int n = s.size();
        vector<pair<int, int>> pairs;
        for (int i = 0; i < n; ++i) {
            Trie* node = trie;
            for (int j = i; j < n; ++j) {
                int idx = s[j];
                if (!node->children[idx]) break;
                node = node->children[idx];
                // 命中前缀树词尾，记录匹配区间 [i, j]
                if (node->isEnd) pairs.push_back({i, j});
            }
        }
        if (pairs.empty()) return s;
        vector<pair<int, int>> t;
        int st = pairs[0].first, ed = pairs[0].second;
        for (int i = 1; i < pairs.size(); ++i) {
            int a = pairs[i].first, b = pairs[i].second;
            // 合并所有重叠或首尾相邻（ed + 1 >= a）的加粗区间
            if (ed + 1 < a) {
                t.push_back({st, ed});
                st = a, ed = b;
            } else
                ed = max(ed, b);
        }
        t.push_back({st, ed});
        string ans = "";
        int i = 0, j = 0;
        while (i < n) {
            if (j == t.size()) {
                ans += s.substr(i);
                break;
            }
            st = t[j].first, ed = t[j].second;
            if (i < st) ans += s.substr(i, st - i);
            // 按合并后的区间依次拼接普通子串与加粗标签
            ans += "<b>";
            ans += s.substr(st, ed - st + 1);
            ans += "</b>";
            i = ed + 1;
            ++j;
        }
        return ans;
    }
};