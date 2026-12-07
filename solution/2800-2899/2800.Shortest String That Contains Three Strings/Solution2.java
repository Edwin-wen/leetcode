// clang-format off
// ============================================================================
// 2800. 包含三个字符串的最短字符串 - 方法二：枚举 + KMP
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
// 与方法一同样枚举 3! = 6 种排列，但用 KMP 前缀函数优化两个字符串的合并过程。
// 若 s 与 t 互不包含，构造拼接串 p = t + '#' + s + '$' 并计算其 next 数组。
// next[n - 1] 即为 t 的前缀与 s 的后缀的最大重合长度，因此合并结果为 s + t[next[n - 1]..]，单次合并降至线性时间。
//
// 【图示推演】
// 合并 s = 「aaabc」, t = 「bca」:
// 构造 p = 「bca#aaabc$」
// 计算 KMP next 数组 -> 末尾 '$' 前的「bc」匹配前缀「bc」，得 next[n-1] = 2
// 拼接结果: s + t[2:] = 「aaabc」 + 「a」 = 「aaabca」
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为三个字符串的长度之和。
// ============================================================================
// clang-format on

class Solution {
    public String minimumString(String a, String b, String c) {
        String[] s = {a, b, c};
        int[][] perm = {{0, 1, 2}, {0, 2, 1}, {1, 0, 2}, {1, 2, 0}, {2, 1, 0}, {2, 0, 1}};
        String ans = "";
        for (var p : perm) {
            int i = p[0], j = p[1], k = p[2];
            // 按当前排列顺序依次使用 KMP 合并三个字符串
            String t = f(f(s[i], s[j]), s[k]);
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
        // 构造 t#s$ 用于 KMP 求解 t 前缀与 s 后缀的最长重合
        char[] p = (t + "#" + s + "$").toCharArray();
        int n = p.length;
        int[] next = new int[n];
        next[0] = -1;
        for (int i = 2, j = 0; i < n;) {
            if (p[i - 1] == p[j]) {
                next[i++] = ++j;
            } else if (j > 0) {
                j = next[j];
            } else {
                next[i++] = 0;
            }
        }
        // next[n - 1] 即为最长重合长度，截取 t 的剩余部分拼接
        return s + t.substring(next[n - 1]);
    }
}
