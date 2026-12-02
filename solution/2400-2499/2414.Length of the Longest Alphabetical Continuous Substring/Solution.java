// clang-format off
// ============================================================================
// 2414. 最长的字母序连续子字符串的长度 - 方法一：一次遍历
// 【算法思路】
// 维护以当前字符结尾的最长字母序连续子串长度 cnt，以及全局最大值 ans，初始均设为 1。
// 从下标 1 开始遍历字符串：若当前字符与前一个字符的 ASCII 码差值恰好为 1，则 cnt 加 1 并更新 ans；否则连续段断开，将 cnt 重置为 1。
// 【图示推演】
// 以 s = 「abacaba」 为例：
//   i=0 ('a'): cnt=1, ans=1
//   i=1 ('b'-'a'==1): cnt=2, ans=2
//   i=2 ('a'-'b'!=1): cnt=1, ans=2
//   i=3 ('c'-'a'!=1): cnt=1, ans=2
//   i=4 ('a'-'c'!=1): cnt=1; i=5 ('b'-'a'==1): cnt=2, ans=2 => 返回 2
// 【复杂度分析】
// 时间复杂度：O(n)，单次线性扫描字符串。
// 空间复杂度：O(1)，仅使用常数个整型变量。
// ============================================================================
// clang-format on

class Solution {
    public int longestContinuousSubstring(String s) {
        int ans = 1, cnt = 1;
        for (int i = 1; i < s.length(); ++i) {
            // 相邻字符 ASCII 码相差 1 时递增长度并更新答案
            if (s.charAt(i) - s.charAt(i - 1) == 1) {
                ans = Math.max(ans, ++cnt);
            } else {
                // 不满足连续字母序时重置 cnt = 1
                cnt = 1;
            }
        }
        return ans;
    }
}
