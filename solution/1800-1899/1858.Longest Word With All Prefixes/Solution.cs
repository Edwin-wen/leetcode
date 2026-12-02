// ============================================================================
// 1858. 包含所有前缀的最长单词 - 方法一：前缀树（Trie）
//
// 【算法思路】
// 1. 构建一棵前缀树 Trie，每个节点包含长度为 26 的子节点数组 children 和单词结尾标记 isEnd。
// 2. 第一遍遍历 words，将所有单词插入前缀树，并在每个单词的末尾节点将 isEnd 置为 true。
// 3. 第二遍遍历 words，若当前单词 w 比当前最优解 ans 更长（或等长且字典序更小），则在前缀树中沿 w 的路径检查每个节点是否均满足 isEnd == true（即所有前缀均在词表中）；若全部满足则更新 ans。
//
// 【图示推演】
// 以 words = [「a」, 「app」, 「ap」, 「appl」, 「apple」, 「apply」] 为例：
//   插入前缀树后路径 a(E) -> p(E) -> p(E) -> l(E) -> e(E) / y(E)（E 表示 isEnd=true）
//   检查 「apple」：a, ap, app, appl, apple 均 isEnd=true -> ans = 「apple」
//   检查 「apply」：等长但 「apply」 > 「apple」，不更新 -> 返回 「apple」
//
// 【复杂度分析】
// - 时间复杂度：O(sum(|w|))，插入与查询每个单词均线性遍历其字符。
// - 空间复杂度：O(sum(|w|) * 26)，前缀树节点数组空间。
// ============================================================================

public class Trie {
    private Trie[] children = new Trie[26];
    private bool isEnd;

    public Trie() { }

    public void Insert(string w) {
        Trie node = this;
        foreach (char c in w.ToCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new Trie();
            }
            node = node.children[idx];
        }
        // 标记单词结尾
        node.isEnd = true;
    }

    public bool Search(string w) {
        Trie node = this;
        foreach (char c in w.ToCharArray()) {
            int idx = c - 'a';
            node = node.children[idx];
            // 任意前缀不是单词结尾则直接返回 false
            if (!node.isEnd) {
                return false;
            }
        }
        return true;
    }
}

public class Solution {
    public string LongestWord(string[] words) {
        Trie trie = new Trie();
        foreach (string w in words) {
            trie.Insert(w);
        }

        string ans = "";
        foreach (string w in words) {
            // 仅当更优且所有前缀均在前缀树中时更新答案
            if ((w.Length > ans.Length || (w.Length == ans.Length && string.Compare(w, ans) < 0)) && trie.Search(w)) {
                ans = w;
            }
        }
        return ans;
    }
}
