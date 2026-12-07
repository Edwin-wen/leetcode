// ============================================================================
// 3518. 最小回文排列 II - 方法一：组合计数 + 逐位试填
// 【题目描述】
// 给你一个 回文 字符串 s 和一个整数 k。
//
// 返回 s 的按字典序排列的 第 k 小 回文排列。如果不存在 k 个不同的回文排列，则返回空字符串。
//
// 注意： 产生相同回文字符串的不同重排视为相同，仅计为一次。
//
// 如果一个字符串从前往后和从后往前读都相同，那么这个字符串是一个 回文 字符串。
//
// 排列 是字符串中所有字符的重排。
//
// 如果字符串 a 按字典序小于字符串 b，则表示在第一个不同的位置，a 中的字符比 b 中的对应字符在字母表中更靠前。
//
// 如果在前 min(a.length, b.length) 个字符中没有区别，则较短的字符串按字典序更小。
//
// 示例 1：
//
// 输入： s = "abba", k = 2
//
// 输出： "baab"
//
// 解释：
//
// - "abba" 的两个不同的回文排列是 "abba" 和 "baab"。
//
// - 按字典序，"abba" 位于 "baab" 之前。由于 k = 2，输出为 "baab"。
//
// 示例 2：
//
// 输入： s = "aa", k = 2
//
// 输出： ""
//
// 解释：
//
// - 仅有一个回文排列："aa"。
//
// - 由于 k = 2 超过了可能的排列数，输出为空字符串。
//
// 示例 3：
//
// 输入： s = "bacab", k = 1
//
// 输出： "abcba"
//
// 解释：
//
// - "bacab" 的两个不同的回文排列是 "abcba" 和 "bacab"。
//
// - 按字典序，"abcba" 位于 "bacab" 之前。由于 k = 1，输出为 "abcba"。
//
// 提示：
//
// - 1 <= s.length <= 10^4
//
// - s 由小写英文字母组成。
//
// - 保证 s 是回文字符串。
//
// - 1 <= k <= 10^6
//
// 【算法思路】
// 回文串由前半部分多重集唯一决定，因此求第 k 小不同回文排列等价于求前半部分字符多重集的第 k 小不同排列。
// 统计各字符频次并取半得到 half，若奇数频次字符超过 1 个或总排列数小于 k 则无解返回空串。
// 从左到右逐位试填 'a'..'z'：假设当前位选字母 i，计算剩余字符的多重集排列数 suffix（超过 k 上限 10^6+1 时截断防溢出）；若 suffix >= rank 则确定选 i，否则令 rank -= suffix 并尝试下一个字母。最后补上中心字符并镜像右半部分。
// 【图示推演】
// 以 s = 「abba」, k = 2 为例：half = {'a':1, 'b':1}，halfLen = 2，rank = 2：
// 1. 第 0 位试填 'a'：剩余 {'b':1}，suffix = 1 < rank(2) -> 跳过 'a'，rank = 2 - 1 = 1
// 2. 第 0 位试填 'b'：剩余 {'a':1}，suffix = 1 >= rank(1) -> 确定第 0 位为 'b'
// 3. 第 1 位试填 'a'：剩余空集，suffix = 1 >= rank(1) -> 确定第 1 位为 'a'
// 4. 镜像右半部分：「ba」 -> 「baab」
// 【复杂度分析】
// 时间复杂度：O(n * |Σ|^2)，其中 n 为字符串长度，|Σ| = 26，由于组合数在达到 k 上限时立即截断，单次计数极快。
// 空间复杂度：O(n + |Σ|)，用于存储结果串与频次数组。
// ============================================================================

impl Solution {
    pub fn smallest_palindrome(s: String, k: i32) -> String {
        let bytes = s.as_bytes();
        let rank = k.max(1) as usize;
        const COUNT_LIMIT: usize = 1_000_001;
        let mut frequencies = [0usize; 26];
        for &byte in bytes {
            frequencies[(byte - b'a') as usize] += 1;
        }
        let mut odd_count = 0usize;
        let mut middle_char_index = 26u8;
        for char_index in 0..26 {
            if frequencies[char_index] & 1 == 1 {
                odd_count += 1;
                middle_char_index = char_index as u8;
            }
        }
        if odd_count > 1 {
            return String::new();
        }
        let mut half_frequencies = [0usize; 26];
        let mut half_length = 0usize;
        for char_index in 0..26 {
            half_frequencies[char_index] = frequencies[char_index] / 2;
            half_length += half_frequencies[char_index];
        }
        // 闭包计算多重集排列数，利用组合数累乘并在达到 COUNT_LIMIT 时截断
        let count_permutations = |counts: &[usize; 26]| -> usize {
            let mut remaining: usize = counts.iter().sum();
            let mut permutations = 1usize;
            for &count in counts {
                if count == 0 {
                    continue;
                }
                let selected = count.min(remaining - count);
                let mut combinations = 1usize;
                for step in 1..=selected {
                    combinations = combinations * (remaining - step + 1) / step;
                    if combinations >= COUNT_LIMIT {
                        combinations = COUNT_LIMIT;
                        break;
                    }
                }
                permutations *= combinations;
                if permutations >= COUNT_LIMIT {
                    return COUNT_LIMIT;
                }
                remaining -= count;
            }
            permutations
        };
        // 总排列数小于目标名次 rank 时返回空串
        if rank > count_permutations(&half_frequencies) {
            return String::new();
        }
        let length = bytes.len();
        let mut palindrome = vec![0u8; length];
        let mut remaining_rank = rank;
        let mut position = 0usize;
        for _ in 0..half_length {
            for char_index in 0..26 {
                if half_frequencies[char_index] == 0 {
                    continue;
                }
                half_frequencies[char_index] -= 1;
                // 试填当前字母并计算剩余字符的排列数
                let suffix_count = count_permutations(&half_frequencies);
                // 若后缀排列数足够覆盖 remaining_rank，则确定当前位字符
                if suffix_count >= remaining_rank {
                    palindrome[position] = char_index as u8 + b'a';
                    position += 1;
                    break;
                }
                // 否则扣除该分支数量并恢复计数，继续尝试更大字母
                remaining_rank -= suffix_count;
                half_frequencies[char_index] += 1;
            }
        }
        if middle_char_index < 26 {
            palindrome[half_length] = middle_char_index + b'a';
        }
        for index in 0..half_length {
            palindrome[length - 1 - index] = palindrome[index];
        }
        String::from_utf8(palindrome).unwrap()
    }
}
