// clang-format off
// ============================================================================
// 3271. 哈希分割字符串 - 方法一：模拟
// 【算法思路】
// 由于字符串长度 n 保证是 k 的倍数，以步长 k 遍历每个长度为 k 的子串。
// 对每个子串累加其中各字符在字母表中的下标（c - 'a'），将总和对 26 取余得到 hashedChar，再转换回小写字母 ('a' + hashedChar) 追加到结果末尾。
// 【图示推演】
// 以 s = 「abcd」, k = 2 为例：
// 第 1 块 「ab」: (0 + 1) % 26 = 1 -> 'b'
// 第 2 块 「cd」: (2 + 3) % 26 = 5 -> 'f'
// 拼接各块哈希字符得到最终结果 「bf」。
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)（不计返回字符串），其中 n 为字符串 s 的长度。
// ============================================================================
// clang-format on

class Solution {
    public String stringHash(String s, int k) {
        StringBuilder ans = new StringBuilder();
        int n = s.length();
        for (int i = 0; i < n; i += k) {
            int t = 0;
            for (int j = i; j < i + k; ++j) {
                // 计算当前子串所有字符的字母表下标之和
                t += s.charAt(j) - 'a';
            }
            int hashedChar = t % 26;
            // 取模 26 后转为对应字母追加至 StringBuilder
            ans.append((char) ('a' + hashedChar));
        }
        return ans.toString();
    }
}
