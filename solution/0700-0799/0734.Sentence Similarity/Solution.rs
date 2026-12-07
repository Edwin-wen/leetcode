// ============================================================================
// 734. 句子相似性 - 方法一：哈希集合查对
//
// 【题目描述】
// 我们可以将一个句子表示为一个单词数组，例如，句子 "I am happy with leetcode" 可以表示为 arr = ["I","am",happy","with","leetcode"]
//
// 给定两个句子 sentence1 和 sentence2 分别表示为一个字符串数组，并给定一个字符串对 similarPairs ，其中 similarPairs[i] = [x_i, y_i] 表示两个单词 x_i and y_i 是相似的。
//
// 如果 sentence1 和 sentence2 相似则返回 true ，如果不相似则返回 false 。
//
// 两个句子是相似的，如果:
//
// - 它们具有 相同的长度 (即相同的字数)
//
// - sentence1[i] 和 sentence2[i] 是相似的
//
// 请注意，一个词总是与它自己相似，也请注意，相似关系是不可传递的。例如，如果单词 a 和 b 是相似的，单词 b 和 c 也是相似的，那么 a 和 c 不一定相似 。
//
// 示例 1:
//
// 输入: sentence1 = ["great","acting","skills"], sentence2 = ["fine","drama","talent"], similarPairs = [["great","fine"],["drama","acting"],["skills","talent"]]
// 输出: true
// 解释: 这两个句子长度相同，每个单词都相似。
//
// 示例 2:
//
// 输入: sentence1 = ["great"], sentence2 = ["great"], similarPairs = []
// 输出: true
// 解释: 一个单词和它本身相似。
//
// 示例 3:
//
// 输入: sentence1 = ["great"], sentence2 = ["doubleplus","good"], similarPairs = [["great","doubleplus"]]
// 输出: false
// 解释: 因为它们长度不同，所以返回false。
//
// 提示:
//
// - 1 <= sentence1.length, sentence2.length <= 1000
//
// - 1 <= sentence1[i].length, sentence2[i].length <= 20
//
// - sentence1[i] 和 sentence2[i] 只包含大小写英文字母
//
// - 0 <= similarPairs.length <= 2000
//
// - similarPairs[i].length == 2
//
// - 1 <= x_i.length, y_i.length <= 20
//
// - 所有对 (xi, yi) 都是 不同 的
//
// 【算法思路】
// 两个句子相似的前提是词数相等，若长度不同直接返回 false。
// 由于相似关系不具备传递性，只需将 similarPairs 中每对单词 (x, y) 存入哈希集合，支持 O(1) 查询一对词是否直接相似。
// 随后同步遍历 sentence1[i] 与 sentence2[i]：若两词不相等，且正反两个方向组成的单词对均不在集合中，返回 false。
//
// 【图示推演】
// sentence1 = [「great」, 「acting」, 「skills」]
// sentence2 = [「fine」,  「drama」,  「talent」]
// 集合 s 存入: {「great#fine」, 「drama#acting」, 「skills#talent」} (及反向)
// i=0: 「great」 != 「fine」, 命中集合 -> 继续
// i=1: 「acting」 != 「drama」, 命中集合 -> 继续
// i=2: 「skills」 != 「talent」, 命中集合 -> 返回 true
//
// 【复杂度分析】
// 时间复杂度 O(L)，空间复杂度 O(L)，其中 L 为两个句子与相似单词对中所有字符串的总长度。
// ============================================================================

use std::collections::HashSet;

impl Solution {
    pub fn are_sentences_similar(
        sentence1: Vec<String>,
        sentence2: Vec<String>,
        similar_pairs: Vec<Vec<String>>,
    ) -> bool {
        // 句子单词个数不一致直接返回 false
        if sentence1.len() != sentence2.len() {
            return false;
        }

        // 将 similar_pairs 收集为二元组 HashSet
        let s: HashSet<(String, String)> = similar_pairs
            .into_iter()
            .map(|pair| (pair[0].clone(), pair[1].clone()))
            .collect();

        for (x, y) in sentence1.iter().zip(sentence2.iter()) {
            // 对应单词不相等时，分别查询正反两种排列是否存在于集合中
            if x != y
                && !s.contains(&(x.clone(), y.clone()))
                && !s.contains(&(y.clone(), x.clone()))
            {
                return false;
            }
        }
        true
    }
}
