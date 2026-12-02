// ============================================================================
// 1880. 检查某单词是否等于两单词之和 - 方法一：字符串转数字
//
// 【算法思路】
// 将每个字母 c 映射为数字 c - 'a'，按十进制权值从左到右累加 ans = ans * 10 + (c - 'a') 即可得到单词对应的整数值。
// 分别求出三个单词的数值，判断 f(firstWord) + f(secondWord) == f(targetWord) 即可。
//
// 【图示推演】
// 示例: firstWord=「acb」, secondWord=「cba」, targetWord=「cdb」
// 「acb」 -> 0*100 + 2*10 + 1 = 21
// 「cba」 -> 2*100 + 1*10 + 0 = 210
// 「cdb」 -> 2*100 + 3*10 + 1 = 231, 21 + 210 == 231 -> true
//
// 【复杂度分析】
// 时间复杂度：O(L)，空间复杂度：O(1)，其中 L 为三个字符串的总长度。
// ============================================================================

impl Solution {
    pub fn is_sum_equal(first_word: String, second_word: String, target_word: String) -> bool {
        fn f(s: &str) -> i64 {
            let mut ans = 0;
            let a = 'a' as i64;
            for c in s.chars() {
                let x = c as i64 - a;
                // 将字母差值按十进制累加为整数
                ans = ans * 10 + x;
            }
            ans
        }
        // 判断两单词数值之和是否等于目标单词
        f(&first_word) + f(&second_word) == f(&target_word)
    }
}
