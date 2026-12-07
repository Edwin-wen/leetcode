// clang-format off
// ============================================================================
// 2185. 统计包含给定前缀的字符串 - 方法二：前缀树
// 【题目描述】
// 给你一个字符串数组 words 和一个字符串 pref 。
//
// 返回 words 中以 pref 作为 前缀 的字符串的数目。
//
// 字符串 s 的 前缀 就是 s 的任一前导连续字符串。
//
// 示例 1：
//
// 输入：words = ["pay","attention","practice","attend"], pref = "at"
// 输出：2
// 解释：以 "at" 作为前缀的字符串有两个，分别是："attention" 和 "attend" 。
//
// 示例 2：
//
// 输入：words = ["leetcode","win","loops","success"], pref = "code"
// 输出：0
// 解释：不存在以 "code" 作为前缀的字符串。
//
// 提示：
//
// - 1 <= words.length <= 100
//
// - 1 <= words[i].length, pref.length <= 100
//
// - words[i] 和 pref 由小写英文字母组成
//
// 【算法思路】
// 构建一棵 26 叉前缀树（Trie），每个节点维护子节点数组 children 和经过该节点的单词计数 cnt。
// 将 words 中所有单词依次插入前缀树，沿路径将每个节点的 cnt 加 1；最后在前缀树中沿 pref 向下查找，若中途节点缺失则返回 0，否则返回终点的 cnt。
// 【图示推演】
// 以 words = [「pay」, 「attention」, 「attend」], pref = 「at」 为例：
// 插入后路径计数：root -> a(cnt=2) -> t(cnt=2) -> t(cnt=2) -> ...
//                root -> p(cnt=1) -> a(cnt=1) -> y(cnt=1)
// 查询 pref = 「at」：root -> a -> t，到达节点 t，返回 cnt = 2
// 【复杂度分析】
// 时间复杂度：O(L + m)，其中 L 为 words 中所有字符串长度之和，m 为 pref 长度。
// 空间复杂度：O(L * |Σ|)，其中 |Σ| = 26。
// ============================================================================
// clang-format on

class Trie {
    private Trie[] children = new Trie[26];
    private int cnt;

    public void insert(String w) {
        Trie node = this;
        for (int i = 0; i < w.length(); ++i) {
            int j = w.charAt(i) - 'a';
            // 若对应字符的子节点为空则新建节点
            if (node.children[j] == null) {
                node.children[j] = new Trie();
            }
            node = node.children[j];
            // 沿插入路径递增前缀计数 cnt
            ++node.cnt;
        }
    }

    public int search(String pref) {
        Trie node = this;
        for (int i = 0; i < pref.length(); ++i) {
            int j = pref.charAt(i) - 'a';
            // 查询过程中节点为空则说明无匹配前缀，返回 0
            if (node.children[j] == null) {
                return 0;
            }
            node = node.children[j];
        }
        return node.cnt;
    }
}

class Solution {
    public int prefixCount(String[] words, String pref) {
        Trie tree = new Trie();
        for (String w : words) {
            // 将所有单词插入前缀树，再查询 pref 对应的计数
            tree.insert(w);
        }
        return tree.search(pref);
    }
}