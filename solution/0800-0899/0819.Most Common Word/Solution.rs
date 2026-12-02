// ============================================================================
// 819. 最常见的单词 - 方法一：正则匹配/双指针 + 哈希表
// 【算法思路】
// 先将禁用词数组 banned 存入哈希集合，以便在 O(1) 时间内过滤禁用词。
// 提取段落 paragraph 中所有连续英文字母组成的单词并统一转为小写（使用双指针扫描、正则表达式 [a-z]+ 或按非字母字符切分）。
// 用哈希表统计所有非禁用词的出现频次，同时记录或最后选出出现次数最多的单词返回。
// 【图示推演】
// 输入：paragraph = 「Bob hit a ball, the hit BALL flew far after it was hit.」, banned = [「hit」]
//   转小写并切分单词 -> [bob, hit, a, ball, the, hit, ball, flew, far, after, it, was, hit]
//   跳过禁用词「hit」后统计频次: ball: 2, 其余均: 1
//   返回频次最高的单词「ball」
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为段落长度，m 为禁用词总长度。
// 空间复杂度：O(n + m)，用于存储禁用词集合及单词频次哈希表。
//
// 【语言实现说明】
// Rust 版本原地调用 make_ascii_lowercase() 后按非 a..=z 字符 split 切分单词。
// ============================================================================

use std::collections::{HashMap, HashSet};
impl Solution {
    pub fn most_common_word(mut paragraph: String, banned: Vec<String>) -> String {
        // 就地将段落所有 ASCII 大写字母转为小写
        paragraph.make_ascii_lowercase();
        let banned: HashSet<&str> = banned.iter().map(String::as_str).collect();
        let mut map = HashMap::new();
        // 按非小写字母分隔符切分出各个单词并过滤空串与禁用词
        for word in paragraph.split(|c| !matches!(c, 'a'..='z')) {
            if word.is_empty() || banned.contains(word) {
                continue;
            }
            let val = map.get(&word).unwrap_or(&0) + 1;
            map.insert(word, val);
        }
        // 从频次哈希表中选出计数最大的单词
        map.into_iter()
            .max_by_key(|&(_, v)| v)
            .unwrap()
            .0
            .to_string()
    }
}
