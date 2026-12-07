// clang-format off
// ============================================================================
// 3144. 分割字符频率相等的最少子字符串 - 方法五：动态规划（优化）
//
// 【算法思路】
// 在方法四后缀 DP 基础上，省去 freq 哈希表，仅维护字符频次数组 cnt、不同字符种类数 k 与最大频次 m。
// 倒序枚举起点 i 并向右扩展右端点 j，若子串长度 j - i + 1 == k * m，则 s[i..j] 为平衡子串，用 1 + f[j+1] 更新 f[i]，最终答案为 f[0]。
//
// 【图示推演】
// 示例：s = 「fabccddg」，f[8] = 0
//   i=7: j=7 (「g」) len=1==1*1 -> f[7] = 1
//   i=3: j=6 (「ccdd」) len=4==2*2 -> f[3] = 1 + f[7] = 2
//   i=0: j=2 (「fab」) len=3==3*1 -> f[0] = 1 + f[3] = 3
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，双重循环，单步 O(1) 判定平衡。
// 空间复杂度：O(n + |Σ|)，一维 DP 数组与固定大小计数数组。
// ============================================================================
// clang-format on

class Solution {
    public int minimumSubstringsInPartition(String s) {
        int n = s.length();
        char[] cs = s.toCharArray();
        int[] f = new int[n + 1];
        // 倒序枚举起点 i，利用后缀 DP 避免递归
        for (int i = n - 1; i >= 0; --i) {
            int[] cnt = new int[26];
            int ans = n - i;
            int k = 0, m = 0;
            for (int j = i; j < n; ++j) {
                // 维护子串内字符种类数 k 与最大频次 m
                k += ++cnt[cs[j] - 'a'] == 1 ? 1 : 0;
                m = Math.max(m, cnt[cs[j] - 'a']);
                // 长度等于 k * m 时 s[i..j] 平衡，更新 ans
                if (j - i + 1 == k * m) {
                    ans = Math.min(ans, 1 + f[j + 1]);
                }
            }
            f[i] = ans;
        }
        return f[0];
    }
}
