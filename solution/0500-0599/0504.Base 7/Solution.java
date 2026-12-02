// clang-format off
// ============================================================================
// 504. 七进制数 - 方法一：模拟（辗转除 7 取余）
//
// 【算法思路】
// 特判 num == 0 直接返回 「0」；若 num < 0，则先记录或递归拼接负号 '-' 后转为对正数 -num 做七进制转换。
// 通过不断对 7 取余得到由低位到高位的数字位并整除 7 缩小 num，最后逆序拼接（或头插）即可。
//
// 【图示推演】
// 以 num = 100 为例：
// 100 % 7 = 2, num = 14
// 14 % 7 = 0, num = 2
// 2 % 7 = 2, num = 0 -> 余数逆序拼接得 「202」
//
// 【复杂度分析】
// 时间复杂度 O(log7 |num|)，空间复杂度 O(log7 |num|)（存储结果字符）。
// ============================================================================
// clang-format on

class Solution {
    public String convertToBase7(int num) {
        // 特判 0，七进制表示直接为「0」
        if (num == 0) {
            return "0";
        }
        if (num < 0) {
            // 若为负数，前置 '-' 并对正数部分转换
            return "-" + convertToBase7(-num);
        }
        StringBuilder sb = new StringBuilder();
        // 反复收集 num % 7 并整除 7，最后反转字符串
        while (num != 0) {
            sb.append(num % 7);
            num /= 7;
        }
        return sb.reverse().toString();
    }
}