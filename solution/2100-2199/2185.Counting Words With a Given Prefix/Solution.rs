// ============================================================================
// 2185. 统计包含给定前缀的字符串 - 方法一：一次遍历
// 【算法思路】
// 直接遍历字符串数组 words 中的每个单词 w，判断 w 是否以 pref 作为前缀。
// 若满足前缀匹配条件则将计数器 ans 加 1，遍历结束后返回 ans。
// 【图示推演】
// 以 words = [「pay」, 「attention」, 「practice」, 「attend」], pref = 「at」 为例：
// w = 「pay」       -> 不以 「at」 开头 -> ans = 0
// w = 「attention」 -> 以 「at」 开头   -> ans = 1
// w = 「practice」  -> 不以 「at」 开头 -> ans = 1
// w = 「attend」    -> 以 「at」 开头   -> ans = 2
// 【复杂度分析】
// 时间复杂度：O(n * m)，其中 n 为 words 长度，m 为 pref 长度。
// 空间复杂度：O(1)。
// ============================================================================

impl Solution {
    pub fn prefix_count(words: Vec<String>, pref: String) -> i32 {
        // 过滤出以 pref 为前缀的单词并统计数量
        words.iter().filter(|s| s.starts_with(&pref)).count() as i32
    }
}
