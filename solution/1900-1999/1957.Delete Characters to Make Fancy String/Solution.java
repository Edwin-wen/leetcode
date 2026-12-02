// clang-format off
// ============================================================================
// 1957. 删除字符使字符串变好 - 方法一：一次遍历模拟
//
// 【算法思路】
// 好字符串不能包含三个连续相同的字符，因此每段连续相同字符最多保留前两个。
// 从左到右遍历字符串 s：若当前下标 i < 2，或者 s[i] 与前两个字符 s[i - 1]、s[i - 2] 不全相同，则将其加入结果字符串 ans，否则跳过删除。
//
// 【图示推演】
// 以 s = 「leeetcode」 为例：
//   i=0('l'), i=1('e'), i=2('e') → 均保留，ans = 「lee」
//   i=3('e')：s[3]==s[2]==s[1]=='e' → 跳过删除
//   后续 「tcode」 均不构成三连相同 → 最终 ans = 「leetcode」。
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历字符串 s。
// 空间复杂度：O(1)，不计返回值所占用的 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    public String makeFancyString(String s) {
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            // 当前字符与前两个字符不全相同时保留
            if (i < 2 || c != s.charAt(i - 1) || c != s.charAt(i - 2)) {
                // 追加到 StringBuilder 结果中
                ans.append(c);
            }
        }
        return ans.toString();
    }
}