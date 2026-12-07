// clang-format off
// ============================================================================
// 336. 回文对 - 方法二：前缀树（Trie 逆向匹配）
//
// 【题目描述】
// 给定一个由唯一字符串构成的 0 索引 数组 words 。
//
// 回文对 是一对整数 (i, j) ，满足以下条件：
//
// - 0 <= i, j < words.length，
//
// - i != j ，并且
//
// - words[i] + words[j]（两个字符串的连接）是一个回文串。
//
// 返回一个数组，它包含 words 中所有满足 回文对 条件的字符串。
//
// 你必须设计一个时间复杂度为 O(sum of words[i].length) 的算法。
//
// 示例 1：
//
// 输入：words = ["abcd","dcba","lls","s","sssll"]
// 输出：[[0,1],[1,0],[3,2],[2,4]]
// 解释：可拼接成的回文串为 ["dcbaabcd","abcddcba","slls","llssssll"]
//
// 示例 2：
//
// 输入：words = ["bat","tab","cat"]
// 输出：[[0,1],[1,0]]
// 解释：可拼接成的回文串为 ["battab","tabbat"]
//
// 示例 3：
//
// 输入：words = ["a",""]
// 输出：[[0,1],[1,0]]
//
// 提示：
//
// - 1 <= words.length <= 5000
//
// - 0 <= words[i].length <= 300
//
// - words[i] 由小写英文字母组成
//
// 【算法思路】
// 方法一在每个切点都需要生成整段子串的逆串并做字符串哈希；改用前缀树（Trie）存储所有正序单词及其下标后，可在验证一侧为回文的同时，将另一侧字符从右向左直接沿着 Trie 向下匹配，从而省去每次构造逆序字符串对象的开销。
// 具体地：对单词 w 的每个切分点 j，若后缀 w[j..m-1] 是回文，则在 Trie 中倒序检索前缀 w[0..j-1]；若 j > 0 且前缀 w[0..j-1] 是回文，则在 Trie 中倒序检索后缀 w[j..m-1]。匹配到非空单词下标 k != i 即构成回文对。
//
// 【图示推演】
// 以 words = [「bat」, 「tab」, 「lls」, 「s」] 为例：
//   Trie 存入: b->a->t(0), t->a->b(1), l->l->s(2), s(3)
//   扫描 「lls」(i=2), j=2: 前缀 「ll」 是回文, 在 Trie 逆向查找后缀 「s」 -> 命中节点 3 -> 加入 [3, 2]
//   扫描 「bat」(i=0), j=3: 后缀 「」 是回文, 在 Trie 逆向查找 「bat」 (即 t->a->b) -> 命中 1 -> 加入 [0, 1]
//
// 【复杂度分析】
// 时间复杂度：O(n * L^2)，其中 n 为单词数，L 为最大单词长度。
// 空间复杂度：O(n * L)，前缀树节点总数为所有单词长度之和量级。
// ============================================================================
// clang-format on

class Trie {
    Trie[] children = new Trie[26];
    Integer v;

    // 将正序单词 w 及其下标 i 插入前缀树
    void insert(String w, int i) {
        Trie node = this;
        for (char c : w.toCharArray()) {
            c -= 'a';
            if (node.children[c] == null) {
                node.children[c] = new Trie();
            }
            node = node.children[c];
        }
        node.v = i;
    }

    // 沿区间 [i, j] 从右往左在 Trie 中匹配（等价于检索该子串的逆序串）
    Integer search(String w, int i, int j) {
        Trie node = this;
        for (int k = j; k >= i; --k) {
            int idx = w.charAt(k) - 'a';
            if (node.children[idx] == null) {
                return null;
            }
            node = node.children[idx];
        }
        return node.v;
    }
}

class Solution {
    public List<List<Integer>> palindromePairs(String[] words) {
        Trie trie = new Trie();
        int n = words.length;
        for (int i = 0; i < n; ++i) {
            trie.insert(words[i], i);
        }
        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            String w = words[i];
            int m = w.length();
            for (int j = 0; j <= m; ++j) {
                // 后缀 w[j..m-1] 为回文时，逆向检索前缀 w[0..j-1]
                if (isPalindrome(w, j, m - 1)) {
                    Integer k = trie.search(w, 0, j - 1);
                    if (k != null && k != i) {
                        ans.add(Arrays.asList(i, k));
                    }
                }
                // j > 0 且前缀 w[0..j-1] 为回文时，逆向检索后缀 w[j..m-1]
                if (j != 0 && isPalindrome(w, 0, j - 1)) {
                    Integer k = trie.search(w, j, m - 1);
                    if (k != null && k != i) {
                        ans.add(Arrays.asList(k, i));
                    }
                }
            }
        }
        return ans;
    }

    // TLE
    // private boolean isPalindrome(String w, int i, int j) {
    //     for (; i < j; ++i, --j) {
    //         if (w.charAt(i) != w.charAt(j)) {
    //             return false;
    //         }
    //     }
    //     return true;
    // }

    // 双指针判定区间 [start, end] 是否为回文
    private boolean isPalindrome(String w, int start, int end) {
        int i = start, j = end;
        for (; i < j; ++i, --j) {
            if (w.charAt(i) != w.charAt(j)) {
                return false;
            }
        }
        return true;
    }
}