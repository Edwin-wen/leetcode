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
    Trie[] children = new Trie[26];
    boolean isEnd = false;

    public void insert(String w) {
        Trie node = this;
        // 倒序遍历单词字符插入 Trie，实现后缀转前缀匹配
        for (int i = w.length() - 1; i >= 0; --i) {
            int idx = w.charAt(i) - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new Trie();
            }
            node = node.children[idx];
        }
        node.isEnd = true;
    }

    public boolean query(StringBuilder s) {
        Trie node = this;
        // 从字符流末尾倒序在 Trie 中查找
        for (int i = s.length() - 1; i >= 0; --i) {
            int idx = s.charAt(i) - 'a';
            if (node.children[idx] == null) {
                return false;
            }
            node = node.children[idx];
            // 命中某个反转单词的结尾标记，说明存在匹配后缀
            if (node.isEnd) {
                return true;
            }
        }
        return false;
    }
}

class StreamChecker {
    private StringBuilder sb = new StringBuilder();
    private Trie trie = new Trie();

    public StreamChecker(String[] words) {
        for (String w : words) {
            trie.insert(w);
        }
    }

    public boolean query(char letter) {
        sb.append(letter);
        return trie.query(sb);
    }
}

/**
 * Your StreamChecker object will be instantiated and called as such:
 * StreamChecker obj = new StreamChecker(words);
 * boolean param_1 = obj.query(letter);
 */