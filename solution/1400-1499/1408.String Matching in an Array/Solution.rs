// ============================================================================
// 1408. 数组中的字符串匹配 - 方法一：暴力枚举
// 【算法思路】
// 由于 words 长度不超过 100 且单个单词长度不超过 30，直接双重循环枚举所有有序对 (i, j)（i != j）。
// 判断 words[i] 是否为 words[j] 的子串；一旦命中即加入答案并跳出内层循环，避免重复添加。
// 【图示推演】
// 以 words = [「mass」, 「as」, 「hero」, 「superhero」] 为例：
// i=0 (「mass」)：不是其余任一词的子串 -> 跳过
// i=1 (「as」)  ：是 「mass」 的子串 -> 加入答案，break
// i=2 (「hero」)：是 「superhero」 的子串 -> 加入答案，break
// 最终返回 [「as」, 「hero」]
// 【复杂度分析】
// 时间复杂度：O(n^2 * L^2)，n 为单词数，L 为最大单词长度；空间复杂度：O(1)（不含返回值）。
// ============================================================================

impl Solution {
    pub fn string_matching(words: Vec<String>) -> Vec<String> {
        let mut ans = Vec::new();
        let n = words.len();
        for i in 0..n {
            for j in 0..n {
                // 判断 words[i] 是否为其他单词 words[j] 的子串
                if i != j && words[j].contains(&words[i]) {
                    ans.push(words[i].clone());
                    // 命中后立即跳出内层循环避免重复添加
                    break;
                }
            }
        }
        ans
    }
}
