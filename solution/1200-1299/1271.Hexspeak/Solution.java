// clang-format off
// ============================================================================
// 1271. 十六进制魔术数字 - 方法一：模拟
// 【算法思路】
// 先将十进制字符串 num 解析为 64 位整数（N 最大可达 10^12），再转换为大写十六进制字符串。
// 随后按规则把字符 '0' 替换为 'O'、'1' 替换为 'I'，并检查所有字符是否都属于合法集合 {A, B, C, D, E, F, I, O}。
// 若出现 '2'~'9' 中的任意非法数字字符，直接返回 「ERROR」；否则返回转换后的字符串。
// 【图示推演】
// 示例 1：num = 「257」
//   1. 十进制转十六进制：257 -> 「101」
//   2. 替换 0->O, 1->I：「101」 -> 「IOI」
//   3. 合法性校验：I, O, I 均在 {A..F, I, O} 中 -> 返回 「IOI」
// 示例 2：num = 「3」 -> 十六进制 「3」 含非法字符 '3' -> 返回 「ERROR」
// 【复杂度分析】
// 时间复杂度：O(log N)，十六进制表示的长度为 O(log_16 N)；空间复杂度：O(log N)。
// ============================================================================
// clang-format on

class Solution {
    // 预定义合法的十六进制魔术字符集合
    private static final Set<Character> S = Set.of('A', 'B', 'C', 'D', 'E', 'F', 'I', 'O');

    public String toHexspeak(String num) {
        String t
            // 转为大写十六进制串并完成 0->O、1->I 的替换
            = Long.toHexString(Long.valueOf(num)).toUpperCase().replace("0", "O").replace("1", "I");
        for (char c : t.toCharArray()) {
            // 存在不在合法集合中的字符则立即返回 ERROR
            if (!S.contains(c)) {
                return "ERROR";
            }
        }
        return t;
    }
}