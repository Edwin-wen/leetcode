// ============================================================================
// 1071. 字符串的最大公因子 - 方法二：数学定理（拼接判别 + GCD）
//
// 【题目描述】
// 对于字符串 s 和 t，只有在 s = t + t + t + ... + t + t（t 自身连接 1 次或多次）时，我们才认定 “t 能除尽 s”。
//
// 给定两个字符串 str1 和 str2 。返回 最长字符串 x，要求满足 x 能除尽 str1 且 x 能除尽 str2 。
//
// 示例 1：
//
// 输入：str1 = "ABCABC", str2 = "ABC"
//
// 输出："ABC"
//
// 示例 2：
//
// 输入：str1 = "ABABAB", str2 = "ABAB"
//
// 输出："AB"
//
// 示例 3：
//
// 输入：str1 = "LEET", str2 = "CODE"
//
// 输出：""
//
// 示例 4：
//
// 输入：str1 = "AAAAAB", str2 = "AAA"
//
// 输出：""
//
// 提示：
//
// - 1 <= str1.length, str2.length <= 1000
//
// - str1 和 str2 由大写英文字母组成
//
// 【算法思路】
// 如果 str1 和 str2 存在公因子串 x，那么 str1 = a * x 且 str2 = b * x，必然满足 str1 + str2 == str2 + str1；反之若拼接后不相等，则一定不存在任何公因子，直接返回空串。
// 当存在公因子时，最长公因子串的长度恰好等于两串长度的最大公约数 gcd(len(str1), len(str2))，直接截取 str1 的该长度前缀即可。
//
// 【图示推演】
// str1 = 「ABCABC」(长 6), str2 = 「ABC」(长 3)
// str1 + str2 = 「ABCABCABC」 == str2 + str1 = 「ABCABCABC」 (满足条件)
// gcd(6, 3) = 3 -> 截取 str1[0..3) = 「ABC」
// 若 str1=「LEET」, str2=「CODE」: 「LEETCODE」 != 「CODELEET」 -> 直接返回 「」
//
// 【复杂度分析】
// 时间复杂度：O(m + n)，拼接比较与截取均为线性时间，求 gcd 为 O(log(m+n))；空间复杂度：O(m + n)。
// ============================================================================

impl Solution {
    pub fn gcd_of_strings(str1: String, str2: String) -> String {
        // 判断正反拼接是否相同，不同则说明没有公共基串
        if str1.clone() + &str2 != str2.clone() + &str1 {
            return String::from("");
        }
        // 欧几里得递归求最大公约数
        fn gcd(a: usize, b: usize) -> usize {
            if b == 0 {
                return a;
            }
            gcd(b, a % b)
        }

        let (m, n) = (str1.len().max(str2.len()), str1.len().min(str2.len()));
        // 截取 str1 前 gcd(m, n) 个字符作为最大公因子
        str1[..gcd(m, n)].to_string()
    }
}
