// clang-format off
// ============================================================================
// 1763. 最长的美好子字符串 - 方法二：枚举 + 位运算
//
// 【算法思路】
// 英文字母共 26 对大小写，可用两个 32 位整数 lower 和 upper 作为位掩码，分别记录子串中出现的小写与大写字母。
// 枚举子串起点 i，右端点 j 向右扩展时更新对应位掩码；子串为美好字符串当且仅当 lower == upper。
// 若满足 lower == upper 且当前长度严格大于最大长度 mx，则更新答案，将单次校验降至 O(1)。
//
// 【图示推演】
// 以 s = 「YazaAay」 起点 i=3 为例：
//   j=3 ('a'): lower=0b1, upper=0b0 -> 不相等
//   j=4 ('A'): lower=0b1, upper=0b1 -> 相等，长度 2 -> 更新答案 「aA」
//   j=5 ('a'): lower=0b1, upper=0b1 -> 相等，长度 3 -> 更新答案 「aAa」
//   j=6 ('y'): lower=0b100...1, upper=0b1 -> 不相等
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，两层循环枚举子串，位掩码校验仅需 O(1)。
// 空间复杂度：O(1)，仅使用两个整数位掩码。
// ============================================================================
// clang-format on

class Solution {
    public String longestNiceSubstring(String s) {
        int n = s.length();
        int k = -1;
        int mx = 0;
        for (int i = 0; i < n; ++i) {
            int lower = 0, upper = 0;
            for (int j = i; j < n; ++j) {
                char c = s.charAt(j);
                // 分别维护小写与大写字母的出现位掩码
                if (Character.isLowerCase(c)) {
                    lower |= 1 << (c - 'a');
                } else {
                    upper |= 1 << (c - 'A');
                }
                // 当两掩码相等且当前长度更长时更新起点与长度
                if (lower == upper && mx < j - i + 1) {
                    mx = j - i + 1;
                    k = i;
                }
            }
        }
        // 根据最优起点与长度截取子串返回
        return k == -1 ? "" : s.substring(k, k + mx);
    }
}