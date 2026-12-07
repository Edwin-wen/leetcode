// clang-format off
// ============================================================================
// 3144. 分割字符频率相等的最少子字符串 - 方法一：记忆化搜索 + 哈希表
//
// 【算法思路】
// 定义 dfs(i) 表示将后缀 s[i..n-1] 分割成平衡子字符串的最少段数。边界为 i >= n 时返回 0。
// 在 dfs(i) 中向右枚举右端点 j，用 cnt 记录 s[i..j] 中每个字符的出现次数，用 freq 记录「每种出现次数」各有几个字符。当 freq 的大小恰好为 1 时，说明所有已出现字符频次相等，s[i..j] 为平衡子串，可用 1 + dfs(j+1) 更新答案。
//
// 【图示推演】
// 示例：s = 「fabccddg」
//   dfs(0): 尝试平衡前缀 「f」, 「fa」, 「fab」 (freq={1:3}, 平衡) -> 1 + dfs(3)
//   dfs(3): 尝试 「ccdd」 (freq={2:2}, 平衡) -> 1 + dfs(7)
//   dfs(7): 「g」 (freq={1:1}, 平衡) -> 1 + dfs(8) = 1
//   回溯得最少分割数 = 1 + 1 + 1 = 3（如 「fab」|「ccdd」|「g」）
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，共 n 个状态，每个状态向右扩展 O(n) 次，单步更新哈希表 O(1)。
// 空间复杂度：O(n * |Σ|)，记忆化数组与递归栈每层维护字符计数，|Σ| = 26。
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
        // 记忆化剪枝，避免重复计算同一后缀
        if (f[i] != null) {
            return f[i];
        }
        int[] cnt = new int[26];
        Map<Integer, Integer> freq = new HashMap<>(26);
        int ans = n - i;
        for (int j = i; j < n; ++j) {
            int k = s[j] - 'a';
            // 更新字符计数前，先减少旧频次在 freq 中的出现次数
            if (cnt[k] > 0) {
                if (freq.merge(cnt[k], -1, Integer::sum) == 0) {
                    freq.remove(cnt[k]);
                }
            }
            ++cnt[k];
            freq.merge(cnt[k], 1, Integer::sum);
            // freq 大小为 1 表示当前子串平衡，尝试递归分割剩余后缀
            if (freq.size() == 1) {
                ans = Math.min(ans, 1 + dfs(j + 1));
            }
        }
        return f[i] = ans;
    }
}
