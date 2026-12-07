// clang-format off
// ============================================================================
// 3093. 最长公共后缀查询 - 方法一：字典树
//
// 【算法思路】
// 1. 公共后缀等价于字符串反转后的公共前缀，因此将 wordsContainer 中每个字符串倒序插入字典树。
// 2. 字典树每个节点维护经过该节点的最短字符串长度 length 和对应下标 idx；按顺序插入时，仅当新字符串严格更短（len < node.length）才更新，天然满足「同最短长度取更早下标」。
// 3. 查询 wordsQuery[i] 时同样倒序沿字典树向下匹配，尽可能走深；遇到空子节点时停止，当前节点的 idx 即为最长公共后缀对应的最优下标。
//
// 【图示推演】
// 以 wordsContainer = [「abcd」, 「bcd」, 「xbcd」], wordsQuery = [「cd」, 「xyz」] 为例：
// 倒序插入：root 记最短 len=3, idx=1 (「bcd」)；路径 'd'->'c'->'b' 沿途节点均记 len=3, idx=1。
// 查询 「cd」：倒序走 'd'->'c'，停在节点 'c'，返回 idx = 1。
// 查询 「xyz」：倒序首字符 'z' 无子节点，停在 root，返回 root.idx = 1。
//
// 【复杂度分析】
// 时间复杂度：O(L1 * |Σ| + L2)，其中 L1、L2 分别为 wordsContainer 与 wordsQuery 的总字符数，|Σ| = 26。
// 空间复杂度：O(L1 * |Σ|)，为字典树节点占用的空间。
// ============================================================================
// clang-format on

class Trie {
    private final int inf = 1 << 30;
    private Trie[] children = new Trie[26];
    private int length = inf;
    private int idx = inf;

    public void insert(String w, int i) {
        Trie node = this;
        // 根节点记录全局最短且最早出现的字符串下标
        if (node.length > w.length()) {
            node.length = w.length();
            node.idx = i;
        }
        // 倒序插入字符串，沿途更新该后缀下的最短字符串下标
        for (int k = w.length() - 1; k >= 0; --k) {
            int idx = w.charAt(k) - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new Trie();
            }
            node = node.children[idx];
            if (node.length > w.length()) {
                node.length = w.length();
                node.idx = i;
            }
        }
    }

    public int query(String w) {
        Trie node = this;
        // 倒序在字典树中尽可能匹配，停止位置的 idx 即为结果
        for (int k = w.length() - 1; k >= 0; --k) {
            int idx = w.charAt(k) - 'a';
            if (node.children[idx] == null) {
                break;
            }
            node = node.children[idx];
        }
        return node.idx;
    }
}

class Solution {
    public int[] stringIndices(String[] wordsContainer, String[] wordsQuery) {
        Trie trie = new Trie();
        for (int i = 0; i < wordsContainer.length; ++i) {
            trie.insert(wordsContainer[i], i);
        }
        int n = wordsQuery.length;
        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            ans[i] = trie.query(wordsQuery[i]);
        }
        return ans;
    }
}