// ============================================================================
// 1807. 替换字符串中的括号内容 - 方法一：哈希表 + 模拟
//
// 【算法思路】
// 先将 knowledge 中的所有键值对存入哈希表 d，以便在 O(1) 时间内查询。
// 随后从左到右扫描字符串 s：遇到左括号 '(' 时，向后找到匹配的右括号 ')'，提取中间的键名并在 d 中查找，
// 存在则追加对应值，否则追加 '?'，并将扫描指针跳至右括号处；遇到普通字符则直接追加。
//
// 【图示推演】
// 示例: s = 「(name)is(age)」, knowledge = [[「name」,「bob」]]
//   建表: d = {「name」: 「bob」}
//   扫描 「(name)」 -> 查表命中，追加 「bob」
//   扫描 「is」 -> 普通字符，追加 「is」
//   扫描 「(age)」 -> 查表未命中，追加 「?」
// 最终返回 「bobis?」。
//
// 【复杂度分析】
// 时间复杂度：O(n + L)，其中 n 为 s 的长度，L 为 knowledge 中所有字符串总长度。
// 空间复杂度：O(L)，哈希表存储所有键值对。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn evaluate(s: String, knowledge: Vec<Vec<String>>) -> String {
        let mut d = HashMap::new();
        for e in &knowledge {
            // 将知识库键值对预处理存入哈希表
            d.insert(e[0].as_str(), e[1].as_str());
        }
        let mut ans = String::new();
        let n = s.len();
        let mut i = 0;
        while i < n {
            if s.as_bytes()[i] == b'(' {
                let mut j = i + 1;
                // 向后扫描定位匹配的右括号
                while s.as_bytes()[j] != b')' {
                    j += 1;
                }
                // 查表追加对应值，缺失时追加问号
                ans.push_str(d.get(&s[i + 1..j]).copied().unwrap_or("?"));
                i = j;
            } else {
                ans.push(s.as_bytes()[i] as char);
            }
            i += 1;
        }
        ans
    }
}
