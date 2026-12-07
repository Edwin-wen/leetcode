// ============================================================================
// 2904. 最短且字典序最小的美丽子字符串 - 方法一：枚举
//
// 【算法思路】
// 美丽子串要求恰好包含 k 个 '1'，且字符串长度 n <= 100，可以直接枚举所有长度至少为 k 的子串 s[i..j)。
// 统计每个子串中 '1' 的个数，当恰好等于 k 时，按「长度更短优先，长度相同则字典序更小」的规则更新最优答案。
//
// 【图示推演】
// 示例：s = 「100011001」, k = 3
// 枚举子串，统计 1 的个数为 3 的候选：
//   「100011」(len=6), 「11001」(len=5), 「011001」(len=6) ...
// 最短长度为 5，对应唯一最短串 「11001」
//
// 【复杂度分析】
// - 时间复杂度：O(n^3)，枚举 O(n^2) 个子串，每个子串截取并统计 '1' 耗时 O(n)。
// - 空间复杂度：O(n)，用于存储当前子串与答案。
// ============================================================================

public class Solution {
    public string ShortestBeautifulSubstring(string s, int k) {
        int n = s.Length;
        string ans = "";

        for (int i = 0; i < n; i++) {
            // 右端点从 i + k 开始，确保子串长度至少为 k
            for (int j = i + k; j <= n; j++) {
                string t = s.Substring(i, j - i);

                int cnt = 0;
                // 统计当前子串中 '1' 的个数
                foreach (char c in t.ToCharArray()) {
                    cnt += c - '0';
                }

                // 满足 k 个 '1' 时，按长度更短优先、同长字典序更小更新答案
                if (cnt == k &&
                    (ans == "" ||
                     j - i < ans.Length ||
                     (j - i == ans.Length && string.Compare(t, ans, StringComparison.Ordinal) < 0))) {
                    ans = t;
                }
            }
        }

        return ans;
    }
}