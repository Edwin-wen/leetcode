// clang-format off
// ============================================================================
// 1065. 字符串的索引对 - 方法二：前缀树（Trie）匹配
//
// 【题目描述】
// 给出 字符串 text 和 字符串列表 words, 返回所有的索引对 [i, j] 使得子字符串 text[i]...text[j]（包括 i 和 j）属于字符串列表 words。
//
// 按顺序返回索引对 [i, j]（即，按它们的第一个坐标进行排序，如果相同，则按它们的第二个坐标对它们进行排序）。
//
// 示例 1:
//
// 输入: text = "thestoryofleetcodeandme", words = ["story","fleet","leetcode"]
// 输出: [[3,7],[9,13],[10,17]]
//
// 示例 2:
//
// 输入: text = "ababa", words = ["aba","ab"]
// 输出: [[0,1],[0,2],[2,3],[2,4]]
// 解释:
// 注意，返回的配对可以有交叉，比如，"aba" 既在 [0,2] 中也在 [2,4] 中
//
// 提示:
//
// - 1 <= text.length <= 100
//
// - 1 <= words.length <= 20
//
// - 1 <= words[i].length <= 50
//
// - text 和 words[i] 都只包含小写字母。
//
// - 保证 words 中的字符串无重复。
//
// 【算法思路】
// 将所有目标单词插入同一棵前缀树 Trie，并在单词结尾节点标记 isEnd = true。
// 外层按序枚举子串左端点 i，内层从 Trie 根节点出发随 j 向右逐字符转移：一旦当前字符在树中没有对应子节点，即可提前 break 终止该左端点的后续匹配；若途经 isEnd 为真的节点，则将 [i, j] 加入答案。
//
// 【图示推演】
// words = [「aba」, 「ab」] -> Trie 路径: root -a-> n1 -b-> n2(end) -a-> n3(end)
// text = 「ababa」:
//   i=0: j=0('a')->n1, j=1('b')->n2(end)->记[0,1], j=2('a')->n3(end)->记[0,2], j=3('b')失配break
//   i=1: j=1('b') 根节点无 'b' 立即 break
//   i=2: 类似 i=0，依次命中 [2,3] 与 [2,4]
//
// 【复杂度分析】
// 时间复杂度：O(W * L + n * min(n, maxL))，建树后每个起点至多走最大单词长度步；空间复杂度：O(W * L * 26)。
// ============================================================================
// clang-format on

class Trie {
public:
    vector<Trie*> children;
    bool isEnd = false;

    Trie() {
        children.resize(26);
    }

    void insert(string word) {
        Trie* node = this;
        for (char c : word) {
            c -= 'a';
            // 插入单词时若对应字母分支不存在则新建 Trie 节点
            if (!node->children[c]) node->children[c] = new Trie();
            node = node->children[c];
        }
        node->isEnd = true;
    }
};

class Solution {
public:
    vector<vector<int>> indexPairs(string text, vector<string>& words) {
        Trie* trie = new Trie();
        // 将词典中所有单词依次插入前缀树
        for (auto w : words) trie->insert(w);
        int n = text.size();
        vector<vector<int>> ans;
        for (int i = 0; i < n; ++i) {
            Trie* node = trie;
            for (int j = i; j < n; ++j) {
                int idx = text[j] - 'a';
                // 一旦在前缀树上失配，以 i 为起点的更长子串均不可能匹配，直接剪枝
                if (!node->children[idx]) break;
                node = node->children[idx];
                // 走到单词结尾标记节点时，记录完整匹配区间 [i, j]
                if (node->isEnd) ans.push_back({i, j});
            }
        }
        return ans;
    }
};