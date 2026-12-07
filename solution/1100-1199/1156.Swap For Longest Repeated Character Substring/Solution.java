// clang-format off
// ============================================================================
// 1156. 单字符重复子串的最大长度 - 方法一：双指针
// 【题目描述】
// 如果字符串中的所有字符都相同，那么这个字符串是单字符重复的字符串。
//
// 给你一个字符串 text，你只能交换其中两个字符一次或者什么都不做，然后得到一些单字符重复的子串。返回其中最长的子串的长度。
//
// 示例 1：
//
// 输入：text = "ababa"
// 输出：3
//
// 示例 2：
//
// 输入：text = "aaabaaa"
// 输出：6
//
// 示例 3：
//
// 输入：text = "aaabbaaa"
// 输出：4
//
// 示例 4：
//
// 输入：text = "aaaaa"
// 输出：5
//
// 示例 5：
//
// 输入：text = "abcdef"
// 输出：1
//
// 提示：
//
// - 1 <= text.length <= 20000
//
// - text 仅由小写英文字母组成。
//
// 【算法思路】
// 先统计每个字符在 text 中的全局出现次数 cnt。用双指针切出每段连续相同字符 [i, j-1]（长度 l），再跳过单个不同字符 text[j]，向右延伸同字符段 [j+1, k-1]（长度 r）。
// 至多交换一次时，可将两段拼起或向单段末尾换入一个远处的相同字符，因此候选长度为 min(l + r + 1, cnt[text[i]])，随后令 i = j 继续枚举。
// 【图示推演】
// 以 text = 「aaabaaa」为例，cnt['a'] = 6：
//   i=0: [0..2] 为 aaa (l=3)，跳过 text[3]='b'，[4..6] 为 aaa (r=3)
//   候选长度 = min(3 + 3 + 1, cnt['a']) = min(7, 6) = 6
//   取所有段的最大值 -> 返回 6。
// 【复杂度分析】
// 时间复杂度：O(n)，每个字符最多被指针扫描两次；空间复杂度：O(C)，字符集大小 C = 26。
// ============================================================================
// clang-format on

class Solution {
    public int maxRepOpt1(String text) {
        int[] cnt = new int[26];
        int n = text.length();
        for (int i = 0; i < n; ++i) {
            // 统计每个小写字母在 text 中的总次数
            ++cnt[text.charAt(i) - 'a'];
        }
        int ans = 0, i = 0;
        while (i < n) {
            int j = i;
            // 找到第一段连续相同字符的右边界 j
            while (j < n && text.charAt(j) == text.charAt(i)) {
                ++j;
            }
            int l = j - i;
            int k = j + 1;
            // 跳过下标 j 的不同字符，找第二段连续相同字符的右边界 k
            while (k < n && text.charAt(k) == text.charAt(i)) {
                ++k;
            }
            int r = k - j - 1;
            // 更新答案：不超过全局总数的 l+r+1
            ans = Math.max(ans, Math.min(l + r + 1, cnt[text.charAt(i) - 'a']));
            i = j;
        }
        return ans;
    }
}