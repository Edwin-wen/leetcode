// ============================================================================
// 3093. 最长公共后缀查询 - 方法一：字典树
//
// 【算法思路】
// 1. 公共后缀等价于字符串反转后的公共前缀，因此将 wordsContainer 中每个字符串倒序插入字典树。
// 2. 字典树每个节点维护经过该节点的最短字符串长度 length 和对应下标 idx；按顺序插入时，仅当新字符串严格更短（len < node.length）才更新，天然满足「同最短长度取更早下标」。
// 3. 查询 wordsQuery[i] 时同样倒序沿字典树向下匹配，尽可能走深；遇到空子节点时停止，当前节点的 idx 即为最长公共后缀对应的最优下标。
//
// 【图示推演】
// 以 wordsContainer = [「abcd」, 「bcd」, 「xbcd」], wordsQuery = [「cd」, 「xyz」] 为例：
// 倒序插入：root 记最短 len=3, idx=1 (「bcd」)；路径 'd'->'c'->'b' 沿途节点均记 len=3, idx=1。
// 查询 「cd」：倒序走 'd'->'c'，停在节点 'c'，返回 idx = 1。
// 查询 「xyz」：倒序首字符 'z' 无子节点，停在 root，返回 root.idx = 1。
//
// 【复杂度分析】
// 时间复杂度：O(L1 * |Σ| + L2)，其中 L1、L2 分别为 wordsContainer 与 wordsQuery 的总字符数，|Σ| = 26。
// 空间复杂度：O(L1 * |Σ|)，为字典树节点占用的空间。
// ============================================================================

const INF: i32 = i32::MAX;

struct TrieNode {
    children: [Option<Box<TrieNode>>; 26],
    length: i32,
    idx: i32,
}

impl TrieNode {
    fn new() -> Self {
        Self {
            children: Default::default(),
            length: INF,
            idx: INF,
        }
    }

    fn insert(&mut self, w: &[u8], i: i32) {
        let len = w.len() as i32;
        // 根节点维护全局最短字符串下标
        if self.length > len {
            self.length = len;
            self.idx = i;
        }
        let mut node = self;
        // 倒序插入字节序列，沿途维护最短长度与最早下标
        for c in w.iter().rev() {
            let idx = (*c - b'a') as usize;
            if node.children[idx].is_none() {
                node.children[idx] = Some(Box::new(TrieNode::new()));
            }
            node = node.children[idx].as_mut().unwrap();
            if node.length > len {
                node.length = len;
                node.idx = i;
            }
        }
    }

    fn query(&self, w: &[u8]) -> i32 {
        let mut node = self;
        // 倒序沿字典树匹配最长公共后缀，遇 None 停止并返回 idx
        for c in w.iter().rev() {
            let idx = (*c - b'a') as usize;
            match &node.children[idx] {
                Some(child) => node = child,
                None => break,
            }
        }
        node.idx
    }
}

impl Solution {
    pub fn string_indices(words_container: Vec<String>, words_query: Vec<String>) -> Vec<i32> {
        let mut trie = TrieNode::new();
        for (i, w) in words_container.iter().enumerate() {
            trie.insert(w.as_bytes(), i as i32);
        }
        words_query
            .iter()
            .map(|w| trie.query(w.as_bytes()))
            .collect()
    }
}
