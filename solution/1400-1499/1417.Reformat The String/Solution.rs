// ============================================================================
// 1417. 重新格式化字符串 - 方法一：模拟
// 【算法思路】
// 将字符串 s 中的字母与数字分别收集到两个序列 a 和 b 中；若两者长度之差大于 1，则不可能交替排列，直接返回空串。
// 令较长的一类排在前面（下标 0, 2, 4, ...），将两类字符两两交错拼接；若一类比另一类多 1 个字符，最后把多余的那个字符追加到末尾即可。
// 【图示推演】
// 以 s = 「ab123」 为例：
// 分离得字母 「ab」(长 2)、数字 「123」(长 3)，差值为 1 <= 1
// 较长的数字在前，两两交错：「1a」 + 「2b」
// 追加多余数字 「3」 -> 返回 「1a2b3」
// 【复杂度分析】
// 时间复杂度：O(n)，单次分离与单次拼接；空间复杂度：O(n)。
// ============================================================================

impl Solution {
    pub fn reformat(s: String) -> String {
        let mut a: Vec<char> = Vec::new();
        let mut b: Vec<char> = Vec::new();

        for c in s.chars() {
            if c.is_ascii_lowercase() {
                a.push(c);
            } else if c.is_ascii_digit() {
                b.push(c);
            }
        }

        // 两类字符数量差超过 1 时无法交错排列
        if (a.len() as i32 - b.len() as i32).abs() > 1 {
            return String::new();
        }

        // 确保 a 为较长（或等长）的一类字符
        if a.len() < b.len() {
            std::mem::swap(&mut a, &mut b);
        }

        let mut ans = String::new();

        for i in 0..b.len() {
            // 两两交错追加字符，多余字符在循环后补齐
            ans.push(a[i]);
            ans.push(b[i]);
        }

        if a.len() > b.len() {
            ans.push(a[a.len() - 1]);
        }

        ans
    }
}
