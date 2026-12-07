// ============================================================================
// 648. 单词替换 - 方法一：前缀树（Trie）
//
// 【题目描述】
// 在英语中，我们有一个叫做 词根(root) 的概念，可以词根 后面 添加其他一些词组成另一个较长的单词——我们称这个词为 衍生词 (derivative)。例如，词根 help，跟随着 继承词 "ful"，可以形成新的单词 "helpful"。
//
// 现在，给定一个由许多 词根 组成的词典 dictionary 和一个用空格分隔单词形成的句子 sentence。你需要将句子中的所有 衍生词 用 词根 替换掉。如果 衍生词 有许多可以形成它的 词根，则用 最短 的 词根 替换它。
//
// 你需要输出替换之后的句子。
//
// 示例 1：
//
// 输入：dictionary = ["cat","bat","rat"], sentence = "the cattle was rattled by the battery"
// 输出："the cat was rat by the bat"
//
// 示例 2：
//
// 输入：dictionary = ["a","b","c"], sentence = "aadsfasf absbs bbab cadsfafs"
// 输出："a a b c"
//
// 提示：
//
// - 1 <= dictionary.length <= 1000
//
// - 1 <= dictionary[i].length <= 100
//
// - dictionary[i] 仅由小写字母组成。
//
// - 1 <= sentence.length <= 10^6
//
// - sentence 仅由小写字母和空格组成。
//
// - sentence 中单词的总量在范围 [1, 1000] 内。
//
// - sentence 中每个单词的长度在范围 [1, 1000] 内。
//
// - sentence 中单词之间由一个空格隔开。
//
// - sentence 没有前导或尾随空格。
//
// 【算法思路】
// 为了快速为每个衍生词匹配词典中最短的词根前缀，将 dictionary 中的全部词根插入一棵 26 叉前缀树 Trie 中，并在每个词根的结尾节点标记 isEnd = true。
// 随后将句子 sentence 按空格拆分为若干单词，对每个单词 w 从前缀树根节点出发逐字符向下匹配：
// 1) 若中途某字符对应的子节点为空，说明不存在任何词根前缀，直接返回原词 w；
// 2) 若走到某节点时发现 isEnd == true，由于是按前缀长度由短到长推进，当前遇到的必然是最短词根，立即截断并返回该前缀。
// 3) 若整个单词遍历完均未遇到 isEnd，返回原词 w。
//
// 【图示推演】
// 示例：dictionary = [「cat」, 「bat」, 「rat」], sentence = 「the cattle was rattled by the battery」
// Trie 树分支：root -c-> a -> t(end), root -b-> a -> t(end), root -r-> a -> t(end)
// 检索 「cattle」: c -> a -> t(end=true) 立即命中，替换为 「cat」
// 检索 「the」   : t 子节点不存在，直接保留原词 「the」
// 最终拼接得到：「the cat was rat by the bat」
//
// 【复杂度分析】
// - 时间复杂度：O(D + S)，其中 D 为词典中所有词根的总长度，S 为句子长度；建树与检索均只需线性扫描字符。
// - 空间复杂度：O(D + S)，前缀树最多包含 O(D) 个节点，拆分与拼接句子消耗 O(S) 空间。
// ============================================================================

struct Trie {
    children: Vec<Option<Box<Trie>>>,
    is_end: bool,
}

impl Trie {
    fn new() -> Self {
        Self {
            children: (0..26).map(|_| None).collect(),
            is_end: false,
        }
    }

    // 将词根逐字符插入 Trie，不存在的子节点按需创建
    fn insert(&mut self, w: String) {
        let mut node = self;
        for c in w.chars() {
            let idx = (c as u8 - b'a') as usize;
            node = node.children[idx].get_or_insert(Box::new(Trie::new()));
        }
        node.is_end = true;
    }

    // 沿字符路径查找最短词根，失配则返回原单词
    fn search(&self, w: &str) -> String {
        let mut node = self;
        for (i, c) in w.chars().enumerate() {
            let idx = (c as u8 - b'a') as usize;
            if node.children[idx].is_none() {
                return w.to_string();
            }
            node = node.children[idx].as_ref().unwrap();
            // 首次触达 is_end 时立即截取最短前缀返回
            if node.is_end {
                return w[..i + 1].to_string();
            }
        }
        w.to_string()
    }
}

impl Solution {
    pub fn replace_words(dictionary: Vec<String>, sentence: String) -> String {
        let mut trie = Trie::new();
        for w in dictionary {
            trie.insert(w);
        }

        sentence
            // 按空白切分句子并对每个单词执行词根替换
            .split_whitespace()
            .map(|w| trie.search(w))
            .collect::<Vec<_>>()
            .join(" ")
    }
}
