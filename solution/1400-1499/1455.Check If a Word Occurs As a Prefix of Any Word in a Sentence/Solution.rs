// ============================================================================
// 1455. 检查单词是否为句中其他单词的前缀 - 方法一：按空格分割并逐词匹配前缀
// 【算法思路】
// 将句子按空格拆分为单词序列，按从左到右的顺序检查每个单词是否以 searchWord 开头。
// 遇到第一个满足前缀条件的单词时立即返回其 1-based 下标；若全部不匹配则返回 -1。
// 【图示推演】
// sentence = 「i love eating burger」, searchWord = 「burg」
// 单词 1: 「i」      -> 非前缀
// 单词 2: 「love」   -> 非前缀
// 单词 3: 「eating」 -> 非前缀
// 单词 4: 「burger」 -> 以 「burg」 开头 -> 返回 4
// 【复杂度分析】
// 时间复杂度 O(m * n)（最坏情况），空间复杂度 O(m)，其中 m 为句子长度，n 为检索词长度。
// ============================================================================

impl Solution {
    pub fn is_prefix_of_word(sentence: String, search_word: String) -> i32 {
        let ss = sentence.split_whitespace().collect::<Vec<&str>>();
        for i in 0..ss.len() {
            // 检查当前单词是否以 search_word 开头
            if ss[i].starts_with(&search_word) {
                // 返回 1-based 下标
                return (i + 1) as i32;
            }
        }
        -1
    }
}
