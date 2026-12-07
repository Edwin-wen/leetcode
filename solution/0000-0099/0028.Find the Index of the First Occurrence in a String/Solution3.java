// clang-format off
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
// clang-format on

class Solution {
    public int strStr(String haystack, String needle) {
        int n = haystack.length(), m = needle.length();
        int[] nxt = new int[m];
        // 计算模式串的前缀函数 nxt，记录各前缀的最长真前后缀
        for (int i = 1, j = 0; i < m; ++i) {
            // 当前字符失配时，通过 nxt[j - 1] 缩短已匹配前缀
            while (j > 0 && needle.charAt(i) != needle.charAt(j)) {
                j = nxt[j - 1];
            }
            if (needle.charAt(i) == needle.charAt(j)) {
                ++j;
            }
            nxt[i] = j;
        }
        // 扫描文本串，借助 nxt 复用此前已经匹配成功的前缀信息
        for (int i = 0, j = 0; i < n; ++i) {
            // 失配回退模式串指针 j
            while (j > 0 && haystack.charAt(i) != needle.charAt(j)) {
                j = nxt[j - 1];
            }
            if (haystack.charAt(i) == needle.charAt(j)) {
                ++j;
            }
            // j 到达模式串末尾，返回本次匹配的起始下标
            if (j == m) {
                return i - m + 1;
            }
        }
        return -1;
    }
}
