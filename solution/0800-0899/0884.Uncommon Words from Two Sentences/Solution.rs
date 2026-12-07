// ============================================================================
// 884. 两句话中的不常见单词 - 方法一：哈希表计数
//
// 【题目描述】
// 句子 是一串由空格分隔的单词。每个 单词 仅由小写字母组成。
//
// 如果某个单词在其中一个句子中恰好出现一次，在另一个句子中却 没有出现 ，那么这个单词就是 不常见的 。
//
// 给你两个 句子 s1 和 s2 ，返回所有 不常用单词 的列表。返回列表中单词可以按 任意顺序 组织。
//
// 示例 1：
//
// 输入：s1 = "this apple is sweet", s2 = "this apple is sour"
// 输出：["sweet","sour"]
//
// 示例 2：
//
// 输入：s1 = "apple apple", s2 = "banana"
// 输出：["banana"]
//
// 提示：
//
// - 1 <= s1.length, s2.length <= 200
//
// - s1 和 s2 由小写英文字母和空格组成
//
// - s1 和 s2 都不含前导或尾随空格
//
// - s1 和 s2 中的所有单词间均由单个空格分隔
//
// 【算法思路】
// 「在其中一个句子中恰好出现一次，且在另一个句子中未出现」等价于「将两个句子的所有单词合并后，总出现次数恰好为 1」。
// 使用哈希表统计 s1 和 s2 按空格拆分后所有单词的出现频次，最后收集所有频次等于 1 的单词即可。
//
// 【图示推演】
// 示例：s1 = 「this apple is sweet」, s2 = 「this apple is sour」
// 合并计数：{this: 2, apple: 2, is: 2, sweet: 1, sour: 1}
// 筛选频次为 1 的单词 -> [「sweet」, 「sour」]
//
// 【复杂度分析】
// - 时间复杂度：O(m + n)，其中 m、n 分别为 s1 和 s2 的长度，拆分与哈希统计均为线性时间。
// - 空间复杂度：O(m + n)，哈希表存储所有出现过的单词。
//
// 【语言实现说明】
// Rust 实现使用布尔值标记是否首次出现（首次置 true，再次出现置 false），注意若某单词出现奇数次（>=3）此写法会翻回 true，仅在频次<=2 时等价于计数。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn uncommon_from_sentences(s1: String, s2: String) -> Vec<String> {
        let mut map = HashMap::new();
        for s in s1.split(' ') {
            // 用布尔哈希表记录单词首次出现状态
            map.insert(s, !map.contains_key(s));
        }
        for s in s2.split(' ') {
            // 遍历第二个句子更新单词出现标记
            map.insert(s, !map.contains_key(s));
        }
        let mut res = Vec::new();
        for (k, v) in map {
            // 收集标记为 true 的单词作为结果
            if v {
                res.push(String::from(k));
            }
        }
        res
    }
}
