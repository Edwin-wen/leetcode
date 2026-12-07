// clang-format off
// ============================================================================
// 2606. 找到最大开销的子字符串 - 方法一：前缀和 + 维护前缀和的最小值
// 【算法思路】
// 先预处理 26 个小写字母的价值表 d：默认按字母表位置赋值为 1..26，再用 chars 和 vals 覆盖指定字符的价值。
// 子串的开销即对应价值数组的区间和，等于右端点前缀和减去左端点之前的前缀和。
// 遍历字符串 s 累加当前前缀和 tot，同时维护历史最小前缀和 mi（初值为 0 以允许空子串），用 tot - mi 更新最大开销 ans。
// 【图示推演】
// s = 「adaa」, chars = 「d」, vals = [-1000] -> 价值序列 [1, -1000, 1, 1]
//   初始: tot=0, mi=0, ans=0
//   'a'(+1):    tot=1,    ans=max(0, 1-0)=1,       mi=0
//   'd'(-1000): tot=-999, ans=max(1, -999-0)=1,    mi=-999
//   'a'(+1):    tot=-998, ans=max(1, -998+999)=1,  mi=-999
//   'a'(+1):    tot=-997, ans=max(1, -997+999)=2,  mi=-999 -> 返回 2
// 【复杂度分析】
// 时间复杂度：O(n + C)，其中 n 为 s 的长度，C = 26。
// 空间复杂度：O(C)。
// ============================================================================
// clang-format on

class Solution {
    public int maximumCostSubstring(String s, String chars, int[] vals) {
        int[] d = new int[26];
        for (int i = 0; i < d.length; ++i) {
            // 初始化 26 个小写字母默认价值 1..26
            d[i] = i + 1;
        }
        int m = chars.length();
        for (int i = 0; i < m; ++i) {
            // 写入 chars 中指定的字符价值
            d[chars.charAt(i) - 'a'] = vals[i];
        }
        int ans = 0, tot = 0, mi = 0;
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            int v = d[s.charAt(i) - 'a'];
            tot += v;
            // 维护前缀和与历史最小前缀和，更新最大子串开销
            ans = Math.max(ans, tot - mi);
            mi = Math.min(mi, tot);
        }
        return ans;
    }
}