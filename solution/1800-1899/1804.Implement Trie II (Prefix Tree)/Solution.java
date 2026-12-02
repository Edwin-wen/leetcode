// clang-format off
// ============================================================================
// 1804. 实现 Trie （前缀树） II - 方法一：数组实现前缀树
//
// 【算法思路】
// 在标准 26 叉前缀树节点中额外维护两个整型计数器：v 记录以该节点结尾的单词数量，pv 记录以该节点为前缀的单词数量。
// insert 沿单词路径创建缺失节点并递增沿途 pv，终点递增 v；
// countWordsEqualTo 与 countWordsStartingWith 复用 search 定位到目标节点，分别返回 v 与 pv；
// erase 沿路径递减沿途 pv，终点递减 v。
//
// 【图示推演】
// insert(「apple」) x2 -> 路径 a->p->p->l->e 各节点 pv=2, 终点 e 的 v=2
// countWordsStartingWith(「app」) -> 节点 p 的 pv=2
// erase(「apple」) -> 路径各节点 pv 减为 1, 终点 e 的 v 减为 1
// countWordsEqualTo(「apple」) -> 返回 1。
//
// 【复杂度分析】
// 时间复杂度：单次插入、查询、删除操作均为 O(L)，L 为字符串长度。
// 空间复杂度：O(T * C)，其中 T 为总节点数，字符集大小 C = 26。
// ============================================================================
// clang-format on

class Trie {
    private Trie[] children = new Trie[26];
    private int v;
    private int pv;

    public Trie() {
    }

    public void insert(String word) {
        Trie node = this;
        for (char c : word.toCharArray()) {
            c -= 'a';
            if (node.children[c] == null) {
                node.children[c] = new Trie();
            }
            node = node.children[c];
            // 沿途递增前缀经过计数 pv
            ++node.pv;
        }
        // 在单词末尾节点递增完整单词计数 v
        ++node.v;
    }

    public int countWordsEqualTo(String word) {
        Trie node = search(word);
        return node == null ? 0 : node.v;
    }

    public int countWordsStartingWith(String prefix) {
        Trie node = search(prefix);
        return node == null ? 0 : node.pv;
    }

    public void erase(String word) {
        Trie node = this;
        for (char c : word.toCharArray()) {
            c -= 'a';
            node = node.children[c];
            // 删除单词时沿途递减 pv 并在末尾递减 v
            --node.pv;
        }
        --node.v;
    }

    private Trie search(String word) {
        Trie node = this;
        for (char c : word.toCharArray()) {
            c -= 'a';
            if (node.children[c] == null) {
                return null;
            }
            node = node.children[c];
        }
        return node;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * int param_2 = obj.countWordsEqualTo(word);
 * int param_3 = obj.countWordsStartingWith(prefix);
 * obj.erase(word);
 */