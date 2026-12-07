// clang-format off
// ============================================================================
// 820. 单词的压缩编码 - 方法二：前缀树（按长度降序边插边算）
// 【题目描述】
// 单词数组 words 的 有效编码 由任意助记字符串 s 和下标数组 indices 组成，且满足：
//
// - words.length == indices.length
//
// - 助记字符串 s 以 '#' 字符结尾
//
// - 对于每个下标 indices[i] ，s 的一个从 indices[i] 开始、到下一个 '#' 字符结束（但不包括 '#'）的 子字符串 恰好与 words[i] 相等
//
// 给你一个单词数组 words ，返回成功对 words 进行编码的最小助记字符串 s 的长度 。
//
// 示例 1：
//
// 输入：words = ["time", "me", "bell"]
// 输出：10
// 解释：一组有效编码为 s = "time#bell#" 和 indices = [0, 2, 5] 。
// words[0] = "time" ，s 开始于 indices[0] = 0 到下一个 '#' 结束的子字符串，如加粗部分所示 "time#bell#"
// words[1] = "me" ，s 开始于 indices[1] = 2 到下一个 '#' 结束的子字符串，如加粗部分所示 "time#bell#"
// words[2] = "bell" ，s 开始于 indices[2] = 5 到下一个 '#' 结束的子字符串，如加粗部分所示 "time#bell#"
//
// 示例 2：
//
// 输入：words = ["t"]
// 输出：2
// 解释：一组有效编码为 s = "t#" 和 indices = [0] 。
//
// 提示：
//
// - 1
//
// - 1
//
// - words[i] 仅由小写字母组成
//
// 【算法思路】
// 先将所有单词按长度从大到小排序，确保更长的单词一定先于它的任何真后缀被插入倒序字典树中。
// 每次将单词倒序插入字典树时，判断是否新建了节点：若整条路径的所有节点均已存在，说明当前单词是某个已插入更长单词的后缀，贡献为 0；否则说明它未被覆盖，需新增长度 len(w) + 1。
// 该方法在插入阶段直接累加答案，无需二次 DFS 遍历。
// 【图示推演】
// 示例：words = [「me」, 「time」, 「bell」] -> 按长度降序: [「time」, 「bell」, 「me」]
//   1. 倒序插「emit」: 新建节点 -> 贡献 4 + 1 = 5
//   2. 倒序插「lleb」: 新建节点 -> 贡献 4 + 1 = 5
//   3. 倒序插「em」  : 路径已全存在(pref=true) -> 贡献 0
//   累计总长度 = 5 + 5 + 0 = 10
// 【复杂度分析】
// 时间复杂度：O(n log n + sum(len(w)))，排序耗时 O(n log n)，建树耗时 O(sum(len(w)))。
// 空间复杂度：O(sum(len(w)) * 26)，用于存储字典树节点。
// ============================================================================
// clang-format on

class Trie {
public:
    vector<Trie*> children;
    Trie()
        : children(26) {}

    int insert(string w) {
        Trie* node = this;
        bool pref = true;
        for (char c : w) {
            c -= 'a';
            // 若开辟了新分支，说明当前词不是先前任何词的后缀
            if (!node->children[c]) {
                pref = false;
                node->children[c] = new Trie();
            }
            node = node->children[c];
        }
        // 已完全匹配已有路径则贡献 0，否则贡献单词长度加 1
        return pref ? 0 : w.size() + 1;
    }
};

class Solution {
public:
    int minimumLengthEncoding(vector<string>& words) {
        // 按长度降序排列，保证长词先占路径，短后缀后续可直接识别
        sort(words.begin(), words.end(), [](string& a, string& b) { return a.size() > b.size(); });
        Trie* trie = new Trie();
        int ans = 0;
        for (auto& w : words) {
            reverse(w.begin(), w.end());
            ans += trie->insert(w);
        }
        return ans;
    }
};