// ============================================================================
// 734. 句子相似性 - 方法一：哈希集合查对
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
