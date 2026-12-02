// clang-format off
// ============================================================================
// 472. 连接词 - 方法一：长度排序 + 前缀树 + DFS
//
// 【算法思路】
// 连接词由词典中至少两个更短的单词拼接而成。先将 words 按字符串长度升序排序，保证判断每个单词 w 时，所有比它短的候选成分单词均已处理完毕。
// 使用前缀树（Trie）存储不能被拆分的「原子基础词」。
// 对当前单词 w 执行 DFS 拆分检测：沿前缀树逐字符向下匹配，每当到达一个单词结尾（isEnd == true），便递归判断剩余后缀是否也能被拆分；若整个字符串都能成功切分（到达空串），说明 w 是连接词，直接加入答案（无需插入前缀树，因为后续更长词可直接拆到更短的原子词）；否则将 w 插入前缀树作为基础词。
//
// 【图示推演】
// 以 words = [「cat」, 「dog」, 「catdog」] 为例：
// 按长度排序: 「cat」(3), 「dog」(3), 「catdog」(6)
// 1) 「cat」: 树空 -> dfs 失败 -> 插入 Trie(「cat」)
// 2) 「dog」: 树中无「d」 -> dfs 失败 -> 插入 Trie(「dog」)
// 3) 「catdog」: 在 Trie 匹配 「cat」(isEnd=true) -> 递归 dfs(「dog」) 在 Trie 匹配 「dog」(isEnd=true) -> 递归 dfs(「」)=true -> 加入答案！
//
// 【复杂度分析】
// 时间复杂度：O(n log n + sum(L_i^2))，排序耗时 O(n log n)，最坏情况下每个单词在 Trie 上递归尝试拆分位置（若无记忆化极端构造可能指数级，实际较短词长 <= 30）。
// 空间复杂度：O(sum(L_i) * |Sigma|)，用于存储前缀树节点。
// ============================================================================
// clang-format on

class Trie {
    Trie[] children = new Trie[26];
    boolean isEnd;

    void insert(String w) {
        Trie node = this;
        for (char c : w.toCharArray()) {
            c -= 'a';
            if (node.children[c] == null) {
                node.children[c] = new Trie();
            }
            node = node.children[c];
        }
        node.isEnd = true;
    }
}

class Solution {
    private Trie trie = new Trie();

    public List<String> findAllConcatenatedWordsInADict(String[] words) {
        // 依据长度升序排序，短单词优先处理并构建前缀树
        Arrays.sort(words, (a, b) -> a.length() - b.length());
        List<String> ans = new ArrayList<>();
        for (String w : words) {
            // 若能由树中更短词拼接而成则加入答案，否则插入前缀树供后续长词复用
            if (dfs(w)) {
                ans.add(w);
            } else {
                trie.insert(w);
            }
        }
        return ans;
    }

    private boolean dfs(String w) {
        if ("".equals(w)) {
            return true;
        }
        Trie node = trie;
        for (int i = 0; i < w.length(); ++i) {
            int idx = w.charAt(i) - 'a';
            if (node.children[idx] == null) {
                return false;
            }
            node = node.children[idx];
            // 到达一个完整单词结尾时，递归检查剩余子串是否同样可拆分
            if (node.isEnd && dfs(w.substring(i + 1))) {
                return true;
            }
        }
        return false;
    }
}