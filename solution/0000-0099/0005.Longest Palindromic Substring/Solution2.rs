// ============================================================================
// 5. 最长回文子串 - 枚举区间与长度剪枝
//
// 【题目描述】
// 给你一个字符串 s，找到 s 中最长的 回文 子串。
//
// 示例 1：
//
// 输入：s = "babad"
// 输出："bab"
// 解释："aba" 同样是符合题意的答案。
//
// 示例 2：
//
// 输入：s = "cbbd"
// 输出："bb"
//
// 提示：
//
// - 1 <= s.length <= 1000
//
// - s 仅由数字和英文字母组成
//
// 【算法思路】
// 外层枚举左端点 i，内层从大到小枚举右端点 j，并检查子串 s[i..=j] 是否为回文串。
// 由于内层按长度递减枚举，一旦当前区间长度 j - i + 1 小于已知最长回文长度 ans.len()，即可提前 break 剪枝跳过剩余更短的右端点。
// 辅助函数 is_palindrome 使用双端迭代器从子串首尾同时向中间推进验证回文性。
//
// 【图示推演】
// 示例：s = 「babad」, 初始 ans = 「b」(len=1)
// i=0: j=4(「babad」否) -> j=3(「baba」否) -> j=2(「bab」是) -> ans=「bab」(len=3), j=1 时 len=2 < 3 剪枝
// i=1: j=4(「abad」否) -> j=3(「aba」是, len=3) -> j=2 时 len=2 < 3 剪枝
// 最终返回 「bab」
//
// 【复杂度分析】
// - 时间复杂度：O(n^3)，最坏情况下枚举 O(n^2) 个子串，每次双端检验耗时 O(n)。
// - 空间复杂度：O(1)，仅使用常量级辅助变量。
// ============================================================================

impl Solution {
    // 双端迭代器从首尾同步向中间扫描判断子串是否回文
    pub fn is_palindrome(s: &str) -> bool {
        let mut chars = s.chars();
        while let (Some(c1), Some(c2)) = (chars.next(), chars.next_back()) {
            if c1 != c2 {
                return false;
            }
        }
        true
    }

    pub fn longest_palindrome(s: String) -> String {
        let size = s.len();
        let mut ans = &s[..1];
        // 枚举左端点并倒序枚举右端点，优先检查更长的区间
        for i in 0..size - 1 {
            for j in (i + 1..size).rev() {
                // 长度剪枝：若当前区间已短于已知最优解，提前结束内层枚举
                if ans.len() > j - i + 1 {
                    break;
                }
                // 验证 s[i..=j] 为回文后更新当前最优切片
                if Solution::is_palindrome(&s[i..=j]) {
                    ans = &s[i..=j];
                }
            }
        }
        return ans.to_string();
    }
}
