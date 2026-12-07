// ============================================================================
// 1807. 替换字符串中的括号内容 - 方法一：哈希表 + 模拟
//
// 【题目描述】
// 给你一个字符串 s ，它包含一些括号对，每个括号中包含一个 非空 的键。
//
// - 比方说，字符串 "(name)is(age)yearsold" 中，有 两个 括号对，分别包含键 "name" 和 "age" 。
//
// 你知道许多键对应的值，这些关系由二维字符串数组 knowledge 表示，其中 knowledge[i] = [key_i, value_i] ，表示键 key_i 对应的值为 value_i_ 。
//
// 你需要替换 所有 的括号对。当你替换一个括号对，且它包含的键为 key_i 时，你需要：
//
// - 将 key_i 和括号用对应的值 value_i 替换。
//
// - 如果从 knowledge 中无法得知某个键对应的值，你需要将 key_i 和括号用问号 "?" 替换（不需要引号）。
//
// knowledge 中每个键最多只会出现一次。s 中不会有嵌套的括号。
//
// 请你返回替换 所有 括号对后的结果字符串。
//
// 示例 1：
//
// 输入：s = "(name)is(age)yearsold", knowledge = [["name","bob"],["age","two"]]
// 输出："bobistwoyearsold"
// 解释：
// 键 "name" 对应的值为 "bob" ，所以将 "(name)" 替换为 "bob" 。
// 键 "age" 对应的值为 "two" ，所以将 "(age)" 替换为 "two" 。
//
// 示例 2：
//
// 输入：s = "hi(name)", knowledge = [["a","b"]]
// 输出："hi?"
// 解释：由于不知道键 "name" 对应的值，所以用 "?" 替换 "(name)" 。
//
// 示例 3：
//
// 输入：s = "(a)(a)(a)aaa", knowledge = [["a","yes"]]
// 输出："yesyesyesaaa"
// 解释：相同的键在 s 中可能会出现多次。
// 键 "a" 对应的值为 "yes" ，所以将所有的 "(a)" 替换为 "yes" 。
// 注意，不在括号里的 "a" 不需要被替换。
//
// 提示：
//
// - 1 <= s.length <= 10^5
//
// - 0 <= knowledge.length <= 10^5
//
// - knowledge[i].length == 2
//
// - 1 <= key_i.length, value_i.length <= 10
//
// - s 只包含小写英文字母和圆括号 '(' 和 ')' 。
//
// - s 中每一个左圆括号 '(' 都有对应的右圆括号 ')' 。
//
// - s 中每对括号内的键都不会为空。
//
// - s 中不会有嵌套括号对。
//
// - key_i 和 value_i 只包含小写英文字母。
//
// - knowledge 中的 key_i 不会重复。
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
