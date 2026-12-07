// ============================================================================
// 2828. 判别首字母缩略词 - 方法二：模拟（空间优化）
//
// 【算法思路】
// 无需构造新字符串：先检查 words 的长度是否等于 s 的长度，不等则直接返回 false。
// 再按下标 i 逐一比对 words[i] 的首字符与 s[i]，一旦不匹配立即提前返回 false。
//
// 【图示推演】
// 以 words = [「an」, 「apple」], s = 「a」 为例：
//   len(words) = 2 != len(s) = 1 -> 直接返回 false
// 以 words = [「alice」, 「bob」], s = 「ab」 为例：
//   i=0: 'a' == 'a'，i=1: 'b' == 'b' -> 全部匹配返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为 words 的长度。
// 空间复杂度：O(1)，仅使用常数额外空间。
// ============================================================================

impl Solution {
    pub fn is_acronym(words: Vec<String>, s: String) -> bool {
        // 长度不等直接返回 false
        if words.len() != s.len() {
            return false;
        }
        for (i, w) in words.iter().enumerate() {
            // 逐位比对第 i 个单词首字符与 s 的第 i 个字符
            if w.chars().next().unwrap_or_default() != s.chars().nth(i).unwrap_or_default() {
                return false;
            }
        }
        true
    }
}
