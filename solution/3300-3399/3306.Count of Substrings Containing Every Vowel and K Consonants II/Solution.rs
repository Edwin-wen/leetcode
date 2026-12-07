// ============================================================================
// 3306. 元音辅音字符串计数 II - 方法一：问题转换 + 滑动窗口
// 【算法思路】
// 本题与 3305 题意相同，但 word 长度可达 2*10^5，答案可能超过 32 位整数范围，需使用 64 位整数存储计数。
// 同样将「恰好 k 个辅音」转化为 f(k) - f(k + 1)，其中 f(k) 用滑动窗口统计 5 种元音齐全且至少含 k 个辅音的子串数，线性时间完成。
// 【图示推演】
// f(k): 含 5 元音且辅音 >= k 的子串数
// 对每个右端点 r，收缩左边界 l 至恰好不满足条件，则 [0, l-1] 均合法，ans += l
// 最终答案 = f(k) - f(k + 1) (使用 64 位整数防溢出)
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n = len(word)。
// 空间复杂度：O(1)，哈希表大小不超过 5。
// ============================================================================

impl Solution {
    pub fn count_of_substrings(word: String, k: i32) -> i64 {
        fn f(word: &Vec<char>, k: i32) -> i64 {
            let mut ans = 0_i64;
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

                // 窗口满足条件时右移左边界 l 直至不满足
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
                // 使用 i64 累加合法子串数防溢出
                ans += l as i64;
            }
            ans
        }

        let chars: Vec<char> = word.chars().collect();
        // 差分返回恰好 k 个辅音的子串数
        f(&chars, k) - f(&chars, k + 1)
    }
}
