// ============================================================================
// 3720. 大于目标字符串的最小字典序排列 - 方法一：贪心 + 回退
//
// 【题目描述】
// 给你两个长度均为 n 且仅由小写英文字母组成的字符串 s 和 target。
//
// 返回 s 的 字典序最小的排列，要求该排列 严格 大于 target。如果 s 不存在任何字典序严格大于 target 的排列，则返回一个空字符串。
//
// 如果两个长度相同的字符串 a 和 b 在它们首次出现不同字符的位置上，字符串 a 对应的字母在字母表中出现在 b 对应字母的 后面 ，则字符串 a 字典序严格大于 字符串 b。
//
// 排列 是字符串中所有字符的一种重新排列。
//
// 示例 1:
//
// 输入: s = "abc", target = "bba"
//
// 输出: "bca"
//
// 解释:
//
// - s 的排列（按字典序）有 "abc", "acb", "bac", "bca", "cab" 和 "cba"。
//
// - 字典序严格大于 target 的最小排列是 "bca"。
//
// 示例 2:
//
// 输入: s = "leet", target = "code"
//
// 输出: "eelt"
//
// 解释:
//
// - s 的排列（按字典序）有 "eelt" ，"eetl" ，"elet" ，"elte" ，"etel" ，"etle" ，"leet" ，"lete" ，"ltee" ，"teel" ，"tele" 和 "tlee"。
//
// - 字典序严格大于 target 的最小排列是 "eelt"。
//
// 示例 3:
//
// 输入: s = "baba", target = "bbaa"
//
// 输出: ""
//
// 解释:
//
// - s 的排列（按字典序）有 "aabb" ，"abab" ，"abba" ，"baab" ，"baba" 和 "bbaa"。
//
// - 其中没有一个排列的字典序严格大于 target。因此，答案是 ""。
//
// 提示:
//
// - 1 <= s.length == target.length <= 300
//
// - s 和 target 仅由小写英文字母组成。
//
// 【算法思路】
// 1. 严格大于 target 且字典序最小的排列，结构必然是「尽可能长的公共前缀 + 分歧位放一个比 target[i] 大的最小可用字符 + 剩余字符升序排列」。
// 2. 先统计 s 中各字母频次 cnt，从左到右尽量与 target 逐位匹配，得到最长公共前缀。
// 3. 再从最长前缀末尾开始向前枚举分歧位置 i：尝试找一个大于 target[i] 且仍有剩余的最小字符，找到则立即将剩余字符按升序拼在后面返回；否则将前缀中已消耗的 target[i - 1] 归还 cnt 并继续回退。若全部失败则返回空串。
//
// 【图示推演】
// 示例: s = 「abc」, target = 「bba」
//   cnt = {a:1, b:1, c:1}
//   匹配前缀: i=0 匹配 'b' (cnt={a:1,c:1}); i=1 'b' 不足 -> 最长前缀 「b」(len=1)
//   回退枚举 i=1 (target[1]='b'): 找 >'b' 的最小剩余字符 -> 'c'
//   剩余字符升序为 「a」 -> 拼接 「b」 + 「c」 + 「a」 = 「bca」
//
// 【复杂度分析】
// 时间复杂度：O(n * |Σ|)，其中 n 为字符串长度，|Σ| = 26，每个回退位置最多扫描 26 个字母。
// 空间复杂度：O(n + |Σ|)，用于存储结果与字符计数数组。
// ============================================================================

impl Solution {
    pub fn lex_greater_permutation(s: String, target: String) -> String {
        let mut permutation = s.into_bytes();
        let target_bytes = target.as_bytes();
        let mut letter_counts = [0usize; 26];
        for &byte in &permutation {
            letter_counts[(byte - b'a') as usize] += 1;
        }
        let mut prefix_length = 0;
        // 从左到右尽可能多地匹配 target，构造最长公共前缀
        while prefix_length < target_bytes.len() {
            let target_letter = (target_bytes[prefix_length] - b'a') as usize;
            if letter_counts[target_letter] == 0 {
                break;
            }
            permutation[prefix_length] = target_bytes[prefix_length];
            letter_counts[target_letter] -= 1;
            prefix_length += 1;
        }
        loop {
            if prefix_length < target_bytes.len() {
                let next_letter = (target_bytes[prefix_length] - b'a') as usize + 1;
                if let Some(replacement_letter) =
                    // 在分歧位寻找大于 target[prefix_length] 的最小可用字符
                    (next_letter..26).find(|&letter| letter_counts[letter] > 0)
                {
                    permutation[prefix_length] = b'a' + replacement_letter as u8;
                    letter_counts[replacement_letter] -= 1;
                    let mut write_index = prefix_length + 1;
                    for (letter, &count) in letter_counts.iter().enumerate() {
                        for _ in 0..count {
                            permutation[write_index] = b'a' + letter as u8;
                            write_index += 1;
                        }
                    }
                    return String::from_utf8(permutation).unwrap();
                }
            }
            if prefix_length == 0 {
                return String::new();
            }
            prefix_length -= 1;
            // 当前位置无更大字符可用，将前一位字符归还计数并继续回退
            letter_counts[(target_bytes[prefix_length] - b'a') as usize] += 1;
        }
    }
}
