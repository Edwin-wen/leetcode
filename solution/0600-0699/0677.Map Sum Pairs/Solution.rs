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

struct Trie {
    children: Vec<Option<Box<Trie>>>,
    val: i32,
}

impl Trie {
    fn new() -> Self {
        Trie {
            children: (0..26).map(|_| None).collect(),
            val: 0,
        }
    }

    fn insert(&mut self, w: &str, x: i32) {
        let mut node = self;
        for c in w.chars() {
            let idx = (c as usize) - ('a' as usize);
            if node.children[idx].is_none() {
                node.children[idx] = Some(Box::new(Trie::new()));
            }
            node = node.children[idx].as_mut().unwrap();
            // 为插入路径经过的每个前缀节点累加上差值 x
            node.val += x;
        }
    }

    fn search(&self, w: &str) -> i32 {
        let mut node = self;
        for c in w.chars() {
            let idx = (c as usize) - ('a' as usize);
            if node.children[idx].is_none() {
                return 0;
            }
            node = node.children[idx].as_ref().unwrap();
        }
        // 检索到 prefix 末节点后返回其维护的前缀总和
        node.val
    }
}

struct MapSum {
    d: std::collections::HashMap<String, i32>,
    trie: Trie,
}

impl MapSum {
    fn new() -> Self {
        MapSum {
            d: std::collections::HashMap::new(),
            trie: Trie::new(),
        }
    }

    fn insert(&mut self, key: String, val: i32) {
        // 计算新值与原值的差额 x，实现键存在时的替换更新
        let x = val - self.d.get(&key).unwrap_or(&0);
        self.d.insert(key.clone(), val);
        self.trie.insert(&key, x);
    }

    fn sum(&self, prefix: String) -> i32 {
        self.trie.search(&prefix)
    }
}
