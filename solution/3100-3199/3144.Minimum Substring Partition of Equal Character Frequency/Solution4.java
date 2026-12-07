// clang-format off
// ============================================================================
// 3144. 分割字符频率相等的最少子字符串 - 方法四：动态规划 + 哈希表
//
// 【题目描述】
// 给你一个字符串 s ，你需要将它分割成一个或者更多的 平衡 子字符串。比方说，s == "ababcc" 那么 ("abab", "c", "c") ，("ab", "abc", "c") 和 ("ababcc") 都是合法分割，但是 ("a", "bab", "cc") ，("aba", "bc", "c") 和 ("ab", "abcc") 不是，不平衡的子字符串用粗体表示。
//
// 请你返回 s 最少 能分割成多少个平衡子字符串。
//
// 注意：一个 平衡 字符串指的是字符串中所有字符出现的次数都相同。
//
// 示例 1：
//
// 输入：s = "fabccddg"
//
// 输出：3
//
// 解释：
//
// 我们可以将 s 分割成 3 个子字符串：("fab, "ccdd", "g") 或者 ("fabc", "cd", "dg") 。
//
// 示例 2：
//
// 输入：s = "abababaccddb"
//
// 输出：2
//
// 解释：
//
// 我们可以将 s 分割成 2 个子字符串：("abab", "abaccddb") 。
//
// 提示：
//
// - 1 <= s.length <= 1000
//
// - s 只包含小写英文字母。
//
// 【算法思路】
// 采用后缀迭代动态规划，定义 f[i] 表示后缀 s[i..n-1] 的最少平衡分割数，边界 f[n] = 0，从 i = n - 1 倒序递推至 0。
// 对每个起点 i 向右枚举 j，维护字符计数 cnt 与频次分布表 freq；当 freq.size() == 1 时，s[i..j] 为平衡子串，用 1 + f[j+1] 更新 f[i]，最终返回 f[0]。
//
// 【图示推演】
// 示例：s = 「fabccddg」，f[8] = 0
//   i=7 (「g」): freq={1:1} -> f[7] = 1 + f[8] = 1
//   i=3, j=6 (「ccdd」): freq={2:2} -> f[3] = 1 + f[7] = 2
//   i=0, j=2 (「fab」): freq={1:3} -> f[0] = 1 + f[3] = 3
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，外层倒序枚举起点，内层向右扩展并 O(1) 更新哈希表。
// 空间复杂度：O(n + |Σ|)，一维 DP 数组 f 及当前层计数表。
// ============================================================================
// clang-format on

class Solution {
    public int minimumSubstringsInPartition(String s) {
        int n = s.length();
        char[] cs = s.toCharArray();
        int[] f = new int[n + 1];
        // 从右向左填充后缀 DP 数组 f
        for (int i = n - 1; i >= 0; --i) {
            int[] cnt = new int[26];
            Map<Integer, Integer> freq = new HashMap<>(26);
            int ans = n - i;
            for (int j = i; j < n; ++j) {
                int k = cs[j] - 'a';
                // 维护 freq 表，移除字符更新前的旧频次计数
                if (cnt[k] > 0) {
                    if (freq.merge(cnt[k], -1, Integer::sum) == 0) {
                        freq.remove(cnt[k]);
                    }
                }
                ++cnt[k];
                freq.merge(cnt[k], 1, Integer::sum);
                // freq 仅含一种频次时子串平衡，更新当前最优解
                if (freq.size() == 1) {
                    ans = Math.min(ans, 1 + f[j + 1]);
                }
            }
            f[i] = ans;
        }
        return f[0];
    }
}
