// clang-format off
// ============================================================================
// 1456. 定长子串中元音的最大数目 - 方法一：定长滑动窗口
// 【题目描述】
// 给你字符串 s 和整数 k 。
//
// 请返回字符串 s 中长度为 k 的单个子字符串中可能包含的最大元音字母数。
//
// 英文中的 元音字母 为（a, e, i, o, u）。
//
// 示例 1：
//
// 输入：s = "abciiidef", k = 3
// 输出：3
// 解释：子字符串 "iii" 包含 3 个元音字母。
//
// 示例 2：
//
// 输入：s = "aeiou", k = 2
// 输出：2
// 解释：任意长度为 2 的子字符串都包含 2 个元音字母。
//
// 示例 3：
//
// 输入：s = "leetcode", k = 3
// 输出：2
// 解释："lee"、"eet" 和 "ode" 都包含 2 个元音字母。
//
// 示例 4：
//
// 输入：s = "rhythms", k = 4
// 输出：0
// 解释：字符串 s 中不含任何元音字母。
//
// 示例 5：
//
// 输入：s = "tryhard", k = 4
// 输出：1
//
// 提示：
//
// - 1 <= s.length <= 10^5
//
// - s 由小写英文字母组成
//
// - 1 <= k <= s.length
//
// 【算法思路】
// 先统计前 k 个字符中的元音个数 cnt 作为初始窗口答案 ans。
// 随后窗口每次右移一位：加入 s[i]（若为元音则 cnt 加 1），移出 s[i - k]（若为元音则 cnt 减 1），并用 cnt 更新最大值 ans。
// 【图示推演】
// s = 「abciiidef」, k = 3
// 初始窗口 「abc」: cnt = 1, ans = 1
// 滑入 'i' 滑出 'a' -> 「bci」: cnt = 1
// 滑入 'i' 滑出 'b' -> 「cii」: cnt = 2, ans = 2
// 滑入 'i' 滑出 'c' -> 「iii」: cnt = 3, ans = 3 -> 最终返回 3
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)，其中 n 为字符串长度。
// ============================================================================
// clang-format on

class Solution {
    public int maxVowels(String s, int k) {
        int cnt = 0;
        for (int i = 0; i < k; ++i) {
            // 统计前 k 个字符中的元音数量
            if (isVowel(s.charAt(i))) {
                ++cnt;
            }
        }
        int ans = cnt;
        for (int i = k; i < s.length(); ++i) {
            // 右端新字符进入窗口，若为元音则 cnt 加 1
            if (isVowel(s.charAt(i))) {
                ++cnt;
            }
            // 左端旧字符移出窗口，若为元音则 cnt 减 1
            if (isVowel(s.charAt(i - k))) {
                --cnt;
            }
            ans = Math.max(ans, cnt);
        }
        return ans;
    }

    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
}