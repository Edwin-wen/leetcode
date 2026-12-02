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
//
// 【语言实现说明】
// 使用 64 位 long 暂存无符号累加值并在超出 int.MaxValue 时提前跳出，最后统一应用符号并截断至 32 位边界。
// ============================================================================

﻿// https://leetcode.com/problems/string-to-integer-atoi/

public class Solution {
    public int MyAtoi(string str) {
        int i = 0;
        long result = 0;
        bool minus = false;
        // 跳过前导空白字符
        while (i < str.Length && char.IsWhiteSpace(str[i])) {
            ++i;
        }
        if (i < str.Length) {
            // 解析可选的正负号标志
            if (str[i] == '+') {
                ++i;
            }
            else if (str[i] == '-') {
                minus = true;
                ++i;
            }
        }
        // 用 long 累加连续数字，超过 int.MaxValue 即停止防溢出
        while (i < str.Length && char.IsDigit(str[i])) {
            result = result * 10 + str[i] - '0';
            if (result > int.MaxValue) {
                break;
            }
            ++i;
        }
        if (minus) result = -result;
        // 应用负号并按 [int.MinValue, int.MaxValue] 截断返回
        if (result > int.MaxValue) {
            result = int.MaxValue;
        }
        if (result < int.MinValue) {
            result = int.MinValue;
        }
        return (int)result;
    }
}
