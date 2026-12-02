// ============================================================================
// 2451. 差值数组不同的字符串 - 方法一：哈希表模拟
//
// 【算法思路】
// 对每个字符串 words[i]，计算其相邻字符 ASCII 码之差构成长度为 n-1 的差值序列，并将其编码为哈希表的键（如元组或字符串）。
// 用哈希表将相同差值序列的字符串归为一组；由于除一个字符串外其余差值序列完全相同，遍历哈希表返回列表长度为 1 的那组中的字符串即可。
//
// 【图示推演】
// 示例：words = [「adc」, 「wzy」, 「abc」]
// 「adc」 -> 差值 [3, -1]  | 分组: {(3,-1): [「adc」]}
// 「wzy」 -> 差值 [3, -1]  | 分组: {(3,-1): [「adc」, 「wzy」]}
// 「abc」 -> 差值 [1,  1]  | 分组: {(3,-1): [...], (1,1): [「abc」]}
// 长度为 1 的分组对应 「abc」
//
// 【复杂度分析】
// - 时间复杂度：O(m * n)，其中 m 为单词个数，n 为单词长度。
// - 空间复杂度：O(m + n)，哈希表最多存储 2 个不同的差值键及全部单词引用。
// ============================================================================

use std::collections::HashMap;
impl Solution {
    pub fn odd_string(words: Vec<String>) -> String {
        let n = words[0].len();
        let mut map: HashMap<String, (bool, usize)> = HashMap::new();
        for (i, word) in words.iter().enumerate() {
            let mut k = String::new();
            for j in 1..n {
                // 拼接相邻字节差值形成分组键
                k.push_str(&(word.as_bytes()[j] - word.as_bytes()[j - 1]).to_string());
                k.push(',');
            }
            // 标记该差值键是否首次出现（仅出现一次时为 true）
            let new_is_only = !map.contains_key(&k);
            map.insert(k, (new_is_only, i));
        }
        for (is_only, i) in map.values() {
            // 返回唯一标记为 true 对应的原字符串
            if *is_only {
                return words[*i].clone();
            }
        }
        String::new()
    }
}
