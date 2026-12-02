// ============================================================================
// 2451. 差值数组不同的字符串 - 方法二：差值编码为字符串
//
// 【算法思路】
// 与方法一核心思想相同，先利用迭代器计算相邻字节之差，再将差值数组直接映射为字符串作为哈希表的键进行分组。
// 最后遍历哈希表的值列表，找出唯一长度为 1 的分组并返回该字符串。
//
// 【图示推演】
// 示例：words = [「aaa」, 「bob」, 「ccc」]
// 「aaa」 -> [0, 0]   -> 编码键1 -> 出现 2 次 (「aaa」, 「ccc」)
// 「bob」 -> [13,-13] -> 编码键2 -> 出现 1 次 (「bob」)
// 返回唯一分组中的 「bob」
//
// 【复杂度分析】
// - 时间复杂度：O(m * n)，其中 m 为单词数，n 为单词长度。
// - 空间复杂度：O(m + n)，哈希表存储分组映射。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn odd_string(words: Vec<String>) -> String {
        let mut h = HashMap::new();

        for w in words {
            let bytes: Vec<i32> = w
                .bytes()
                .zip(w.bytes().skip(1))
                // 通过 zip 迭代相邻字节计算差值序列
                .map(|(current, next)| (next - current) as i32)
                .collect();

            // 将差值序列编码为字符串键
            let s: String = bytes.iter().map(|&b| char::from(b as u8)).collect();

            h.entry(s).or_insert(vec![]).push(w);
        }

        for strs in h.values() {
            // 返回仅包含一个单词的分组元素
            if strs.len() == 1 {
                return strs[0].clone();
            }
        }

        String::from("")
    }
}
