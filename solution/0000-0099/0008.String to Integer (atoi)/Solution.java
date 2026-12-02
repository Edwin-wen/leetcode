// clang-format off
// ============================================================================
// 8. 字符串转换整数 (atoi) - 方法一：遍历字符串
//
// 【算法思路】
// 按题目规则从左到右扫描字符串：首先跳过全部前导空格；若此时到达末尾或无数字可读则直接返回 0。
// 接着读取可选的正负号（默认为正），然后逐位读取连续的数字字符，一旦遇到非数字字符立即停止。
// 在将每一位数字拼接到结果前，先判断乘 10 累加后是否会超出 32 位有符号整数范围 [-2^31, 2^31 - 1]，若溢出则按符号直接截断返回 INT_MAX 或 INT_MIN。
//
// 【图示推演】
// 示例：s = 「 -042abc」
// 1. 跳过前导空格 -> 指向 '-'，记录 sign = -1 并右移
// 2. 读入 '0' -> res = 0；读入 '4' -> res = 4；读入 '2' -> res = 42
// 3. 遇到 'a' 非数字停止 -> 返回 sign * res = -42
//
// 【复杂度分析】
// - 时间复杂度：O(n)，单次线性扫描字符串，n 为字符串长度。
// - 空间复杂度：O(1)，仅使用常数级临时变量。
// ============================================================================
// clang-format on

class Solution {
    public int myAtoi(String s) {
        if (s == null) return 0;
        int n = s.length();
        if (n == 0) return 0;
        int i = 0;
        // 跳过前导空格，若全为空格则直接返回 0
        while (s.charAt(i) == ' ') {
            if (++i == n) return 0;
        }
        int sign = 1;
        // 读取符号位并推进下标
        if (s.charAt(i) == '-') sign = -1;
        if (s.charAt(i) == '-' || s.charAt(i) == '+') ++i;
        int res = 0, flag = Integer.MAX_VALUE / 10;
        for (; i < n; ++i) {
            if (s.charAt(i) < '0' || s.charAt(i) > '9') break;
            // 累加前预判是否超过 Integer.MAX_VALUE（flag = 214748364，末位 > 7）
            if (res > flag || (res == flag && s.charAt(i) > '7'))
                return sign > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            // 安全地将当前数字位接入 res
            res = res * 10 + (s.charAt(i) - '0');
        }
        return sign * res;
    }
}