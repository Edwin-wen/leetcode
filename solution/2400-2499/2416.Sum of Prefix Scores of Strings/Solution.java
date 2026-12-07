// clang-format off
// ============================================================================
// 2416. 字符串的前缀分数和 - 方法一：字典树（Trie）
// 【题目描述】
// 给你一个长度为 n 的数组 words ，该数组由 非空 字符串组成。
//
// 定义字符串 term 的 分数 等于以 term 作为 前缀 的 words[i] 的数目。
//
// - 例如，如果 words = ["a", "ab", "abc", "cab"] ，那么 "ab" 的分数是 2 ，因为 "ab" 是 "ab" 和 "abc" 的一个前缀。
//
// 返回一个长度为 n 的数组 answer ，其中 answer[i] 是 words[i] 的每个非空前缀的分数 总和 。
//
// 注意：字符串视作它自身的一个前缀。
//
// 示例 1：
//
// 输入：words = ["abc","ab","bc","b"]
// 输出：[5,4,3,2]
// 解释：对应每个字符串的答案如下：
// - "abc" 有 3 个前缀："a"、"ab" 和 "abc" 。
// - 2 个字符串的前缀为 "a" ，2 个字符串的前缀为 "ab" ，1 个字符串的前缀为 "abc" 。
// 总计 answer[0] = 2 + 2 + 1 = 5 。
// - "ab" 有 2 个前缀："a" 和 "ab" 。
// - 2 个字符串的前缀为 "a" ，2 个字符串的前缀为 "ab" 。
// 总计 answer[1] = 2 + 2 = 4 。
// - "bc" 有 2 个前缀："b" 和 "bc" 。
// - 2 个字符串的前缀为 "b" ，1 个字符串的前缀为 "bc" 。
// 总计 answer[2] = 2 + 1 = 3 。
// - "b" 有 1 个前缀："b"。
// - 2 个字符串的前缀为 "b" 。
// 总计 answer[3] = 2 。
//
// 示例 2：
//
// 输入：words = ["abcd"]
// 输出：[4]
// 解释：
// "abcd" 有 4 个前缀 "a"、"ab"、"abc" 和 "abcd"。
// 每个前缀的分数都是 1 ，总计 answer[0] = 1 + 1 + 1 + 1 = 4 。
//
// 提示：
//
// - 1 <= words.length <= 1000
//
// - 1 <= words[i].length <= 1000
//
// - words[i] 由小写英文字母组成
//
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