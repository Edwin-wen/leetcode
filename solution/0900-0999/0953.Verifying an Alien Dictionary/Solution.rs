// ============================================================================
// 953. 验证外星语词典 - 方法一：外星字母序映射校验
// 【算法思路】
// 先将外星字母表 order 映射为每个小写字母对应的秩（下标 0~25）。
// 按列（第 i 个字符位置）从左到右扫描所有单词，较短单词在该位视为 -1（最小）。若某列出现前一个单词的字符秩大于当前单词，说明逆序直接返回 false；若某列所有相邻单词均严格递增（valid 为 true），则后续列无需再比较，直接返回 true。
// 【图示推演】
// 例：words = [「word」, 「world」, 「row」]，order = 「world...」
// order 映射：w->0, o->1, r->2, l->3, d->4
// 比较 「word」 与 「world」：前 3 位相同，第 4 位 d(4) > l(3)
// 出现逆序，直接返回 false。
// 【复杂度分析】
// 时间复杂度：O(n * L)，n 为单词数、L 为单词最大长度。空间复杂度：O(1)，仅需长度为 26 的映射表。
//
// 【语言实现说明】
// 本文件采用逐对比较相邻单词的实现：用哈希表记录外星字母序，依次比较相邻两个单词的首个不同字符及长度。
// ============================================================================

use std::collections::HashMap;
impl Solution {
    pub fn is_alien_sorted(words: Vec<String>, order: String) -> bool {
        let n = words.len();
        let mut map = HashMap::new();
        order.as_bytes().iter().enumerate().for_each(|(i, &v)| {
            // 用哈希表记录每个字节对应的外星字母序
            map.insert(v, i);
        });
        for i in 1..n {
            let s1 = words[i - 1].as_bytes();
            let s2 = words[i].as_bytes();
            let mut is_equal = true;
            for i in 0..s1.len().min(s2.len()) {
                // 首个不同字符处前词序大于后词序，返回 false
                if map.get(&s1[i]) > map.get(&s2[i]) {
                    return false;
                }
                if map.get(&s1[i]) < map.get(&s2[i]) {
                    is_equal = false;
                    break;
                }
            }
            // 公共前缀相同但前词更长，返回 false
            if is_equal && s1.len() > s2.len() {
                return false;
            }
        }
        true
    }
}
