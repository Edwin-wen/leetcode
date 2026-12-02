// clang-format off
// ============================================================================
// 2167. 移除所有载有违禁货物车厢所需的最少时间 - 方法一：前后缀分解（动态规划）
//
// 【算法思路】
// 定义 pre[i] 为清理前 i 节车厢（s[0..i-1]）中所有违禁车厢的最少时间：若当前车厢为 '0' 则无需操作，pre[i+1] = pre[i]；若为 '1'，可在「单独花 2 单位时间移除」与「从左端连续删光前 i+1 节花 i+1 单位时间」中取较小值，即 min(pre[i] + 2, i + 1)。
// 对称地从右向左计算后缀最小时间 suf[i]（清理 s[i..n-1]），最后枚举所有分割点 i in [1, n]，取 pre[i] + suf[i] 的最小值即为答案。
//
// 【图示推演】
// 以 s = 「1100101」 (n = 7) 为例：
//   pre[0..7] = [0, 1, 2, 2, 2, 4, 4, 6]
//   suf[0..7] = [7, 6, 5, 5, 3, 2, 1, 0]
//   枚举 i=1..7 求 pre[i]+suf[i]：
//     i=5: pre[5]+suf[5] = 4 + 2 = 6 | i=6: pre[6]+suf[6] = 4 + 1 = 5 (最小)
//   返回最少时间 5
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为字符串 s 的长度，前后缀递推与枚举各需 O(n)。
// - 空间复杂度：O(n)，用于存储前后缀 DP 数组 pre 和 suf。
// ============================================================================
// clang-format on

class Solution {
    public int minimumTime(String s) {
        int n = s.length();
        int[] pre = new int[n + 1];
        int[] suf = new int[n + 1];
        for (int i = 0; i < n; ++i) {
            // 计算清理前缀 s[0..i] 的最小时间 pre[i+1]
            pre[i + 1] = s.charAt(i) == '0' ? pre[i] : Math.min(pre[i] + 2, i + 1);
        }
        for (int i = n - 1; i >= 0; --i) {
            // 计算清理后缀 s[i..n-1] 的最小时间 suf[i]
            suf[i] = s.charAt(i) == '0' ? suf[i + 1] : Math.min(suf[i + 1] + 2, n - i);
        }
        int ans = Integer.MAX_VALUE;
        for (int i = 1; i <= n; ++i) {
            // 枚举分割点 i，取前后缀最小总时间
            ans = Math.min(ans, pre[i] + suf[i]);
        }
        return ans;
    }
}