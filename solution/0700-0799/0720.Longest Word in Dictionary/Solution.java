// clang-format off
// ============================================================================
// 720. 词典中最长的单词 - 方法一：字典树（Trie）
//
// 【题目描述】
// 给出一个字符串数组 words 组成的一本英语词典。返回能够通过 words 中其它单词逐步添加一个字母来构造得到的 words 中最长的单词。
//
// 若其中有多个可行的答案，则返回答案中字典序最小的单词。若无答案，则返回空字符串。
//
// 请注意，单词应该从左到右构建，每个额外的字符都添加到前一个单词的结尾。
//
// 示例 1：
//
// 输入：words = ["w","wo","wor","worl", "world"]
// 输出："world"
// 解释： 单词"world"可由"w", "wo", "wor", 和 "worl"逐步添加一个字母组成。
//
// 示例 2：
//
// 输入：words = ["a", "banana", "app", "appl", "ap", "apply", "apple"]
// 输出："apple"
// 解释："apply" 和 "apple" 都能由词典中的单词组成。但是 "apple" 的字典序小于 "apply"
//
// 提示：
//
// - 1 <= words.length <= 1000
//
// - 1 <= words[i].length <= 30
//
// - 所有输入的字符串 words[i] 都只包含小写字母。
//
// 【算法思路】
// 如果一个单词 w 能够由词典中其它单词从 1 个字母开始每次在末尾追加 1 个字母逐步构造出来，那么 w 的每一个非空前缀（长度为 1, 2, ..., len(w)）都必须存在于 words 词典中。
// 先将所有单词插入同一棵字典树（Trie）中，并在每个单词结尾节点的 isEnd 标记为 true。
// 随后遍历每个候选单词 w，调用 search(w) 沿着 w 的字符路径从根向下走：要求路径上的每一个节点都存在且 isEnd == true（即所有前缀都在词典里）。在通过校验的单词中，按「长度更长优先，长度相同时字典序更小优先」更新答案即可。
//
// 【图示推演】
// 示例：words = [「a」, 「banana」, 「app」, 「appl」, 「ap」, 「apply」, 「apple」]
// 建 Trie 后各路径尾节点标记：
//   a(T) -> p(T) -> p(T) -> l(T) -> e(T) / y(T)
//   b(F) -> a(F) -> ... -> a(T)（前缀中断）
// 检验：
//   「banana」: 'b' 的 isEnd=False -> 淘汰
//   「apple」: a(T)->p(T)->p(T)->l(T)->e(T) 全为 True -> 长度 5
//   「apply」: 全为 True -> 长度 5，但「apple」<「apply」-> 返回「apple」
//
// 【复杂度分析】
// - 时间复杂度：O(L)，其中 L 为所有单词长度之和，建树与查询均只需遍历每个单词一次。
// - 空间复杂度：O(L * Sigma)，Sigma = 26 为字符集大小，最坏情况下字典树包含 O(L) 个节点。
// ============================================================================
// clang-format on

class Trie {
    private Trie[] children = new Trie[26];
    private boolean isEnd = false;

    public void insert(String w) {
        Trie node = this;
        for (char c : w.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new Trie();
            }
            node = node.children[idx];
        }
        // 将当前单词末尾节点标记为完整单词
        node.isEnd = true;
    }

    public boolean search(String w) {
        Trie node = this;
        for (char c : w.toCharArray()) {
            int idx = c - 'a';
            // 检查从根到末字符的每一个前缀节点都必须是词典中的完整词
            if (node.children[idx] == null || !node.children[idx].isEnd) {
                return false;
            }
            node = node.children[idx];
        }
        return true;
    }
}

class Solution {
    public String longestWord(String[] words) {
        Trie trie = new Trie();
        for (String w : words) {
            trie.insert(w);
        }
        String ans = "";
        for (String w : words) {
            // 筛选可逐步拼出的单词并维护最长最小字典序解
            if (trie.search(w)
                && (ans.length() < w.length()
                    || (ans.length() == w.length() && w.compareTo(ans) < 0))) {
                ans = w;
            }
        }
        return ans;
    }
}
