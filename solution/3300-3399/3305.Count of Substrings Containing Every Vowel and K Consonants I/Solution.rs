// ============================================================================
// 3305. 元音辅音字符串计数 I - 方法一：问题转换 + 滑动窗口
// 【题目描述】
// 给你一个字符串 word 和一个 非负 整数 k。
//
// 返回 word 的 子字符串 中，每个元音字母（'a'、'e'、'i'、'o'、'u'）至少 出现一次，并且 恰好 包含 k 个辅音字母的子字符串的总数。
//
// 示例 1：
//
// 输入：word = "aeioqq", k = 1
//
// 输出：0
//
// 解释：
//
// 不存在包含所有元音字母的子字符串。
//
// 示例 2：
//
// 输入：word = "aeiou", k = 0
//
// 输出：1
//
// 解释：
//
// 唯一一个包含所有元音字母且不含辅音字母的子字符串是 word[0..4]，即 "aeiou"。
//
// 示例 3：
//
// 输入：word = "ieaouqqieaouqq", k = 1
//
// 输出：3
//
// 解释：
//
// 包含所有元音字母并且恰好含有一个辅音字母的子字符串有：
//
// - word[0..5]，即 "ieaouq"。
//
// - word[6..11]，即 "qieaou"。
//
// - word[7..12]，即 "ieaouq"。
//
// 提示：
//
// - 5 <= word.length <= 250
//
// - word 仅由小写英文字母组成。
//
// - 0 <= k <= word.length - 5
//
// 【算法思路】
// 「恰好包含 k 个辅音且 5 种元音齐全」的子串数难以直接单调滑窗，可转化为「至少包含 k 个辅音且 5 种元音齐全」的子串数 f(k) 减去「至少包含 k + 1 个辅音且 5 种元音齐全」的子串数 f(k + 1)。
// 计算 f(k) 时用哈希表 cnt 维护窗口内元音频次、x 维护辅音个数：右端扩张后，只要 x >= k 且 len(cnt) == 5 就不断右移左边界 l 直至不满足，此时以 [0, l-1] 为起点的 l 个子串均满足条件，累加 ans += l。
// 【图示推演】
// word = 「ieaouqqieaouqq」, k = 1
// f(1): 统计所有含 5 元音且辅音 >= 1 的子串总数
// f(2): 统计所有含 5 元音且辅音 >= 2 的子串总数
// 恰好含 1 个辅音的合法子串数 = f(1) - f(2) = 3
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n = len(word)，两次滑动窗口均为线性。
// 空间复杂度：O(1)，哈希表最多存储 5 个元音字母。
// ============================================================================

impl Solution {
    pub fn count_of_substrings(word: String, k: i32) -> i32 {
        fn f(word: &Vec<char>, k: i32) -> i32 {
            let mut ans = 0;
            let mut l = 0;
            let mut x = 0;
            let mut cnt = std::collections::HashMap::new();

            let is_vowel = |c: char| matches!(c, 'a' | 'e' | 'i' | 'o' | 'u');

            for (r, &c) in word.iter().enumerate() {
                if is_vowel(c) {
                    *cnt.entry(c).or_insert(0) += 1;
                } else {
                    x += 1;
                }

                // 窗口满足 5 元音齐全且辅音 >= k 时收缩左边界
                while x >= k && cnt.len() == 5 {
                    let d = word[l];
                    l += 1;
                    if is_vowel(d) {
                        let count = cnt.entry(d).or_insert(0);
                        *count -= 1;
                        if *count == 0 {
                            cnt.remove(&d);
                        }
                    } else {
                        x -= 1;
                    }
                }
                // 累加左端点在 [0, l-1] 的合法子串数量
                ans += l as i32;
            }
            ans
        }

        let chars: Vec<char> = word.chars().collect();
        // 差分计算恰好含 k 个辅音的子串数
        f(&chars, k) - f(&chars, k + 1)
    }
}
