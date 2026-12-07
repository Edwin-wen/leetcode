// clang-format off
// ============================================================================
// 745. 前缀和后缀搜索 - 方法二：双字典树 + 逆序双指针
//
// 【题目描述】
// 设计一个包含一些单词的特殊词典，并能够通过前缀和后缀来检索单词。
//
// 实现 WordFilter 类：
//
// - WordFilter(string[] words) 使用词典中的单词 words 初始化对象。
//
// - f(string pref, string suff) 返回词典中具有前缀 pref 和后缀 suff 的单词的下标。如果存在不止一个满足要求的下标，返回其中 最大的下标 。如果不存在这样的单词，返回 -1 。
//
// 示例：
//
// 输入
// ["WordFilter", "f"]
// [[["apple"]], ["a", "e"]]
// 输出
// [null, 0]
// 解释
// WordFilter wordFilter = new WordFilter(["apple"]);
// wordFilter.f("a", "e"); // 返回 0 ，因为下标为 0 的单词：前缀 prefix = "a" 且 后缀 suffix = "e" 。
//
// 提示：
//
// - 1 <= words.length <= 10^4
//
// - 1 <= words[i].length <= 7
//
// - 1 <= pref.length, suff.length <= 7
//
// - words[i]、pref 和 suff 仅由小写英文字母组成
//
// - 最多对函数 f 执行 10^4 次调用
//
// 【算法思路】
// 构建两棵字典树：前缀树 p 插入原单词，后缀树 s 插入反转后的单词；在经过的每个节点上按顺序追加当前单词下标 i。
// 由于 words 按下标 0, 1, ..., N - 1 顺序插入，每个节点保存的 indexes 列表天然严格递增。
// 查询 f(pref, suff) 时，先在 p 中查出 pref 对应的下标列表 a，在 s 中查出 reverse(suff) 对应的下标列表 b，再从两个有序列表末尾出发用双指针寻找最大的公共下标。
//
// 【图示推演】
// words = [「apple」, 「able」, 「ape」] (下标 0, 1, 2)
// p(「a」) -> [0, 1, 2];  s(reverse(「e」)) -> [0, 1, 2]
// 若查 pref=「ap」, suff=「e」: a = [0, 2], b = [0, 1, 2]
// 双指针从尾向前: i=1 (a[1]=2), j=2 (b[2]=2) -> 相等命中，立即返回最大公共下标 2
//
// 【复杂度分析】
// 时间复杂度：初始化 O(N * L)，单次查询 O(L + N)；空间复杂度 O(N * L)，其中 N 为单词数，L 为最大词长。
// ============================================================================
// clang-format on

class Trie {
    Trie[] children = new Trie[26];
    List<Integer> indexes = new ArrayList<>();

    void insert(String word, int i) {
        Trie node = this;
        for (char c : word.toCharArray()) {
            c -= 'a';
            if (node.children[c] == null) {
                node.children[c] = new Trie();
            }
            node = node.children[c];
            // 在节点下标列表中按顺序追加词索引，天然保持升序
            node.indexes.add(i);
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
        return node.indexes;
    }
}

class WordFilter {
    private Trie p = new Trie();
    private Trie s = new Trie();

    public WordFilter(String[] words) {
        for (int i = 0; i < words.length; ++i) {
            String w = words[i];
            p.insert(w, i);
            // 正序插入前缀树 p，反转单词后插入后缀树 s
            s.insert(new StringBuilder(w).reverse().toString(), i);
        }
    }

    public int f(String pref, String suff) {
        suff = new StringBuilder(suff).reverse().toString();
        List<Integer> a = p.search(pref);
        List<Integer> b = s.search(suff);
        if (a.isEmpty() || b.isEmpty()) {
            return -1;
        }
        int i = a.size() - 1, j = b.size() - 1;
        // 逆序双指针匹配两个递增下标序列的最大公共元素
        while (i >= 0 && j >= 0) {
            int c = a.get(i), d = b.get(j);
            if (c == d) {
                return c;
            }
            if (c > d) {
                --i;
            } else {
                --j;
            }
        }
        return -1;
    }
}

/**
 * Your WordFilter object will be instantiated and called as such:
 * WordFilter obj = new WordFilter(words);
 * int param_1 = obj.f(pref,suff);
 */