// clang-format off
// ============================================================================
// 2800. 包含三个字符串的最短字符串 - 方法一：枚举
//
// 【题目描述】
// 给你三个字符串 a ，b 和 c ， 你的任务是找到长度 最短 的字符串，且这三个字符串都是它的 子字符串 。
//
// 如果有多个这样的字符串，请你返回 字典序最小 的一个。
//
// 请你返回满足题目要求的字符串。
//
// 注意：
//
// - 两个长度相同的字符串 a 和 b ，如果在第一个不相同的字符处，a 的字母在字母表中比 b 的字母 靠前 ，那么字符串 a 比字符串 b 字典序小 。
//
// - 子字符串 是一个字符串中一段连续的字符序列。
//
// 示例 1：
//
// 输入：a = "abc", b = "bca", c = "aaa"
// 输出："aaabca"
// 解释：字符串 "aaabca" 包含所有三个字符串：a = ans[2...4] ，b = ans[3..5] ，c = ans[0..2] 。结果字符串的长度至少为 6 ，且"aaabca" 是字典序最小的一个。
//
// 示例 2：
//
// 输入：a = "ab", b = "ba", c = "aba"
// 输出："aba"
// 解释：字符串 "aba" 包含所有三个字符串：a = ans[0..1] ，b = ans[1..2] ，c = ans[0..2] 。由于 c 的长度为 3 ，结果字符串的长度至少为 3 。"aba" 是字典序最小的一个。
//
// 提示：
//
// - 1 <= a.length, b.length, c.length <= 100
//
// - a ，b ，c 只包含小写英文字母。
//
// 【算法思路】
// 三个字符串共有 3! = 6 种排列顺序。枚举每种排列 (s[i], s[j], s[k])，依次调用合并函数 f(f(s[i], s[j]), s[k]) 得到候选超串。
// 合并函数 f(s, t)：若其中一个串已包含另一个串，直接返回较长者；否则从大到小枚举重叠长度，找到 s 的后缀与 t 的前缀最长重合部分后拼接。
// 在所有 6 个候选串中，优先取长度最短者，长度相同时取字典序最小者。
//
// 【图示推演】
// a = 「abc」, b = 「bca」, c = 「aaa」
// 排列 (c, a, b):
//   f(「aaa」, 「abc」): 后缀「a」与前缀「a」重合 -> 「aaabc」
//   f(「aaabc」, 「bca」): 后缀「bc」与前缀「bc」重合 -> 「aaabca」 (长度 6)
// 其他排列最短长度均为 6 但字典序更大，故最优解为 「aaabca」
//
// 【复杂度分析】
// 时间复杂度 O(n^2)，空间复杂度 O(n)，其中 n 为三个字符串的最大长度。
// ============================================================================
// clang-format on

class Solution {
    public String minimumString(String a, String b, String c) {
        String[] s = {a, b, c};
        int[][] perm = {{0, 1, 2}, {0, 2, 1}, {1, 0, 2}, {1, 2, 0}, {2, 1, 0}, {2, 0, 1}};
        String ans = "";
        for (var p : perm) {
            int i = p[0], j = p[1], k = p[2];
            // 按当前排列顺序依次合并三个字符串
            String t = f(f(s[i], s[j]), s[k]);
            // 优先保留长度更短、长度相同时字典序更小的答案
            if ("".equals(ans) || t.length() < ans.length()
                || (t.length() == ans.length() && t.compareTo(ans) < 0)) {
                ans = t;
            }
        }
        return ans;
    }

    private String f(String s, String t) {
        if (s.contains(t)) {
            return s;
        }
        if (t.contains(s)) {
            return t;
        }
        int m = s.length(), n = t.length();
        // 从大到小枚举 s 的后缀与 t 的前缀的最长重合长度
        for (int i = Math.min(m, n); i > 0; --i) {
            if (s.substring(m - i).equals(t.substring(0, i))) {
                return s + t.substring(i);
            }
        }
        return s + t;
    }
}