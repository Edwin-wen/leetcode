// clang-format off
// ============================================================================
// 2287. 重排字符形成目标字符串 - 方法一：计数
//
// 【题目描述】
// 给你两个下标从 0 开始的字符串 s 和 target 。你可以从 s 取出一些字符并将其重排，得到若干新的字符串。
//
// 从 s 中取出字符并重新排列，返回可以形成 target 的 最大 副本数。
//
// 示例 1：
//
// 输入：s = "ilovecodingonleetcode", target = "code"
// 输出：2
// 解释：
// 对于 "code" 的第 1 个副本，选取下标为 4 、5 、6 和 7 的字符。
// 对于 "code" 的第 2 个副本，选取下标为 17 、18 、19 和 20 的字符。
// 形成的字符串分别是 "ecod" 和 "code" ，都可以重排为 "code" 。
// 可以形成最多 2 个 "code" 的副本，所以返回 2 。
//
// 示例 2：
//
// 输入：s = "abcba", target = "abc"
// 输出：1
// 解释：
// 选取下标为 0 、1 和 2 的字符，可以形成 "abc" 的 1 个副本。
// 可以形成最多 1 个 "abc" 的副本，所以返回 1 。
// 注意，尽管下标 3 和 4 分别有额外的 'a' 和 'b' ，但不能重用下标 2 处的 'c' ，所以无法形成 "abc" 的第 2 个副本。
//
// 示例 3：
//
// 输入：s = "abbaccaddaeea", target = "aaaaa"
// 输出：1
// 解释：
// 选取下标为 0 、3 、6 、9 和 12 的字符，可以形成 "aaaaa" 的 1 个副本。
// 可以形成最多 1 个 "aaaaa" 的副本，所以返回 1 。
//
// 提示：
//
// - 1 <= s.length <= 100
//
// - 1 <= target.length <= 10
//
// - s 和 target 由小写英文字母组成
//
// 注意：本题与 1189. “气球” 的最大数量 相同。
//
// 【算法思路】
// 能拼出多少个 target 副本取决于瓶颈字符：分别统计 s 和 target 中 26 个小写字母的出现次数 cnt1 和 cnt2。
// 对于 target 中出现过的每个字符 c（cnt2[c] > 0），最多可支持 floor(cnt1[c] / cnt2[c]) 个副本，取所有这些比值的最小值即为答案。
//
// 【图示推演】
// 以 s = 「ilovecodingonleetcode」, target = 「code」 为例：
//   cnt2: c=1, o=1, d=1, e=1
//   cnt1: c=2, o=4, d=2, e=4
//   比值：min(2/1, 4/1, 2/1, 4/1) = min(2, 4, 2, 4) = 2 -> 返回 2。
//
// 【复杂度分析】
// 时间复杂度：O(n + m + |Sigma|)，其中 n、m 分别为 s 和 target 的长度，|Sigma| = 26。
// 空间复杂度：O(|Sigma|)，仅需两个长度为 26 的计数数组。
// ============================================================================
// clang-format on

class Solution {
    public int rearrangeCharacters(String s, String target) {
        int[] cnt1 = new int[26];
        int[] cnt2 = new int[26];
        for (int i = 0; i < s.length(); ++i) {
            // 统计源字符串 s 中各字母的出现频次
            ++cnt1[s.charAt(i) - 'a'];
        }
        for (int i = 0; i < target.length(); ++i) {
            // 统计目标字符串 target 中各字母的出现频次
            ++cnt2[target.charAt(i) - 'a'];
        }
        int ans = 100;
        for (int i = 0; i < 26; ++i) {
            if (cnt2[i] > 0) {
                // 取所有需求字符供给比 cnt1[i] / cnt2[i] 的最小值
                ans = Math.min(ans, cnt1[i] / cnt2[i]);
            }
        }
        return ans;
    }
}