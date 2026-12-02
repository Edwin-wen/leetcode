// ============================================================================
// 1858. 包含所有前缀的最长单词 - 方法一：前缀树（Trie）
//
// 【算法思路】
// 1. 构建一棵前缀树 Trie，每个节点包含长度为 26 的子节点数组 children 和单词结尾标记 isEnd。
// 2. 第一遍遍历 words，将所有单词插入前缀树，并在每个单词的末尾节点将 isEnd 置为 true。
// 3. 第二遍遍历 words，若当前单词 w 比当前最优解 ans 更长（或等长且字典序更小），则在前缀树中沿 w 的路径检查每个节点是否均满足 isEnd == true（即所有前缀均在词表中）；若全部满足则更新 ans。
//
// 【图示推演】
// 以 words = [「a」, 「app」, 「ap」, 「appl」, 「apple」, 「apply」] 为例：
//   插入前缀树后路径 a(E) -> p(E) -> p(E) -> l(E) -> e(E) / y(E)（E 表示 isEnd=true）
//   检查 「apple」：a, ap, app, appl, apple 均 isEnd=true -> ans = 「apple」
//   检查 「apply」：等长但 「apply」 > 「apple」，不更新 -> 返回 「apple」
//
// 【复杂度分析】
// - 时间复杂度：O(sum(|w|))，插入与查询每个单词均线性遍历其字符。
// - 空间复杂度：O(sum(|w|) * 26)，前缀树节点数组空间。
// ============================================================================

struct Trie {
    children: [Option<Box<Trie>>; 26],
    is_end: bool,
}

impl Trie {
    fn new() -> Self {
        Trie {
            children: Default::default(),
            is_end: false,
        }
    }

    fn insert(&mut self, w: &str) {
        let mut node = self;
        for c in w.chars() {
            let idx = (c as usize) - ('a' as usize);
            node = node.children[idx].get_or_insert_with(|| Box::new(Trie::new()));
        }
        // 标记单词结尾
        node.is_end = true;
    }

    fn search(&self, w: &str) -> bool {
        let mut node = self;
        for c in w.chars() {
            let idx = (c as usize) - ('a' as usize);
            if let Some(next_node) = &node.children[idx] {
                node = next_node.as_ref();
                // 验证路径上每个前缀节点均为单词结尾
                if !node.is_end {
                    return false;
                }
            }
        }
        true
    }
}

impl Solution {
    pub fn longest_word(words: Vec<String>) -> String {
        let mut trie = Trie::new();
        for w in &words {
            trie.insert(w);
        }
        let mut ans = String::new();
        for w in &words {
            // 满足更优且所有前缀均存在时更新 ans
            if (w.len() > ans.len() || (w.len() == ans.len() && w < &ans)) && trie.search(w) {
                ans = w.clone();
            }
        }
        ans
    }
}
