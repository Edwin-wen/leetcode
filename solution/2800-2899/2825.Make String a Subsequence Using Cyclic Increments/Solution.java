// clang-format off
// ============================================================================
// 2825. 循环增长使字符串子序列等于另一个字符串 - 方法一：双指针
//
// 【算法思路】
// 维护指针 i 指向 str2 中当前待匹配的字符位置（初始 i = 0）。
// 从左到右扫描 str1 中的每个字符 c，计算其循环递增 1 位后的字符 d（'z' 变为 'a'，其余为 c + 1）。
// 若 str2[i] 等于 c 或 d，说明当前位置可匹配，推进指针 i；扫描结束后判断 i 是否等于 str2 的长度。
//
// 【图示推演】
// str1 = 「zc」, str2 = 「ad」
// c='z' -> 循环后继 d='a' == str2[0]('a') -> 匹配，i 推进至 1
// c='c' -> 循环后继 d='d' == str2[1]('d') -> 匹配，i 推进至 2 == len(str2)
// 返回 true
//
// 【复杂度分析】
// 时间复杂度 O(m + n)，空间复杂度 O(1)，其中 m, n 分别为 str1 和 str2 的长度。
// ============================================================================
// clang-format on

class Solution {
    public boolean canMakeSubsequence(String str1, String str2) {
        int i = 0, n = str2.length();
        for (char c : str1.toCharArray()) {
            // 计算字符 c 循环递增一次后的目标字符 d
            char d = c == 'z' ? 'a' : (char) (c + 1);
            // 若原字符或递增后字符能匹配 str2[i]，则推进指针 i
            if (i < n && (str2.charAt(i) == c || str2.charAt(i) == d)) {
                ++i;
            }
        }
        return i == n;
    }
}