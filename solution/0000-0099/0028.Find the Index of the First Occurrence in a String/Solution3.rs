// ============================================================================
// 28. 找出字符串中第一个匹配项的下标 - 方法三：KMP 算法
//
// 【题目描述】
// 给你两个字符串 haystack 和 needle ，请你在 haystack 字符串中找出 needle 字符串的第一个匹配项的下标（下标从 0 开始）。如果 needle 不是 haystack 的一部分，则返回 -1 。
//
// 示例 1：
//
// 输入：haystack = "sadbutsad", needle = "sad"
// 输出：0
// 解释："sad" 在下标 0 和 6 处匹配。
// 第一个匹配项的下标是 0 ，所以返回 0 。
//
// 示例 2：
//
// 输入：haystack = "leetcode", needle = "leeto"
// 输出：-1
// 解释："leeto" 没有在 "leetcode" 中出现，所以返回 -1 。
//
// 提示：
//
// - 1 <= haystack.length, needle.length <= 10^4
//
// - haystack 和 needle 仅由小写英文字符组成
//
// 【算法思路】
// 先对模式串 needle 构建前缀函数 nxt：nxt[i] 表示子串 needle[0..i] 的最长相等真前后缀长度。
// 随后在文本串 haystack 上匹配：若当前字符匹配成功则双指针同进；若失配且 j > 0，则令 j 回退到 nxt[j - 1] 继续尝试。
// 因为已匹配的前缀部分可以由自身最长前后缀直接对齐，文本串指针 i 永不回退；当 j == m 时返回起始位置 i - m + 1。
//
// 【图示推演】
// needle = 「issip」 -> nxt = [0, 0, 0, 1, 0]
// haystack = 「mississippi」:
//   i=1..4 「issi」 匹配到 j=4, 遇 haystack[5]=「s」 != 「p」 失配
//   查 nxt[3] = 1 -> j 直接跳回 1 (保留已匹配的「i」继续比对)
//   ... 匹配至 j == 5 时返回 i - 5 + 1 = 4
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，前缀函数预处理 O(m)，文本串扫描过程中 j 总增量与总回退量均不超过 n。
// 空间复杂度：O(m)，用于存储模式串的前缀函数数组 nxt。
// ============================================================================

impl Solution {
    pub fn str_str(haystack: String, needle: String) -> i32 {
        let haystack = haystack.as_bytes();
        let needle = needle.as_bytes();
        let n = haystack.len();
        let m = needle.len();
        let mut nxt = vec![0; m];
        let mut j = 0;
        // 预处理字节切片的前缀函数 nxt
        for i in 1..m {
            // 失配回退 j 至 nxt[j - 1]，保证摊还 O(1)
            while j > 0 && needle[i] != needle[j] {
                j = nxt[j - 1];
            }
            if needle[i] == needle[j] {
                j += 1;
            }
            nxt[i] = j;
        }
        j = 0;
        // 单遍扫描文本串字节数组，i 不回退
        for i in 0..n {
            // 当前字节不匹配时沿前缀函数快速转移状态
            while j > 0 && haystack[i] != needle[j] {
                j = nxt[j - 1];
            }
            if haystack[i] == needle[j] {
                j += 1;
            }
            // 完全匹配模式串后计算并返回起始索引
            if j == m {
                return (i + 1 - m) as i32;
            }
        }
        -1
    }
}
