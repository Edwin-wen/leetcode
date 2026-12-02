// clang-format off
// ============================================================================
// 677. 键值映射 - 方法一：哈希表记录旧值 + 前缀树维护子树和
//
// 【算法思路】
// 使用哈希表 d 记录每个已插入键 key 当前对应的最新值，使用前缀树 Trie 的每个节点维护字段 val，表示「所有经过该节点的键的值的总和」。
// 1) insert(key, val)：因为重复插入相同 key 时需要覆盖旧值而非累加，先从哈希表查出旧值 old（不存在则为 0），计算增量 x = val - old，更新 d[key] = val，再沿 key 在前缀树中的路径把每个经过节点的 val 都加上增量 x；
// 2) sum(prefix)：从前缀树根出发沿 prefix 逐字符向下走，若中途路径断开则说明没有任何键以此为前缀，返回 0；走到 prefix 末尾节点后，直接返回该节点的 val 即可。
//
// 【图示推演】
// 示例：insert(「apple」, 3) -> 路径 a->p->p->l->e 各节点 val += 3，d[「apple」] = 3
// sum(「ap」) -> 走到 a->p，返回 val = 3
// insert(「app」, 2) -> x = 2 - 0 = 2，路径 a->p->p 各节点 val += 2 (a,p,p 变为 5)
// sum(「ap」) -> 走到 a->p，返回 val = 5
//
// 【复杂度分析】
// - 时间复杂度：insert 操作 O(K)，sum 操作 O(P)，其中 K 和 P 分别为插入键与查询前缀的长度。
// - 空间复杂度：O(N * K * |Σ|)，其中 N 为插入的键数量，|Σ| = 26 为字符集大小。
// ============================================================================
// clang-format on

class Trie {
    private Trie[] children = new Trie[26];
    private int val;

    public void insert(String w, int x) {
        Trie node = this;
        for (int i = 0; i < w.length(); ++i) {
            int idx = w.charAt(i) - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new Trie();
            }
            node = node.children[idx];
            // 插入时将净增量 x 累加至路径上的所有前缀节点
            node.val += x;
        }
    }

    public int search(String w) {
        Trie node = this;
        for (int i = 0; i < w.length(); ++i) {
            int idx = w.charAt(i) - 'a';
            if (node.children[idx] == null) {
                return 0;
            }
            node = node.children[idx];
        // 走到 prefix 对应节点直接返回其维护的前缀键值总和
        }
        return node.val;
    }
}

class MapSum {
    private Map<String, Integer> d = new HashMap<>();
    private Trie trie = new Trie();

    public MapSum() {
    }

    public void insert(String key, int val) {
        // 用新值减去哈希表中记录的旧值得到增量 x，再更新前缀树
        int x = val - d.getOrDefault(key, 0);
        d.put(key, val);
        trie.insert(key, x);
    }

    public int sum(String prefix) {
        return trie.search(prefix);
    }
}

/**
 * Your MapSum object will be instantiated and called as such:
 * MapSum obj = new MapSum();
 * obj.insert(key,val);
 * int param_2 = obj.sum(prefix);
 */