// clang-format off
// ============================================================================
// 2416. 字符串的前缀分数和 - 方法一：字典树（Trie）
// 【算法思路】
// 多个字符串共享相同前缀，适合用字典树统一统计：每个 Trie 节点维护计数 cnt，表示以根到该节点路径为前缀的字符串总数。
// 先将 words 中所有字符串插入字典树，插入路径上每个节点的 cnt 加 1；再对每个字符串沿字典树走一遍，累加路径上所有节点的 cnt 即为该字符串所有非空前缀的分数总和。
// 【图示推演】
// 以 words = [「abc」, 「ab」, 「bc」, 「b」] 为例：
//   插入后 Trie 节点计数：
//     root -> a(2) -> b(2) -> c(1)
//     root -> b(2) -> c(1)
//   查询累加：
//     「abc」: 2 + 2 + 1 = 5;  「ab」: 2 + 2 = 4
//     「bc」 : 2 + 1 = 3;      「b」 : 2
// 【复杂度分析】
// 时间复杂度：O(L)，其中 L 为所有字符串的总长度，插入与查询各遍历每个字符一次。
// 空间复杂度：O(L * |Σ|)，其中 |Σ| = 26，字典树最多创建 O(L) 个节点。
// ============================================================================
// clang-format on

class Trie {
    private Trie[] children = new Trie[26];
    private int cnt;

    public void insert(String w) {
        Trie node = this;
        for (char c : w.toCharArray()) {
            c -= 'a';
            if (node.children[c] == null) {
                node.children[c] = new Trie();
            }
            node = node.children[c];
            // 插入单词时为路径上每个前缀节点计数加 1
            ++node.cnt;
        }
    }

    public int search(String w) {
        Trie node = this;
        int ans = 0;
        for (char c : w.toCharArray()) {
            c -= 'a';
            if (node.children[c] == null) {
                return ans;
            }
            node = node.children[c];
            // 查询单词时累加沿途所有前缀节点的 cnt
            ans += node.cnt;
        }
        return ans;
    }
}

class Solution {
    public int[] sumPrefixScores(String[] words) {
        Trie trie = new Trie();
        for (String w : words) {
            // 先将所有字符串插入 Trie，再统计各自前缀分数和
            trie.insert(w);
        }
        int[] ans = new int[words.length];
        for (int i = 0; i < words.length; ++i) {
            ans[i] = trie.search(words[i]);
        }
        return ans;
    }
}