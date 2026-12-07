// clang-format off
// ============================================================================
// 3144. 分割字符频率相等的最少子字符串 - 方法二：记忆化搜索（优化）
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
// 省去方法一中的 freq 哈希表。在 dfs(i) 向右扩展 j 的过程中，仅维护字符频次 cnt、当前子串中不同字符种类数 k 以及最大字符频次 m。
// 子串 s[i..j] 中所有字符出现次数相等，当且仅当子串长度 j - i + 1 == k * m，从而以 O(1) 常数开销判定平衡并递归转移 1 + dfs(j+1)。
//
// 【图示推演】
// 示例：s = 「fabccddg」
//   i=0, j=2 (「fab」): k=3, m=1, 长度 3 == 3*1 -> 平衡，转移 1 + dfs(3)
//   i=3, j=6 (「ccdd」): k=2, m=2, 长度 4 == 2*2 -> 平衡，转移 1 + dfs(7)
//   i=7, j=7 (「g」): k=1, m=1, 长度 1 == 1*1 -> 平衡，转移 1 + dfs(8) = 1
//   最终返回 dfs(0) = 3
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，状态数 O(n)，每状态线性扩展 O(n)。
// 空间复杂度：O(n * |Σ|)，递归栈深度 O(n)，每层占用 O(|Σ|) 计数空间。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private char[] s;
    private Integer[] f;

    public int minimumSubstringsInPartition(String s) {
        n = s.length();
        f = new Integer[n];
        this.s = s.toCharArray();
        return dfs(0);
    }

    private int dfs(int i) {
        if (i >= n) {
            return 0;
        }
        if (f[i] != null) {
            return f[i];
        }
        int[] cnt = new int[26];
        int ans = n - i;
        int k = 0, m = 0;
        for (int j = i; j < n; ++j) {
            // 若字符首次在当前段出现则种类数 k 加 1
            k += ++cnt[s[j] - 'a'] == 1 ? 1 : 0;
            // 更新当前段的最大字符频次 m
            m = Math.max(m, cnt[s[j] - 'a']);
            // 满足 len == k * m 说明子串平衡，尝试递归转移
            if (j - i + 1 == k * m) {
                ans = Math.min(ans, 1 + dfs(j + 1));
            }
        }
        return f[i] = ans;
    }
}
