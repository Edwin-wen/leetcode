// clang-format off
// ============================================================================
// 616. 给字符串添加加粗标签 - 方法一：前缀树 + 区间合并
//
// 【题目描述】
// 给定字符串 s 和字符串数组 words。
//
// 对于 s 内部的子字符串，若其存在于 words 数组中， 则通过添加闭合的粗体标签 <b> 和 </b> 进行加粗标记。
//
// - 如果两个这样的子字符串重叠，你应该仅使用一对闭合的粗体标签将它们包围起来。
//
// - 如果被粗体标签包围的两个子字符串是连续的，你应该将它们合并。
//
// 返回添加加粗标签后的字符串 s 。
//
// 示例 1：
//
// 输入： s = "abcxyz123", words = ["abc","123"]
// 输出："<b>abc</b>xyz<b>123</b>"
// 解释：两个单词字符串是 s 的子字符串，如下所示: "abcxyz123"。
// 我们在每个子字符串之前添加<b>，在每个子字符串之后添加</b>。
//
// 示例 2：
//
// 输入：s = "aaabbb", words = ["aa","b"]
// 输出："<b>aaabbb</b>"
// 解释：
// "aa"作为子字符串出现了两次: "aaabbb" 和 "aaabbb"。
// "b"作为子字符串出现了三次: "aaabbb"、"aaabbb" 和 "aaabbb"。
// 我们在每个子字符串之前添加<b>，在每个子字符串之后添加</b>: "<b>a<b>a</b>a</b><b>b</b><b>b</b><b>b</b>"。
// 由于前两个<b>重叠，把它们合并得到: "<b>aaa</b><b>b</b><b>b</b><b>b</b>"。
// 由于现在这四个<b>是连续的，把它们合并得到: "<b>aaabbb</b>"。
//
// 提示：
//
// - 1 <= s.length <= 1000
//
// - 0 <= words.length <= 100
//
// - 1 <= words[i].length <= 1000
//
// - s 和 words[i] 由英文字母和数字组成
//
// - words 中的所有值 互不相同
//
// 注：此题与「758 - 字符串中的加粗单词」相同 - https://leetcode.cn/problems/bold-words-in-string
//
// 【算法思路】
// 将 words 中所有单词插入字典树（Trie），然后枚举 s 的每个起始下标 i，沿 Trie 向右匹配找出所有存在的单词结束位置 j，得到所有匹配闭区间 [i, j]。
// 按起始位置自然有序后合并重叠或紧邻（ed + 1 >= a）的区间，最后顺序扫描合并后的区间列表，将加粗部分用 <b>...</b> 包裹并与原未加粗片段拼接。
//
// 【图示推演】
// s = 「aaabbb」, words = [「aa」, 「b」]
//   Trie 匹配区间: [0,1], [1,2], [3,3], [4,4], [5,5]
//   区间合并（ed + 1 >= a 则合并）:
//     [0,1] + [1,2] -> [0,2]
//     [0,2] + [3,3] -> [0,3] -> ... -> [0,5]
//   拼接输出: 「<b>aaabbb</b>」
//
// 【复杂度分析】
// 时间复杂度 O(W + n * L_max + n)，空间复杂度 O(W * Sigma + n)，其中 W 为 words 总字符数，n 为 s 长度，L_max 为最长单词长度，Sigma=128。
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

    // 将单词逐字符插入前缀树并标记结尾节点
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
    string addBoldTag(string s, vector<string>& words) {
        Trie* trie = new Trie();
        for (string w : words) trie->insert(w);
        int n = s.size();
        vector<pair<int, int>> pairs;
        // 枚举起始下标 i，沿前缀树匹配出所有子串区间 [i, j]
        for (int i = 0; i < n; ++i) {
            Trie* node = trie;
            for (int j = i; j < n; ++j) {
                int idx = s[j];
                if (!node->children[idx]) break;
                node = node->children[idx];
                if (node->isEnd) pairs.push_back({i, j});
            }
        }
        if (pairs.empty()) return s;
        vector<pair<int, int>> t;
        int st = pairs[0].first, ed = pairs[0].second;
        for (int i = 1; i < pairs.size(); ++i) {
            int a = pairs[i].first, b = pairs[i].second;
            // 合并相邻（ed + 1 == a）或重叠的加粗区间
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
            // 输出当前加粗区间之前的普通文本，并用 <b>...</b> 包裹加粗段
            if (i < st) ans += s.substr(i, st - i);
            ans += "<b>";
            ans += s.substr(st, ed - st + 1);
            ans += "</b>";
            i = ed + 1;
            ++j;
        }
        return ans;
    }
};