// clang-format off
// ============================================================================
// 1759. 统计同质子字符串的数目 - 方法二：一次遍历动态计数
//
// 【算法思路】
// 从左到右扫描字符串，用 cnt 维护以当前字符结尾的连续相同字符长度。
// 若 s[i] == s[i - 1]，则 cnt 加 1；否则重置 cnt = 1。
// 以位置 i 结尾的同质子串恰有 cnt 个，每步将 cnt 累加至答案并对 10^9 + 7 取模。
//
// 【图示推演】
// 以 s = 「abbcccaa」 为例：
//   i=0('a'): cnt=1, ans=1
//   i=1('b'): cnt=1, ans=2;  i=2('b'): cnt=2, ans=4
//   i=3('c'): cnt=1, ans=5;  i=4('c'): cnt=2, ans=7;  i=5('c'): cnt=3, ans=10
//   i=6('a'): cnt=1, ans=11; i=7('a'): cnt=2, ans=13
//
// 【复杂度分析】
// 时间复杂度：O(n)，一次线性遍历即可完成统计。
// 空间复杂度：O(1)，仅需常数额外空间。
// ============================================================================
// clang-format on

class Solution {
    private static final int MOD = (int) 1e9 + 7;

    public int countHomogenous(String s) {
        int n = s.length();
        int ans = 1, cnt = 1;
        for (int i = 1; i < n; ++i) {
            // 若与前一字符相同则段长加 1，否则重置为 1
            cnt = s.charAt(i) == s.charAt(i - 1) ? cnt + 1 : 1;
            // 累加当前同质子串数并取模
            ans = (ans + cnt) % MOD;
        }
        return ans;
    }
}