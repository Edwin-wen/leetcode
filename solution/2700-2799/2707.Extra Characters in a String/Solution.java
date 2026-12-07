// clang-format off
// ============================================================================
// 2707. 字符串中的额外字符 - 方法一：哈希表 + 动态规划
//
// 【题目描述】
// 给你一个下标从 0 开始的字符串 s 和一个单词字典 dictionary 。你需要将 s 分割成若干个 互不重叠 的子字符串，每个子字符串都在 dictionary 中出现过。s 中可能会有一些 额外的字符 不在任何子字符串中。
//
// 请你采取最优策略分割 s ，使剩下的字符 最少 。
//
// 示例 1：
//
// 输入：s = "leetscode", dictionary = ["leet","code","leetcode"]
// 输出：1
// 解释：将 s 分成两个子字符串：下标从 0 到 3 的 "leet" 和下标从 5 到 8 的 "code" 。只有 1 个字符没有使用（下标为 4），所以我们返回 1 。
//
// 示例 2：
//
// 输入：s = "sayhelloworld", dictionary = ["hello","world"]
// 输出：3
// 解释：将 s 分成两个子字符串：下标从 3 到 7 的 "hello" 和下标从 8 到 12 的 "world" 。下标为 0 ，1 和 2 的字符没有使用，所以我们返回 3 。
//
// 提示：
//
// - 1 <= s.length <= 50
//
// - 1 <= dictionary.length <= 50
//
// - 1 <= dictionary[i].length <= 50
//
// - dictionary[i] 和 s 只包含小写英文字母。
//
// - dictionary 中的单词互不相同。
//
// 【算法思路】
// 定义 f[i] 表示字符串 s 的前 i 个字符中最少剩下的额外字符数，初始 f[0] = 0。
// 对于第 i 个字符，默认将其视为额外字符即 f[i] = f[i - 1] + 1；同时枚举起点 j ∈ [0, i)，若子串 s[j..i) 在字典哈希集合中，则可更新 f[i] = min(f[i], f[j])。
//
// 【图示推演】
// 以 s = 「leetscode」, dictionary = [「leet」, 「code」] 为例：
//   f[0]=0, f[1..3]=1,2,3
//   i=4: s[0..4)=「leet」在字典中 -> f[4] = min(f[3]+1, f[0]) = 0
//   i=5: s[4]=「s」无法匹配 -> f[5] = f[4] + 1 = 1
//   i=9: s[5..9)=「code」在字典中 -> f[9] = min(f[8]+1, f[5]) = 1
//
// 【复杂度分析】
// 时间复杂度：O(n^3 + L)，其中 n 为 s 长度，L 为字典总长度（切片构造子串耗时 O(n)）。
// 空间复杂度：O(n + L)，DP 数组与哈希集合空间。
// ============================================================================
// clang-format on

class Solution {
    public int minExtraChar(String s, String[] dictionary) {
        // 将字典存入哈希集合
        Set<String> ss = new HashSet<>();
        for (String w : dictionary) {
            ss.add(w);
        }
        int n = s.length();
        int[] f = new int[n + 1];
        f[0] = 0;
        for (int i = 1; i <= n; ++i) {
            // 默认将第 i 个字符作为额外字符
            f[i] = f[i - 1] + 1;
            for (int j = 0; j < i; ++j) {
                // 若子串 s[j..i) 在字典中，则尝试用 f[j] 更新 f[i]
                if (ss.contains(s.substring(j, i))) {
                    f[i] = Math.min(f[i], f[j]);
                }
            }
        }
        return f[n];
    }
}