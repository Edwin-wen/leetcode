// ============================================================================
// 3734. 大于目标字符串的最小字典序回文排列 - 方法一：贪心构造
//
// 【题目描述】
// 给你两个长度均为 n 的字符串 s 和目标字符串 target，它们都由小写英文字母组成。
//
// 返回 字典序 最小的字符串 ，该字符串 既 是 s 的一个 回文 排列 ，又是字典序 严格 大于 target 的。如果不存在这样的排列，则返回一个空字符串。
//
// 如果字符串 a 和字符串 b 长度相同，在它们首次出现不同的位置上，字符串 a 处的字母在字母表中的顺序晚于字符串 b 处的对应字母，则字符串 a 在 字典序上严格大于 字符串 b。
//
// 排列 是指对字符串中所有字符的重新排列。
//
// 如果一个字符串从前向后读和从后向前读都一样，则该字符串是 回文 的。
//
// 示例 1：
//
// 输入：s = "baba", target = "abba"
//
// 输出："baab"
//
// 解释：
//
// - s 的回文排列（按字典序）是 "abba" 和 "baab"。
//
// - 字典序最小的、且严格大于 target 的排列是 "baab"。
//
// 示例 2：
//
// 输入：s = "baba", target = "bbaa"
//
// 输出：""
//
// 解释：
//
// - s 的回文排列（按字典序）是 "abba" 和 "baab"。
//
// - 它们中没有一个在字典序上严格大于 target。因此，答案是 ""。
//
// 示例 3：
//
// 输入：s = "abc", target = "abb"
//
// 输出：""
//
// 解释：
//
// s 没有回文排列。因此，答案是 ""。
//
// 示例 4：
//
// 输入：s = "aac", target = "abb"
//
// 输出："aca"
//
// 解释:
//
// - s 唯一的回文排列是 "aca"。
//
// - "aca" 在字典序上严格大于 target。因此，答案是 "aca"。
//
// 提示:
//
// - 1 <= n == s.length == target.length <= 300
//
// - s 和 target 仅由小写英文字母组成。
//
// 【算法思路】
// 先统计 s 中各字母频次：若奇数频次字母超过 1 个，则无法构成回文串，直接返回空串。
// 回文串由左半段（长度 halfLen = n / 2）与至多一个中心字母唯一决定。
// 先尽量让左半段匹配 target 的前 halfLen 个字符：若完全匹配且镜像后严格大于 target，直接返回。
// 否则从最长可匹配位置向前枚举分歧位 pos：在 pos 处放入严格大于 target[pos] 的最小可用字母，
// 剩余左半段字母按字典序升序填充，再镜像构造完整回文串，首个大于 target 的结果即为最优解。
//
// 【图示推演】
// 以 s = 「baba」, target = 「abba」 为例：freq = {a:2, b:2}, half = {a:1, b:1}, halfLen = 2：
// 1. 尝试完全匹配 targetHalf = 「ab」：可匹配，构造 「abba」，不严格大于 「abba」。
// 2. 从 pos = 1 向前枚举：targetHalf[1] = 'b'，无更大可用字母。
// 3. pos = 0：targetHalf[0] = 'a'，可选更大字母 'b'，剩余 'a' 升序填入得左半 「ba」，
//    镜像构造 「baab」 > 「abba」 -> 返回 「baab」。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)（或 O(n * |Sigma|)），枚举分歧位并构造候选回文串。
// 空间复杂度：O(n)，用于存储候选字符串与字母频次数组。
//
// 【语言实现说明】
// Rust 实现通过维护单个 freq 数组并在回退 pos 时逐位归还频次，避免每轮拷贝频次数组，时间复杂度优化至 O(n + |Sigma|)。
// ============================================================================

impl Solution {
    pub fn lex_palindromic_permutation(s: String, target: String) -> String {
        let mut freq = [0usize; 26];
        s.bytes().for_each(|ch| freq[(ch - b'a') as usize] += 1);
        // 奇数频次字符超过 1 个时无解
        if freq.iter().filter(|&&cnt| cnt & 1 != 0).count() > 1 {
            return String::new();
        }
        let mid = freq.iter().position(|cnt| cnt & 1 != 0);
        freq.iter_mut().for_each(|cnt| *cnt /= 2);
        let mut ans = s.into_bytes();
        let tgt = target.as_bytes();
        let half = ans.len() / 2;
        let make = |buf: &mut [u8]| {
            if let Some(ch) = mid {
                buf[half] = b'a' + ch as u8;
            }
            let len = buf.len();
            for idx in 0..half {
                let ch = buf[idx];
                buf[len - 1 - idx] = ch;
            }
        };
        let mut pos = 0;
        // 贪心匹配 target 左半段并原地扣减频次
        while pos < half {
            let ch = (tgt[pos] - b'a') as usize;
            if freq[ch] == 0 {
                break;
            }
            ans[pos] = tgt[pos];
            freq[ch] -= 1;
            pos += 1;
        }
        if pos == half {
            make(&mut ans);
            // 左半段完全匹配时检查镜像后的字节串是否严格大于 target
            if ans.as_slice() > tgt {
                return String::from_utf8(ans).unwrap();
            }
        }
        loop {
            if pos < half {
                let min = (tgt[pos] - b'a' + 1) as usize;
                // 在当前回退位寻找大于 target[pos] 的最小可用字母并升序填满剩余位
                if let Some(ch) = (min..26).find(|&ch| freq[ch] != 0) {
                    ans[pos] = b'a' + ch as u8;
                    freq[ch] -= 1;
                    let mut dst = pos + 1;
                    for (ch, &cnt) in freq.iter().enumerate() {
                        for off in 0..cnt {
                            ans[dst + off] = b'a' + ch as u8;
                        }
                        dst += cnt;
                    }
                    make(&mut ans);
                    return String::from_utf8(ans).unwrap();
                }
            }
            if pos == 0 {
                return String::new();
            }
            pos -= 1;
            // 当前位无更大可用字母时回退一位并归还该位频次
            freq[(tgt[pos] - b'a') as usize] += 1;
        }
    }
}
