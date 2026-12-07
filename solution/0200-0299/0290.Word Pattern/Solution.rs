// ============================================================================
// 290. 单词规律 - 方法一：双哈希表维护双射
//
// 【题目描述】
// 给定一种规律 pattern 和一个字符串 s ，判断 s 是否遵循相同的规律。
//
// 这里的 遵循 指完全匹配，例如， pattern 里的每个字母和字符串 s 中的每个非空单词之间存在着双向连接的对应规律。具体来说：
//
// - pattern 中的每个字母都 恰好 映射到 s 中的一个唯一单词。
//
// - s 中的每个唯一单词都 恰好 映射到 pattern 中的一个字母。
//
// - 没有两个字母映射到同一个单词，也没有两个单词映射到同一个字母。
//
// 示例1:
//
// 输入: pattern = "abba", s = "dog cat cat dog"
// 输出: true
//
// 示例 2:
//
// 输入:pattern = "abba", s = "dog cat cat fish"
// 输出: false
//
// 示例 3:
//
// 输入: pattern = "aaaa", s = "dog cat cat dog"
// 输出: false
//
// 提示:
//
// - 1 <= pattern.length <= 300
//
// - pattern 只包含小写英文字母
//
// - 1 <= s.length <= 3000
//
// - s 只包含小写英文字母和 ' '
//
// - s 不包含 任何前导或尾随对空格
//
// - s 中每个单词都被 单个空格 分隔
//
// 【算法思路】
// 将字符串 s 按空格切分为单词数组 ws，首先判断 pattern 长度与 ws 长度是否相等，不等则不可能匹配。
// 规律匹配要求字符与单词之间构成严格的双射（一一对应）：既不能一个字符对应两个不同单词，也不能两个不同字符对应同一个单词。
// 使用两张哈希表 d1（字符 -> 单词）和 d2（单词 -> 字符）同步校验：遇到冲突立即返回 false；遍历完所有位置无冲突则返回 true。
//
// 【图示推演】
// 示例：pattern = 「abba」, s = 「dog cat cat dog」
// ws = [「dog」, 「cat」, 「cat」, 「dog」], len == 4
// i=0: 'a'<->「dog」  记录 d1['a']=「dog」, d2[「dog」]='a'
// i=1: 'b'<->「cat」  记录 d1['b']=「cat」, d2[「cat」]='b'
// i=2: 'b'<->「cat」  d1['b']==「cat」 且 d2[「cat」]=='b' (一致)
// i=3: 'a'<->「dog」  d1['a']==「dog」 且 d2[「dog」]=='a' (一致) -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(m + n)，分割字符串与遍历比较均为线性时间，m、n 分别为 pattern 与 s 的长度。
// - 空间复杂度：O(m + n)，用于存储切分后的单词数组及两张映射表。
//
// 【语言实现说明】
// Rust 版本分别用 map1、map2 记录每个字符与每个单词「首次出现的下标 i」，若对应位置的首次出现下标不同则说明双射关系被破坏。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn word_pattern(pattern: String, s: String) -> bool {
        let cs1: Vec<char> = pattern.chars().collect();
        let cs2: Vec<&str> = s.split_whitespace().collect();
        let n = cs1.len();
        // 字符数量与单词数量不等时直接返回 false
        if n != cs2.len() {
            return false;
        }
        let mut map1 = HashMap::new();
        let mut map2 = HashMap::new();
        for i in 0..n {
            let c = cs1[i];
            let s = cs2[i];
            // 分别记录字符 c 与单词 s 首次出现的索引位置
            if !map1.contains_key(&c) {
                map1.insert(c, i);
            }
            if !map2.contains_key(&s) {
                map2.insert(s, i);
            }
            // 若两者的首次出现索引不一致，说明破坏了一一对应关系
            if map1.get(&c) != map2.get(&s) {
                return false;
            }
        }
        true
    }
}
