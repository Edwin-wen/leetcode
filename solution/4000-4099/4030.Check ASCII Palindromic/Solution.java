// clang-format off
// ============================================================================
// 4030. 判断 ASCII 值回文 - 方法一：模拟
// 【算法思路】
// 将字符串 s 中每个字符的 ASCII 码按高位到低位转为固定 8 位二进制字符串（不足补前导 0）。
// 按原顺序拼接得到总长为 8n 的二进制串 t，直接判断 t 是否与其反转串相等即可。
// 【图示推演】
// 示例 s = 「ff」：
//   'f' -> ASCII 102 -> 8 位二进制 01100110
//   拼接得 t = 0110011001100110
//   反转串   = 0110011001100110 == t -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，每个字符固定展开为 8 位并比较一次。
// 空间复杂度：O(n)，用于存储长度为 8n 的二进制字符串。
// ============================================================================
// clang-format on

class Solution {
    public boolean isPalindromic(String s) {
        StringBuilder t = new StringBuilder();
        for (char c : s.toCharArray()) {
            String b = Integer.toBinaryString(c);
            // 补齐前导零使每个字符的二进制表示固定为 8 位
            t.append("0".repeat(8 - b.length())).append(b);
        }
        // 比较拼接后的二进制串与其反转结果是否相等
        return t.toString().equals(t.reverse().toString());
    }
}
