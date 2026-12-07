// ============================================================================
// 890. 查找和替换模式 - 方法一：哈希表
//
// 【题目描述】
// 你有一个单词列表 words 和一个模式 pattern，你想知道 words 中的哪些单词与模式匹配。
//
// 如果存在字母的排列 p ，使得将模式中的每个字母 x 替换为 p(x) 之后，我们就得到了所需的单词，那么单词与模式是匹配的。
//
// （回想一下，字母的排列是从字母到字母的双射：每个字母映射到另一个字母，没有两个字母映射到同一个字母。）
//
// 返回 words 中与给定模式匹配的单词列表。
//
// 你可以按任何顺序返回答案。
//
// 示例：
//
// 输入：words = ["abc","deq","mee","aqq","dkd","ccc"], pattern = "abb"
// 输出：["mee","aqq"]
// 解释：
// "mee" 与模式匹配，因为存在排列 {a -> m, b -> e, ...}。
// "ccc" 与模式不匹配，因为 {a -> c, b -> c, ...} 不是排列。
// 因为 a 和 b 映射到同一个字母。
//
// 提示：
//
// - 1 <= pattern.length <= 20
//
// - 1 <= words.length <= 50
//
// - words[i].length == pattern.length
//
// - pattern 和 words[i] 只包含小写英文字母。
//
// 【算法思路】
// 判断单词 word 与模式串 pattern 是否匹配，等价于判断两者之间是否存在字母到字母的双射（一一对应，不能多对一或一对多）。
// 对每个候选单词同步扫描 word 与 pattern，分别用两张映射表 m1、m2 记录双方字符上次出现的下标位置编号。
// 若当前位置 word[i] 与 pattern[i] 此前记录的映射编号不相等，说明违反双射关系，直接判为不匹配；否则同步更新两者的最新位置编号。
//
// 【图示推演】
// 以 pattern = 「abb」 为例检验 word = 「mee」 与 「ccc」：
// 1) word = 「mee」, pattern = 「abb」:
//    i=0: m1['m']=0 == m2['a']=0 -> 更新 m1['m']=1, m2['a']=1
//    i=1: m1['e']=0 == m2['b']=0 -> 更新 m1['e']=2, m2['b']=2
//    i=2: m1['e']=2 == m2['b']=2 -> 更新 m1['e']=3, m2['b']=3  ==> 匹配成功
// 2) word = 「ccc」, pattern = 「abb」:
//    i=0: m1['c']=0 == m2['a']=0 -> 更新 m1['c']=1, m2['a']=1
//    i=1: m1['c']=1 != m2['b']=0 -> 冲突（'c' 既对应 'a' 又对应 'b'） ==> 匹配失败
//
// 【复杂度分析】
// 时间复杂度 O(nk)，空间复杂度 O(k)（若使用定长 ASCII 数组则辅助空间为 O(|Σ|) = O(128)），其中 n 为 words 长度、k 为单词长度。
//
// 【语言实现说明】
// Rust 版本使用两个 HashMap 存储 0-based 下标，未出现的字符通过 unwrap_or(&n) 统一映射到哨兵值 n。
// ============================================================================

use std::collections::HashMap;
impl Solution {
    pub fn find_and_replace_pattern(words: Vec<String>, pattern: String) -> Vec<String> {
        let pattern = pattern.as_bytes();
        let n = pattern.len();
        words
            .into_iter()
            .filter(|word| {
                let word = word.as_bytes();
                // 使用两个哈希表分别维护词与模式字符最近一次出现的 0-based 下标
                let mut map1 = HashMap::new();
                let mut map2 = HashMap::new();
                for i in 0..n {
                    // 未出现字符默认取哨兵值 n，若两边上次位置不一致则非双射
                    if map1.get(&word[i]).unwrap_or(&n) != map2.get(&pattern[i]).unwrap_or(&n) {
                        return false;
                    }
                    // 同步更新当前字符对在两张表中的最新下标 i
                    map1.insert(word[i], i);
                    map2.insert(pattern[i], i);
                }
                true
            })
            .collect()
    }
}
