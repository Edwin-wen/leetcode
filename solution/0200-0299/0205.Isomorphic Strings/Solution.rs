// ============================================================================
// 205. 同构字符串 - 方法一：双哈希表（双向映射校验）
//
// 【算法思路】
// 同构要求字符串 s 与 t 之间存在双射（一一对应）：相同字符必须映射到同一字符，且不同字符不能映射到同一字符。
// 仅校验 s -> t 的单向映射会漏判「ab」与「aa」这类多对一冲突，因此需要同时维护 d1 (s -> t) 和 d2 (t -> s) 两张映射表。
// 同步遍历 s[i] 和 t[i]：若任一方向的已有映射与当前字符对冲突则返回 false，否则双向写入映射。
//
// 【图示推演】
// 例1：s = 「egg」, t = 「add」
//   i=0: (e, a) -> d1[e]=a, d2[a]=e
//   i=1: (g, d) -> d1[g]=d, d2[d]=g
//   i=2: (g, d) -> d1[g]==d 且 d2[d]==g，一致，返回 true
// 例2：s = 「ab」, t = 「aa」 -> i=1 时 d2[a]=a != b，冲突返回 false
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串长度，单次线性遍历。
// 空间复杂度：O(|Σ|)，字符集大小不超过 ASCII 字符数。
//
// 【语言实现说明】
// Rust 版本通过调用两次单向映射校验函数 help(s, t) && help(t, s) 等价实现双射判定。
// ============================================================================

use std::collections::HashMap;
impl Solution {
    fn help(s: &[u8], t: &[u8]) -> bool {
        // 单向映射表检查首个切片中的每个字符是否只映射到唯一的另一侧字符
        let mut map = HashMap::new();
        for i in 0..s.len() {
            if map.contains_key(&s[i]) {
                // 已存在映射但目标字符不匹配，冲突返回 false
                if map.get(&s[i]).unwrap() != &t[i] {
                    return false;
                }
            } else {
                map.insert(s[i], t[i]);
            }
        }
        true
    }

    pub fn is_isomorphic(s: String, t: String) -> bool {
        let (s, t) = (s.as_bytes(), t.as_bytes());
        // 正反两个方向均满足单向函数，合起来即为严格双射
        Self::help(s, t) && Self::help(t, s)
    }
}
