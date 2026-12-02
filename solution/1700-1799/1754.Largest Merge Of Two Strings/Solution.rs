// ============================================================================
// 1754. 构造字典序最大的合并字符串 - 方法一：贪心 + 双指针
//
// 【算法思路】
// 每次只能取两个字符串之一的首字符，为使最终合并结果字典序最大，不能只比较当前首字符。
// 当首字符相同时，需要比较剩余后缀 word1[i:] 与 word2[j:] 的字典序，贪心选取字典序更大的那一侧首字符。
// 当其中一个字符串耗尽后，将另一侧剩余后缀直接拼接到结果末尾即可。
//
// 【图示推演】
// 以 word1 = 「cabaa」, word2 = 「bcaaa」 为例：
//   i=0 「cabaa」 > j=0 「bcaaa」 -> 取 'c', merge=「c」
//   i=1 「abaa」  < j=0 「bcaaa」 -> 取 'b', merge=「cb」
//   i=1 「abaa」  < j=1 「caaa」  -> 取 'c', merge=「cbc」
//   i=1 「abaa」  > j=2 「aaa」   -> 取 'a', merge=「cbca」
//   后续依次取 'b','a','a','a','a','a' -> 最终 「cbcabaaaaa」
//
// 【复杂度分析】
// 时间复杂度：O((m + n)^2)，每次比较后缀最坏耗时 O(m + n)。
// 空间复杂度：O(m + n)，用于存储结果及比较时的子串切片（原地比较时为 O(1) 额外空间）。
// ============================================================================

impl Solution {
    pub fn largest_merge(word1: String, word2: String) -> String {
        let word1 = word1.as_bytes();
        let word2 = word2.as_bytes();
        let m = word1.len();
        let n = word2.len();
        let mut ans = String::new();
        let mut i = 0;
        let mut j = 0;
        while i < m && j < n {
            // 按字节切片比较剩余后缀 word1[i..] 与 word2[j..] 的字典序
            if word1[i..] > word2[j..] {
                // 贪心追加较大后缀的首字符并推进对应指针
                ans.push(word1[i] as char);
                i += 1;
            } else {
                ans.push(word2[j] as char);
                j += 1;
            }
        }
        // 将两串剩余未遍历的字节依次追加到结果字符串
        word1[i..].iter().for_each(|c| ans.push(*c as char));
        word2[j..].iter().for_each(|c| ans.push(*c as char));
        ans
    }
}
