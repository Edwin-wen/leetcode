// clang-format off
// ============================================================================
// 214. 最短回文串 - 方法二：KMP 前缀函数（失配数组）
//
// 【题目描述】
// 给定一个字符串 s，你可以通过在字符串前面添加字符将其转换为回文串。找到并返回可以用这种方式转换的最短回文串。
//
// 示例 1：
//
// 输入：s = "aacecaaa"
// 输出："aaacecaaa"
//
// 示例 2：
//
// 输入：s = "abcd"
// 输出："dcbabcd"
//
// 提示：
//
// - 0 <= s.length <= 5 * 10^4
//
// - s 仅由小写英文字母组成
//
// 【算法思路】
// 将原串 s 与其反转串 rev 通过分隔符拼接为新串 t = s + 「#」 + rev + 「$」（其中 # 防止公共前后缀越界跨入另一半，$ 为哨兵结尾位置）。
// 对 t 计算 KMP 移位 next 数组（next[0] = -1，next[i] 表示 t[0..i-1] 的最长真公共前后缀长度）。
// 由于 t 的末端（$ 之前）恰好是 rev 的末尾即 s 的首部，next[n - 1] 即为「s 的前缀」与「rev 的后缀」的最长公共长度，也就是 s 的最长回文前缀长度；将剩余后缀反序补到前面即可。
//
// 【图示推演】
// 例：s = 「aacecaaa」, rev = 「aaacecaa」
//   t = 「aacecaaa#aaacecaa$」
//   $ 之前的串末匹配到的最长 s 前缀为 「aacecaa」（长度 7），故 next[n-1] = 7
//   取 rev 的前 len(s) - 7 = 1 个字符 「a」 拼到 s 前，得到 「aaacecaaa」
//
// 【复杂度分析】
// 时间复杂度：O(n)，KMP 构造 next 数组与拼接均为线性时间。
// 空间复杂度：O(n)，需要构造长度为 2n + 2 的拼接串及 next 数组。
// ============================================================================
// clang-format on

class Solution {
    public String shortestPalindrome(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        // 拼接字符串与分隔符，隔离前缀与反转后缀的匹配长度
        char[] t = (s + "#" + rev + "$").toCharArray();
        int n = t.length;
        int[] next = new int[n];
        next[0] = -1;
        // 标准 KMP 移位 next 数组递推
        for (int i = 2, j = 0; i < n;) {
            if (t[i - 1] == t[j]) {
                next[i++] = ++j;
            } else if (j > 0) {
                j = next[j];
            } else {
                next[i++] = 0;
            }
        }
        // rev 的前 s.length() - next[n-1] 个字符即为需要前置补充的部分
        return rev.substring(0, s.length() - next[n - 1]) + s;
    }
}
