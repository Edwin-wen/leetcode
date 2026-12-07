// ============================================================================
// 677. 键值映射 - 方法一：哈希表记录旧值 + 前缀树维护子树和
//
// 【题目描述】
// 设计一个 map ，满足以下几点:
//
// - 字符串表示键，整数表示值
//
// - 返回具有前缀等于给定字符串的键的值的总和
//
// 实现一个 MapSum 类：
//
// - MapSum() 初始化 MapSum 对象
//
// - void insert(String key, int val) 插入 key-val 键值对，字符串表示键 key ，整数表示值 val 。如果键 key 已经存在，那么原来的键值对 key-value 将被替代成新的键值对。
//
// - int sum(string prefix) 返回所有以该前缀 prefix 开头的键 key 的值的总和。
//
// 示例 1：
//
// 输入：
// ["MapSum", "insert", "sum", "insert", "sum"]
// [[], ["apple", 3], ["ap"], ["app", 2], ["ap"]]
// 输出：
// [null, null, 3, null, 5]
//
// 解释：
// MapSum mapSum = new MapSum();
// mapSum.insert("apple", 3);
// mapSum.sum("ap"); // 返回 3 (apple = 3)
// mapSum.insert("app", 2);
// mapSum.sum("ap"); // 返回 5 (apple + app = 3 + 2 = 5)
//
// 提示：
//
// - 1 <= key.length, prefix.length <= 50
//
// - key 和 prefix 仅由小写英文字母组成
//
// - 1 <= val <= 1000
//
// - 最多调用 50 次 insert 和 sum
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

public class Trie {
    private Trie[] children = new Trie[26];
    private int val;

    public void Insert(string w, int x) {
        Trie node = this;
        for (int i = 0; i < w.Length; ++i) {
            int idx = w[i] - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new Trie();
            }
            node = node.children[idx];
            // 沿插入路径为所有前置节点累加增量 x
            node.val += x;
        }
    }

    public int Search(string w) {
        Trie node = this;
        for (int i = 0; i < w.Length; ++i) {
            int idx = w[i] - 'a';
            if (node.children[idx] == null) {
                return 0;
            }
            node = node.children[idx];
        // 沿 prefix 向下定位，未断路则直接返回该节点统计的前缀总和
        }
        return node.val;
    }
}

public class MapSum {
    private Dictionary<string, int> d = new Dictionary<string, int>();
    private Trie trie = new Trie();

    public MapSum() {
    }

    public void Insert(string key, int val) {
        // 通过新值减旧值算出净增量 x，以支持重复键的覆盖语义
        int x = val - (d.ContainsKey(key) ? d[key] : 0);
        d[key] = val;
        trie.Insert(key, x);
    }

    public int Sum(string prefix) {
        return trie.Search(prefix);
    }
}

/**
 * Your MapSum object will be instantiated and called as such:
 * MapSum obj = new MapSum();
 * obj.Insert(key,val);
 * int param_2 = obj.Sum(prefix);
 */
