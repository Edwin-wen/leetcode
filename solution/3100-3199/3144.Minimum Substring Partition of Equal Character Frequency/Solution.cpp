// clang-format off
// ============================================================================
// 3144. 分割字符频率相等的最少子字符串 - 方法一：记忆化搜索 + 哈希表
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
public:
    int minimumSubstringsInPartition(string s) {
        int n = s.size();
        int f[n];
        memset(f, -1, sizeof(f));
        auto dfs = [&](this auto&& dfs, int i) -> int {
            if (i >= n) {
                return 0;
            }
            // 命中记忆化缓存直接返回
            if (f[i] != -1) {
                return f[i];
            }
            f[i] = n - i;
            int cnt[26]{};
            unordered_map<int, int> freq;
            for (int j = i; j < n; ++j) {
                int k = s[j] - 'a';
                // 更新字符频次前，先将旧频次在 freq 中的计数减 1
                if (cnt[k]) {
                    freq[cnt[k]]--;
                    if (freq[cnt[k]] == 0) {
                        freq.erase(cnt[k]);
                    }
                }
                ++cnt[k];
                ++freq[cnt[k]];
                // freq 仅含一种频次，说明 s[i..j] 平衡，尝试在此处分割
                if (freq.size() == 1) {
                    f[i] = min(f[i], 1 + dfs(j + 1));
                }
            }
            return f[i];
        };
        return dfs(0);
    }
};
