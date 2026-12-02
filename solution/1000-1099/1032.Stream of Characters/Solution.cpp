// clang-format off
// ============================================================================
// 1032. 字符流 - 方法一：前缀树
//
// 【算法思路】
// 每次查询需要判断当前字符流的某个后缀是否属于 words，若将 words 中每个单词反转后插入前缀树（Trie），则「后缀匹配」等价于「从字符流末尾向前做前缀匹配」。
// 查询时将新字符追加到历史流末尾，从后往前在 Trie 中逐字符向下走，一旦经过 isEnd 为 true 的节点即匹配成功；若子节点不存在则提前返回 false。
//
// 【图示推演】
// 示例：words = [「cd」, 「f」, 「kl」]
// 反转建 Trie：root -> d -> c(end) | root -> f(end) | root -> l -> k(end)
// 流 「abcd」 查询：倒序走 d -> c(end) => 返回 true
// 流 「abcde」 查询：倒序走 e（无子节点）=> 返回 false
//
// 【复杂度分析】
// - 时间复杂度：初始化 O(L)，单次 query 为 O(M)，其中 L 为所有单词总长，M 为最长单词长度（不超过 200）。
// - 空间复杂度：O(L + Q)，Trie 占用 O(L)，保存字符流占用 O(Q)（Q 为查询次数）。
// ============================================================================
// clang-format on

class Trie {
private:
    Trie* children[26]{};
    bool isEnd = false;

public:
    void insert(string& w) {
        Trie* node = this;
        // 将单词反转后插入 Trie，便于从字符流末尾倒序匹配后缀
        reverse(w.begin(), w.end());
        for (char& c : w) {
            int idx = c - 'a';
            if (!node->children[idx]) {
                node->children[idx] = new Trie();
            }
            node = node->children[idx];
        }
        node->isEnd = true;
    }

    bool search(string& w) {
        Trie* node = this;
        // 从字符流末尾倒序匹配，单词最长 200 故最多回溯 201 步
        for (int i = w.size() - 1, j = 0; ~i && j < 201; --i, ++j) {
            int idx = w[i] - 'a';
            if (!node->children[idx]) {
                return false;
            }
            node = node->children[idx];
            // 命中某个反转单词的结尾标记，说明存在匹配后缀
            if (node->isEnd) {
                return true;
            }
        }
        return false;
    }
};

class StreamChecker {
public:
    Trie* trie = new Trie();
    string s;

    StreamChecker(vector<string>& words) {
        for (auto& w : words) {
            trie->insert(w);
        }
    }

    bool query(char letter) {
        s += letter;
        return trie->search(s);
    }
};

/**
 * Your StreamChecker object will be instantiated and called as such:
 * StreamChecker* obj = new StreamChecker(words);
 * bool param_1 = obj->query(letter);
 */
