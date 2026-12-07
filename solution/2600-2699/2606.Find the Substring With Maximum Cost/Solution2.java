// clang-format off
// ============================================================================
// 2606. 找到最大开销的子字符串 - 方法二：转化为最大子数组和问题
// 【算法思路】
// 先预处理每个小写字母对应的价值，问题即转化为求价值数组的最大子数组和（允许空子数组，故答案下界为 0）。
// 使用 Kadane 算法，用 f 表示以当前字符结尾的最大子串开销：若前一段开销 f < 0 则舍弃并从 0 重新累加，即 f = max(f, 0) + v，
// 每步用 f 更新全局最大值 ans。
// 【图示推演】
// s = 「adaa」, 价值序列 [1, -1000, 1, 1]：
//   'a'(+1):    f = max(0,0)+1 = 1,       ans = 1
//   'd'(-1000): f = max(1,0)-1000 = -999, ans = 1
//   'a'(+1):    f = max(-999,0)+1 = 1,    ans = 1
//   'a'(+1):    f = max(1,0)+1 = 2,       ans = 2 -> 返回 2
// 【复杂度分析】
// 时间复杂度：O(n + C)，其中 n 为 s 的长度，C = 26。
// 空间复杂度：O(C)。
// ============================================================================
// clang-format on

class Solution {
    public int maximumCostSubstring(String s, String chars, int[] vals) {
        int[] d = new int[26];
        for (int i = 0; i < d.length; ++i) {
            // 初始化字母默认价值并覆盖特殊字符价值
            d[i] = i + 1;
        }
        int m = chars.length();
        for (int i = 0; i < m; ++i) {
            d[chars.charAt(i) - 'a'] = vals[i];
        }
        int ans = 0, f = 0;
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            int v = d[s.charAt(i) - 'a'];
            // Kadane 转移计算以当前字符结尾的最大子串开销
            f = Math.max(f, 0) + v;
            // 同步维护全局最大开销
            ans = Math.max(ans, f);
        }
        return ans;
    }
}