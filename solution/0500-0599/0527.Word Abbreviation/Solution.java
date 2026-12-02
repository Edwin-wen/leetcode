// clang-format off
// ============================================================================
// 527. 单词缩写 - 方法一：按长度与尾字母分组 + 字典树计数
//
// 【算法思路】
// 两个单词的初始缩写要想发生冲突，它们的总长度 m 和最后一个字母必须完全相同（因为相同前缀之后紧接「省略长度 + 尾字母」）。
// 因此按 (m, 尾字母) 将所有单词分组，为每组单独建立一棵字典树 Trie；插入单词时沿路径累加每个节点的经过计数 cnt。
// 查询单词 w 的最短唯一前缀时，从根向下走到首个 cnt == 1 的节点即说明该前缀在同组内唯一；若缩写长度 cnt + 2 < m（中间至少省去 2 个字符，数字至少占 1 位），生成缩写，否则保留原单词。
//
// 【图示推演】
// 示例同组单词（m=8, 尾字母=「l」）：「internal」, 「interval」
// 插入后 Trie 路径：i(2)->n(2)->t(2)->e(2)->r(2)─┬─n(1)->a(1)->l(1)
//                                                └─v(1)->a(1)->l(1)
// 「internal」在第 6 步 n 处 cnt==1，cnt=6，判断 6+2 >= 8（不更短）-> 保留 「internal」
// 同理若同组为 「internet」(m=8,t) 独享首字母 i(cnt==1)，cnt=1 且 1+2<8 -> 缩写 「i6t」
//
// 【复杂度分析】
// - 时间复杂度：O(L)，其中 L 为所有单词长度之和，每个单词在所属字典树中插入和查询各走一遍。
// - 空间复杂度：O(L)，所有分组字典树的节点总数与总字符数成正比。
// ============================================================================
// clang-format on

class Trie {
    private final Trie[] children = new Trie[26];
    private int cnt;

    public void insert(String w) {
        Trie node = this;
        // 逐字符插入字典树并更新节点计数 cnt
        for (char c : w.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new Trie();
            }
            node = node.children[idx];
            ++node.cnt;
        }
    }

    public int search(String w) {
        Trie node = this;
        int ans = 0;
        // 向下搜索首个 cnt == 1 的深度，确定最小唯一前缀长度
        for (char c : w.toCharArray()) {
            ++ans;
            int idx = c - 'a';
            node = node.children[idx];
            if (node.cnt == 1) {
                return ans;
            }
        }
        return w.length();
    }
}

class Solution {
    public List<String> wordsAbbreviation(List<String> words) {
        Map<List<Integer>, Trie> tries = new HashMap<>();
        for (var w : words) {
            // 以 (词长, 尾字母) 为键分组建立字典树
            var key = List.of(w.length(), w.charAt(w.length() - 1) - 'a');
            tries.putIfAbsent(key, new Trie());
            tries.get(key).insert(w);
        }
        List<String> ans = new ArrayList<>();
        for (var w : words) {
            int m = w.length();
            var key = List.of(m, w.charAt(m - 1) - 'a');
            int cnt = tries.get(key).search(w);
            // 仅当缩写长度严格小于原长（cnt + 2 < m）时采用缩写形式
            ans.add(cnt + 2 >= m ? w : w.substring(0, cnt) + (m - cnt - 1) + w.substring(m - 1));
        }
        return ans;
    }
}