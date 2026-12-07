// clang-format off
// ============================================================================
// 3612. 用特殊操作处理字符串 I - 方法一：模拟
//
// 【算法思路】
// 字符串长度不超过 20，可直接维护结果字符序列并按规则逐步模拟。
// 遍历字符串 s 中的每个字符 c：若是小写字母则追加到末尾；若是 '*' 且结果非空则弹出末尾字符；若是 '#' 则将当前结果复制一份追加到末尾；若是 '%' 则原地反转整个结果。
// 全部字符处理完毕后将结果序列转为字符串返回。
//
// 【图示推演】
// 以 s = 「a#b%*」 为例：
// 'a' -> 「a」
// '#' -> 「aa」 (复制并追加)
// 'b' -> 「aab」
// '%' -> 「baa」 (反转)
// '*' -> 「ba」  (删除末尾字符)
//
// 【复杂度分析】
// 时间复杂度 O(2^n)，空间复杂度 O(2^n)，其中 n 为字符串长度（最坏情况每次 '#' 均使长度翻倍）。
// ============================================================================
// clang-format on

class Solution {
    public String processStr(String s) {
        StringBuilder result = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isLetter(c)) {
                result.append(c);
            } else if (c == '*') {
                // 遇到 '*' 时截断末尾字符（长度为 0 时保持 0）
                result.setLength(Math.max(0, result.length() - 1));
            } else if (c == '#') {
                // 遇到 '#' 时将当前结果复制并追加到自身末尾
                result.append(result);
            } else if (c == '%') {
                // 遇到 '%' 时原地反转当前结果
                result.reverse();
            }
        }
        return result.toString();
    }
}