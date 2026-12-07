// clang-format off
// ============================================================================
// 425. 单词方块 - 方法一：前缀树 + DFS 回溯
//
// 【题目描述】
// 给定一个单词集合 words （没有重复），找出并返回其中所有的 单词方块 。 words 中的同一个单词可以被 多次 使用。你可以按 任意顺序 返回答案。
//
// 一个单词序列形成了一个有效的 单词方块 的意思是指从第 k 行和第 k 列 0 <= k < max(numRows, numColumns) 来看都是相同的字符串。
//
// - 例如，单词序列 ["ball","area","lead","lady"] 形成了一个单词方块，因为每个单词从水平方向看和从竖直方向看都是相同的。
//
// 示例 1：
//
// 输入：words = ["area","lead","wall","lady","ball"]
// 输出: [["ball","area","lead","lady"],
// ["wall","area","lead","lady"]]
// 解释：
// 输出包含两个单词方块，输出的顺序不重要，只需要保证每个单词方块内的单词顺序正确即可。
//
// 示例 2：
//
// 输入：words = ["abat","baba","atan","atal"]
// 输出：[["baba","abat","baba","atal"],
// ["baba","abat","baba","atan"]]
// 解释：
// 输出包含两个单词方块，输出的顺序不重要，只需要保证每个单词方块内的单词顺序正确即可。
//
// 提示:
//
// - 1 <= words.length <= 1000
//
// - 1 <= words[i].length <= 4
//
// - words[i] 长度相同
//
// - words[i] 只由小写英文字母组成
//
// - words[i] 都 各不相同
//
// 【算法思路】
// 在长度为 L 的单词方块中，第 idx 行单词的前 idx 个字符，必须与已选前 idx 行单词各自的第 idx 列字符完全一致。
// 先将所有单词插入前缀树（Trie），并在每个前缀树节点记录经过该节点的所有单词下标列表 v，从而 O(idx) 查出全部候选单词。
// 枚举首行单词后进行 DFS：每次根据当前已选行 t 的第 idx = t.length 列拼接出目标前缀 pref，从 Trie 中取出所有匹配下标并回溯填充下一行，当 t.length == L 时收集解。
//
// 【图示推演】
// 以 words = [「ball」, 「area」, 「lead」, 「lady」] 为例（L = 4）：
//   已选第 0 行: t = [「ball」]
//   第 1 行前缀为第 0 行第 1 列 -> pref = 「a」 -> Trie 查出「area」
//   已选前 2 行: t = [「ball」, 「area」]
//   第 2 行前缀为各行第 2 列 -> pref = 「l」+「e」=「le」 -> Trie 查出「lead」
//   第 3 行前缀为各行第 3 列 -> pref = 「l」+「a」+「d」=「lad」 -> Trie 查出「lady」-> 收解
//
// 【复杂度分析】
// 时间复杂度：构建 Trie 为 O(N * L)，DFS 最坏情况受前缀剪枝约束，远小于 O(N^L * L)，其中 N <= 1000、L <= 4。
// 空间复杂度：O(N * L^2)，Trie 节点及每个节点保存的候选下标列表。
// ============================================================================
// clang-format on

class Trie {
    Trie[] children = new Trie[26];
    List<Integer> v = new ArrayList<>();

    void insert(String word, int i) {
        Trie node = this;
        for (char c : word.toCharArray()) {
            c -= 'a';
            if (node.children[c] == null) {
                node.children[c] = new Trie();
            }
            node = node.children[c];
            // 在每个前缀节点挂载以当前路径为前缀的所有单词下标
            node.v.add(i);
        }
    }

    List<Integer> search(String pref) {
        Trie node = this;
        for (char c : pref.toCharArray()) {
            c -= 'a';
            if (node.children[c] == null) {
                return Collections.emptyList();
            }
            node = node.children[c];
        }
        return node.v;
    }
}

class Solution {
    private Trie trie = new Trie();
    private String[] words;
    private List<List<String>> ans = new ArrayList<>();

    public List<List<String>> wordSquares(String[] words) {
        this.words = words;
        for (int i = 0; i < words.length; ++i) {
            trie.insert(words[i], i);
        }

        List<String> t = new ArrayList<>();
        for (String w : words) {
            t.add(w);
            dfs(t);
            t.remove(t.size() - 1);
        }
        return ans;
    }

    private void dfs(List<String> t) {
        // 行数达到单词长度时拷贝当前方案加入答案
        if (t.size() == words[0].length()) {
            ans.add(new ArrayList<>(t));
            return;
        }
        int idx = t.size();
        StringBuilder pref = new StringBuilder();
        // 收集已有行在第 idx 列的字符拼接成下一行的目标前缀
        for (String x : t) {
            pref.append(x.charAt(idx));
        }
        List<Integer> indexes = trie.search(pref.toString());
        // 枚举 Trie 匹配的候选单词并执行递归与状态恢复
        for (int i : indexes) {
            t.add(words[i]);
            dfs(t);
            t.remove(t.size() - 1);
        }
    }
}