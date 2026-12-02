// clang-format off
// ============================================================================
// 1737. 满足三条件之一需改变的最少字符数 - 方法一：频次统计 + 枚举分界字母
//
// 【算法思路】
// 先统计字符串 a 和 b 中 26 个小写字母的频次 cnt1、cnt2，再分别枚举三种条件的最小修改代价：
// 1. 条件三（全变为同一字母）：枚举目标字母 i (0..25)，两串中非 i 的字符都需要修改，代价为 m + n - cnt1[i] - cnt2[i]。
// 2. 条件一（a 严格小于 b）：枚举分界字母 i (1..25)，令 a 中所有字符 < i、b 中所有字符 >= i，需修改 a 中 >= i 的字符与 b 中 < i 的字符。
// 3. 条件二（b 严格小于 a）：与条件一对称，交换 cnt1 与 cnt2 枚举即可。
//
// 【图示推演】
// 例：a = 「aba」(m=3), b = 「caa」(n=3)
//   cnt1 = {a:2, b:1}, cnt2 = {a:2, c:1}
//   条件三：目标 'a' -> 代价 3+3-2-2 = 2
//   条件一 (a < b)：分界 i='c'(2) -> a中>=c有0个，b中<c有2个('a','a') -> 代价 2
//   条件二 (b < a)：最小代价 3
//   取三者最小值 -> 返回 2
//
// 【复杂度分析】
// - 时间复杂度：O(m + n + C^2)（若配合前缀和可优化为 O(m + n + C)），其中 C = 26。
// - 空间复杂度：O(C)，用于存储长度为 26 的字母频次数组。
// ============================================================================
// clang-format on

class Solution {
    private int ans;

    public int minCharacters(String a, String b) {
        int m = a.length(), n = b.length();
        int[] cnt1 = new int[26];
        int[] cnt2 = new int[26];
        for (int i = 0; i < m; ++i) {
            ++cnt1[a.charAt(i) - 'a'];
        }
        for (int i = 0; i < n; ++i) {
            ++cnt2[b.charAt(i) - 'a'];
        }
        ans = m + n;
        for (int i = 0; i < 26; ++i) {
            // 条件三：枚举将两串全改为同一字母 i 的修改次数
            ans = Math.min(ans, m + n - cnt1[i] - cnt2[i]);
        }
        // 对称计算 a < b 与 b < a 两种情况
        f(cnt1, cnt2);
        f(cnt2, cnt1);
        return ans;
    }

    private void f(int[] cnt1, int[] cnt2) {
        // 枚举分界字母 i，累加 cnt1 中 >= i 与 cnt2 中 < i 的字符数
        for (int i = 1; i < 26; ++i) {
            int t = 0;
            for (int j = i; j < 26; ++j) {
                t += cnt1[j];
            }
            for (int j = 0; j < i; ++j) {
                t += cnt2[j];
            }
            ans = Math.min(ans, t);
        }
    }
}