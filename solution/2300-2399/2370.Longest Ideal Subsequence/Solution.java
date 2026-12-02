// clang-format off
// ============================================================================
// 2370. 最长理想子序列 - 方法一：动态规划
//
// 【算法思路】
// 设 dp[i] 表示以 s[i] 结尾的最长理想子序列长度，哈希表 d 记录每个小写字母最近一次出现的下标。
// 由于相同字母越靠后出现其 dp 值越大，处理 s[i] 时只需枚举字母表中所有满足 |a - b| <= k 的前驱字母 b，若 b 已出现则用 dp[d[b]] + 1 更新 dp[i]，随后更新 d[s[i]] = i。
//
// 【图示推演】
// 示例：s = 「acfgbd」, k = 2
//   i=0 'a': dp[0]=1, d={a:0}
//   i=1 'c': 前驱 'a'(|c-a|=2<=2) -> dp[1]=2, d={a:0, c:1}
//   i=2 'f': 无合法前驱 -> dp[2]=1 | i=3 'g': 接 'f' -> dp[3]=2
//   i=4 'b': 接 'c'(dp=2) -> dp[4]=3 | i=5 'd': 接 'b'(dp=3) -> dp[5]=4
//
// 【复杂度分析】
// 时间复杂度：O(n * C)，其中 C = 26 为字母表大小，可视为 O(n)。
// 空间复杂度：O(n)（或按字母压缩至 O(C) = O(1)）。
// ============================================================================
// clang-format on

class Solution {
    public int longestIdealString(String s, int k) {
        int n = s.length();
        int ans = 1;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        Map<Character, Integer> d = new HashMap<>(26);
        d.put(s.charAt(0), 0);
        for (int i = 1; i < n; ++i) {
            char a = s.charAt(i);
            for (char b = 'a'; b <= 'z'; ++b) {
                // 跳过字母表位次差超过 k 的字符
                if (Math.abs(a - b) > k) {
                    continue;
                }
                if (d.containsKey(b)) {
                    // 从合法前驱字母的最新位置转移 dp[i]
                    dp[i] = Math.max(dp[i], dp[d.get(b)] + 1);
                }
            }
            // 更新当前字符的最新出现位置
            d.put(a, i);
            ans = Math.max(ans, dp[i]);
        }
        return ans;
    }
}