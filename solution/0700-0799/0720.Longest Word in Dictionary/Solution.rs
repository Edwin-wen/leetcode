// ============================================================================
// 720. 词典中最长的单词 - 方法一：字典树（Trie）
//
// 【题目描述】
// 给出一个字符串数组 words 组成的一本英语词典。返回能够通过 words 中其它单词逐步添加一个字母来构造得到的 words 中最长的单词。
//
// 若其中有多个可行的答案，则返回答案中字典序最小的单词。若无答案，则返回空字符串。
//
// 请注意，单词应该从左到右构建，每个额外的字符都添加到前一个单词的结尾。
//
// 示例 1：
//
// 输入：words = ["w","wo","wor","worl", "world"]
// 输出："world"
// 解释： 单词"world"可由"w", "wo", "wor", 和 "worl"逐步添加一个字母组成。
//
// 示例 2：
//
// 输入：words = ["a", "banana", "app", "appl", "ap", "apply", "apple"]
// 输出："apple"
// 解释："apply" 和 "apple" 都能由词典中的单词组成。但是 "apple" 的字典序小于 "apply"
//
// 提示：
//
// - 1 <= words.length <= 1000
//
// - 1 <= words[i].length <= 30
//
// - 所有输入的字符串 words[i] 都只包含小写字母。
//
// 【算法思路】
// 如果一个单词 w 能够由词典中其它单词从 1 个字母开始每次在末尾追加 1 个字母逐步构造出来，那么 w 的每一个非空前缀（长度为 1, 2, ..., len(w)）都必须存在于 words 词典中。
// 先将所有单词插入同一棵字典树（Trie）中，并在每个单词结尾节点的 isEnd 标记为 true。
// 随后遍历每个候选单词 w，调用 search(w) 沿着 w 的字符路径从根向下走：要求路径上的每一个节点都存在且 isEnd == true（即所有前缀都在词典里）。在通过校验的单词中，按「长度更长优先，长度相同时字典序更小优先」更新答案即可。
//
// 【图示推演】
// 示例：words = [「a」, 「banana」, 「app」, 「appl」, 「ap」, 「apply」, 「apple」]
// 建 Trie 后各路径尾节点标记：
//   a(T) -> p(T) -> p(T) -> l(T) -> e(T) / y(T)
//   b(F) -> a(F) -> ... -> a(T)（前缀中断）
// 检验：
//   「banana」: 'b' 的 isEnd=False -> 淘汰
//   「apple」: a(T)->p(T)->p(T)->l(T)->e(T) 全为 True -> 长度 5
//   「apply」: 全为 True -> 长度 5，但「apple」<「apply」-> 返回「apple」
//
// 【复杂度分析】
// - 时间复杂度：O(L)，其中 L 为所有单词长度之和，建树与查询均只需遍历每个单词一次。
// - 空间复杂度：O(L * Sigma)，Sigma = 26 为字符集大小，最坏情况下字典树包含 O(L) 个节点。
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
            if node.children[idx].is_none() {
                node.children[idx] = Some(Box::new(Trie::new()));
            }
            node = node.children[idx].as_mut().unwrap();
        }
        // 单词末尾节点标记 is_end = true
        node.is_end = true;
    }

    fn search(&self, w: &str) -> bool {
        let mut node = self;
        for c in w.chars() {
            let idx = (c as usize) - ('a' as usize);
            // 沿着字符路径逐级检查每个前缀节点是否都是词典中的单词
            if node.children[idx].is_none() || !node.children[idx].as_ref().unwrap().is_end {
                return false;
            }
            node = node.children[idx].as_ref().unwrap();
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
        for w in words {
            // 校验通过后按长度优先、同长字典序最小规则更新 ans
            if trie.search(&w) && (ans.len() < w.len() || (ans.len() == w.len() && w < ans)) {
                ans = w;
            }
        }
        ans
    }
}
