// clang-format off
// ============================================================================
// 1032. 字符流 - 方法一：前缀树
//
// 【题目描述】
// 设计一个算法：接收一个字符流，并检查这些字符的后缀是否是字符串数组 words 中的一个字符串。
//
// 例如，words = ["abc", "xyz"] 且字符流中逐个依次加入 4 个字符 'a'、'x'、'y' 和 'z' ，你所设计的算法应当可以检测到 "axyz" 的后缀 "xyz" 与 words 中的字符串 "xyz" 匹配。
//
// 按下述要求实现 StreamChecker 类：
//
// - StreamChecker(String[] words) ：构造函数，用字符串数组 words 初始化数据结构。
//
// - boolean query(char letter)：从字符流中接收一个新字符，如果字符流中的任一非空后缀能匹配 words 中的某一字符串，返回 true ；否则，返回 false。
//
// 示例：
//
// 输入：
// ["StreamChecker", "query", "query", "query", "query", "query", "query", "query", "query", "query", "query", "query", "query"]
// [[["cd", "f", "kl"]], ["a"], ["b"], ["c"], ["d"], ["e"], ["f"], ["g"], ["h"], ["i"], ["j"], ["k"], ["l"]]
// 输出：
// [null, false, false, false, true, false, true, false, false, false, false, false, true]
//
// 解释：
// StreamChecker streamChecker = new StreamChecker(["cd", "f", "kl"]);
// streamChecker.query("a"); // 返回 False
// streamChecker.query("b"); // 返回 False
// streamChecker.query("c"); // 返回n False
// streamChecker.query("d"); // 返回 True ，因为 'cd' 在 words 中
// streamChecker.query("e"); // 返回 False
// streamChecker.query("f"); // 返回 True ，因为 'f' 在 words 中
// streamChecker.query("g"); // 返回 False
// streamChecker.query("h"); // 返回 False
// streamChecker.query("i"); // 返回 False
// streamChecker.query("j"); // 返回 False
// streamChecker.query("k"); // 返回 False
// streamChecker.query("l"); // 返回 True ，因为 'kl' 在 words 中
//
// 提示：
//
// - 1 <= words.length <= 2000
//
// - 1 <= words[i].length <= 200
//
// - words[i] 由小写英文字母组成
//
// - letter 是一个小写英文字母
//
// - 最多调用查询 4 * 10^4 次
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