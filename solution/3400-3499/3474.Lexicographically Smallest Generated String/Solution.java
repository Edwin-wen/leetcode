// clang-format off
// ============================================================================
// 3474. 字典序最小的生成字符串 - 方法一：贪心
// 【题目描述】
// 给你两个字符串，str1 和 str2，其长度分别为 n 和 m 。
//
// 如果一个长度为 n + m - 1 的字符串 word 的每个下标 0 <= i <= n - 1 都满足以下条件，则称其由 str1 和 str2 生成：
//
// - 如果 str1[i] == 'T'，则长度为 m 的 子字符串（从下标 i 开始）与 str2 相等，即 word[i..(i + m - 1)] == str2。
//
// - 如果 str1[i] == 'F'，则长度为 m 的 子字符串（从下标 i 开始）与 str2 不相等，即 word[i..(i + m - 1)] != str2。
//
// 返回可以由 str1 和 str2 生成 的 字典序最小 的字符串。如果不存在满足条件的字符串，返回空字符串 ""。
//
// 如果字符串 a 在第一个不同字符的位置上比字符串 b 的对应字符在字母表中更靠前，则称字符串 a 的 字典序 小于 字符串 b。
//
// 如果前 min(a.length, b.length) 个字符都相同，则较短的字符串字典序更小。
//
// 子字符串 是字符串中的一个连续、非空 的字符序列。
//
// 示例 1：
//
// 输入: str1 = "TFTF", str2 = "ab"
//
// 输出: "ababa"
//
// 解释:
//
// 下表展示了字符串 "ababa" 的生成过程：
//
// | 下标 |
// | T/F |
// | 长度为 m 的子字符串 |
//
// | 0 |
// | 'T' |
// | "ab" |
//
// | 1 |
// | 'F' |
// | "ba" |
//
// | 2 |
// | 'T' |
// | "ab" |
//
// | 3 |
// | 'F' |
// | "ba" |
//
// 字符串 "ababa" 和 "ababb" 都可以由 str1 和 str2 生成。
//
// 返回 "ababa"，因为它的字典序更小。
//
// 示例 2：
//
// 输入: str1 = "TFTF", str2 = "abc"
//
// 输出: ""
//
// 解释:
//
// 无法生成满足条件的字符串。
//
// 示例 3：
//
// 输入: str1 = "F", str2 = "d"
//
// 输出: "a"
//
// 提示:
//
// - 1 <= n == str1.length <= 10^4
//
// - 1 <= m == str2.length <= 500
//
// - str1 仅由 'T' 或 'F' 组成。
//
// - str2 仅由小写英文字母组成。
//
// 【算法思路】
// 构造长度为 n + m - 1 的结果数组 ans，为使字典序最小，初始时将所有位置填为 「a」，并用 fixed 数组标记被 「T」 约束强制固定的位置。
// 第一遍遍历 str1：遇到 「T」 时将 ans[i..i+m-1] 强制赋值为 str2 并标记 fixed；若某位置已被固定且与当前要求的字符冲突，说明无解直接返回空串。
// 第二遍遍历 str1：遇到 「F」 时检查 ans[i..i+m-1] 是否恰好等于 str2；若相等，则必须破坏匹配——贪心地从右往左寻找第一个未固定位置改为 「b」（尽量不影响更靠左的字典序），若全被固定则无解。
// 【图示推演】
// 以 str1 = 「TFTF」, str2 = 「ab」 为例（n=4, m=2，总长 5）：
//   初始：ans = [a, a, a, a, a], fixed = [F, F, F, F, F]
//   处理 T (i=0, 2)：
//     i=0 -> ans[0..1]=「ab」, fixed=[T, T, F, F, F]
//     i=2 -> ans[2..3]=「ab」, fixed=[T, T, T, T, F] -> ans = 「ababa」
//   处理 F (i=1, 3)：
//     i=1 -> 子串 「ba」 != 「ab」，已满足
//     i=3 -> 子串 「ba」 != 「ab」，已满足
//   最终返回 「ababa」。
// 【复杂度分析】
// 时间复杂度：O(n * m)，其中 n、m 分别为 str1 与 str2 的长度，两轮遍历中每个位置至多检查长度为 m 的子串。
// 空间复杂度：O(n + m)，用于存储结果数组 ans 与固定标记数组 fixed。
// ============================================================================
// clang-format on

class Solution {
    public String generateString(String s, String t) {
        int n = s.length(), m = t.length();
        char[] ans = new char[n + m - 1];
        boolean[] fixed = new boolean[n + m - 1];

        // 初始将全部位置填为 「a」，确保未受约束位置字典序最小
        Arrays.fill(ans, 'a');

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) != 'T') {
                continue;
            }
            for (int j = 0; j < m; j++) {
                int k = i + j;
                // 若已固定位置与当前 T 要求的字符不一致，直接返回空串
                if (fixed[k] && ans[k] != t.charAt(j)) {
                    return "";
                }
                ans[k] = t.charAt(j);
                fixed[k] = true;
            }
        }

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) != 'F') {
                continue;
            }

            // 检查当前 F 对应的子串是否与 t 相同
            boolean same = true;
            for (int j = 0; j < m; j++) {
                if (ans[i + j] != t.charAt(j)) {
                    same = false;
                    break;
                }
            }
            if (!same) {
                continue;
            }

            boolean ok = false;
            // 从右往左寻找第一个可修改的未固定下标，将其改为 「b」
            for (int j = i + m - 1; j >= i; j--) {
                if (!fixed[j]) {
                    ans[j] = 'b';
                    ok = true;
                    break;
                }
            }
            if (!ok) {
                return "";
            }
        }

        return new String(ans);
    }
}
