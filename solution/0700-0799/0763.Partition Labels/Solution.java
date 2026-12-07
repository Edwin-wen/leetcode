// clang-format off
// ============================================================================
// 763. 划分字母区间 - 方法一：贪心
// 【题目描述】
// 给你一个字符串 s 。我们要把这个字符串划分为尽可能多的片段，同一字母最多出现在一个片段中。例如，字符串 "ababcc" 能够被分为 ["abab", "cc"]，但类似 ["aba", "bcc"] 或 ["ab", "ab", "cc"] 的划分是非法的。
//
// 注意，划分结果需要满足：将所有划分结果按顺序连接，得到的字符串仍然是 s 。
//
// 返回一个表示每个字符串片段的长度的列表。
//
// 示例 1：
//
// 输入：s = "ababcbacadefegdehijhklij"
// 输出：[9,7,8]
// 解释：
// 划分结果为 "ababcbaca"、"defegde"、"hijhklij" 。
// 每个字母最多出现在一个片段中。
// 像 "ababcbacadefegde", "hijhklij" 这样的划分是错误的，因为划分的片段数较少。
//
// 示例 2：
//
// 输入：s = "eccbbbbdec"
// 输出：[10]
//
// 提示：
//
// - 1 <= s.length <= 500
//
// - s 仅由小写英文字母组成
//
// 【算法思路】
// 同一字母只能出现在同一个片段中，这意味着一旦某个字母 c 进入当前片段，当前片段的右边界至少必须延伸到 c 在字符串中最后一次出现的位置 last[c]。
// 先遍历一遍字符串记录每个小写字母的最后出现下标 last[c]。再从左到右扫描字符串，维护当前片段起点 j 和必须覆盖到的最右边界 mx = max(mx, last[s[i]])；当扫描指针 i 恰好到达 mx 时，说明 [j, i] 内所有字母都不会再在右侧出现，立即切分并记录长度 i - j + 1，令 j = i + 1。
// 【图示推演】
// 以 s = 「ababcbacadefegde」 为例：
//   last[a]=8, last[b]=5, last[c]=7, last[d]=14, last[e]=15, last[f]=11, last[g]=13
//   i=0..8: mx 不断更新至 8，在 i=8 时 mx==i -> 切分第一段 「ababcbaca」，长度 9
//   i=9..15: j=9, mx 更新至 15，在 i=15 时 mx==i -> 切分第二段 「defegde」，长度 7。
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 s 的长度，共线性遍历两次。
// 空间复杂度：O(|Σ|)，其中 |Σ| = 26 为小写字母表大小，用于存储 last 数组。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] last = new int[26];
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            // 记录每个字符最后一次出现的索引
            last[s.charAt(i) - 'a'] = i;
        }
        List<Integer> ans = new ArrayList<>();
        int mx = 0, j = 0;
        for (int i = 0; i < n; ++i) {
            // 更新当前片段需要覆盖的最远右边界
            mx = Math.max(mx, last[s.charAt(i) - 'a']);
            // 当前下标到达最远右边界，完成一次贪心划分
            if (mx == i) {
                ans.add(i - j + 1);
                j = i + 1;
            }
        }
        return ans;
    }
}